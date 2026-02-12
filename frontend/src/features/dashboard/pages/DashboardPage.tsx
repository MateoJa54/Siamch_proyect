import { Card } from "@/shared/ui/card";
import { EmptyState } from "@/shared/ui/empty-state";
import { Loading } from "@/shared/ui/loading";
import { useDashboard } from "./useDashboard";
import { Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis } from "recharts";
import { useAlerts } from "@/features/alerts/pages/useAlerts";
import { Badge } from "@/shared/ui/badge";

export function DashboardPage() {
  const { data, isLoading } = useDashboard();
  const { data: alerts } = useAlerts();

  if (isLoading) return <Loading />;
  if (!data) return <EmptyState message="No hay datos de dashboard" />;

  return (
    <div className="space-y-4">
      <h1 className="font-display text-2xl">Control de calidad hídrica</h1>
      <div className="grid gap-4 md:grid-cols-4">
        <Card><p className="text-sm">Estaciones</p><p className="text-2xl font-bold">{data.totalStations}</p></Card>
        <Card><p className="text-sm">Alertas</p><p className="text-2xl font-bold">{data.totalAlerts}</p></Card>
        <Card><p className="text-sm">Lecturas 24h</p><p className="text-2xl font-bold">{data.readingsLast24h}</p></Card>
        <Card><p className="text-sm">Críticas</p><p className="text-2xl font-bold text-red-600">{data.criticalAlerts}</p></Card>
      </div>

      <Card>
        <h2 className="mb-2 font-display">Tendencia de pH reciente</h2>
        {data.latestReadings.length === 0 ? (
          <EmptyState message="Sin lecturas recientes" />
        ) : (
          <div className="h-64">
            <ResponsiveContainer>
              <LineChart data={data.latestReadings}>
                <XAxis dataKey="timestamp" hide />
                <YAxis />
                <Tooltip />
                <Line type="monotone" dataKey="ph" stroke="hsl(var(--accent))" strokeWidth={3} />
              </LineChart>
            </ResponsiveContainer>
          </div>
        )}
      </Card>

      <Card>
        <h2 className="mb-2 font-display">Alertas recientes</h2>
        <div className="space-y-2">
          {(alerts ?? []).slice(0, 5).map((a) => (
            <div key={a.id} className="flex items-center justify-between rounded-lg border border-muted p-3">
              <p className="text-sm">{a.message}</p>
              <Badge tone={a.severity === "CRITICAL" ? "danger" : "default"}>{a.severity}</Badge>
            </div>
          ))}
          {(alerts ?? []).length === 0 && <EmptyState message="Sin alertas" />}
        </div>
      </Card>
    </div>
  );
}
