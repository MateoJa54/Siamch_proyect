import { useParams } from "react-router-dom";
import { Card } from "@/shared/ui/card";
import { Loading } from "@/shared/ui/loading";
import { EmptyState } from "@/shared/ui/empty-state";
import { useStation, useUpdateStation } from "./useStations";
import { useReadings } from "@/features/readings/components/useReadings";
import { StationForm } from "@/features/stations/components/station-form";
import { Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis } from "recharts";
import { toast } from "sonner";

export function StationDetailPage() {
  const { id } = useParams();
  const stationQuery = useStation(id);
  const readingsQuery = useReadings(id);
  const updateMutation = useUpdateStation(id ?? "");

  if (stationQuery.isLoading) return <Loading />;
  if (!stationQuery.data) return <EmptyState message="Estación no encontrada" />;

  return (
    <div className="space-y-4">
      <Card>
        <h1 className="font-display text-2xl">{stationQuery.data.name}</h1>
        <p className="text-sm opacity-70">{stationQuery.data.location}</p>
      </Card>

      <div className="grid gap-4 lg:grid-cols-[2fr_1fr]">
        <Card>
          <h2 className="mb-2 font-display">Variables recientes</h2>
          {readingsQuery.isLoading && <Loading />}
          {(readingsQuery.data?.length ?? 0) === 0 ? (
            <EmptyState message="Sin lecturas para esta estación" />
          ) : (
            <div className="h-72">
              <ResponsiveContainer>
                <LineChart data={readingsQuery.data}>
                  <XAxis dataKey="timestamp" hide />
                  <YAxis />
                  <Tooltip />
                  <Line dataKey="temperature" stroke="#10b981" strokeWidth={2} />
                  <Line dataKey="ph" stroke="#0ea5e9" strokeWidth={2} />
                  <Line dataKey="turbidity" stroke="#f59e0b" strokeWidth={2} />
                </LineChart>
              </ResponsiveContainer>
            </div>
          )}
        </Card>
        <Card>
          <h2 className="mb-2 font-display">Editar estación</h2>
          <StationForm
            defaultValues={{
              name: stationQuery.data.name,
              location: stationQuery.data.location,
              strategyKey: stationQuery.data.strategyKey as "THRESHOLD" | "ZSCORE" | "PREDICTIVE"
            }}
            onSubmit={(values) => {
              if (!id) return;
              updateMutation.mutate(values, {
                onSuccess: () => toast.success("Estación actualizada"),
                onError: () => toast.error("No se pudo actualizar")
              });
            }}
          />
        </Card>
      </div>

      <Card>
        <h2 className="mb-2 font-display">Tabla de lecturas</h2>
        <div className="overflow-x-auto">
          <table className="w-full text-sm">
            <thead>
              <tr className="text-left">
                <th>Fecha</th><th>pH</th><th>Temp</th><th>Turbidez</th><th>OD</th>
              </tr>
            </thead>
            <tbody>
              {readingsQuery.data?.map((r) => (
                <tr key={r.id} className="border-t border-muted">
                  <td>{new Date(r.timestamp).toLocaleString()}</td>
                  <td>{r.ph}</td>
                  <td>{r.temperature}</td>
                  <td>{r.turbidity}</td>
                  <td>{r.dissolvedOxygen}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </Card>
    </div>
  );
}
