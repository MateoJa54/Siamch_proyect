import { Link } from "react-router-dom";
import { toast } from "sonner";
import { Card } from "@/shared/ui/card";
import { Button } from "@/shared/ui/button";
import { Loading } from "@/shared/ui/loading";
import { EmptyState } from "@/shared/ui/empty-state";
import { StationForm } from "@/features/stations/components/station-form";
import { useCreateStation, useStations } from "./useStations";

export function StationsPage() {
  const { data, isLoading } = useStations();
  const createMutation = useCreateStation();

  return (
    <div className="grid gap-4 lg:grid-cols-[2fr_1fr]">
      <Card>
        <h1 className="mb-3 font-display text-2xl">Estaciones</h1>
        {isLoading && <Loading />}
        {!isLoading && (data?.length ?? 0) === 0 && <EmptyState message="No hay estaciones aún" />}
        <div className="space-y-2">
          {data?.map((station) => (
            <Link key={station.id} to={`/stations/${station.id}`} className="block rounded-xl border border-muted p-3 hover:bg-muted/50">
              <p className="font-semibold">{station.name}</p>
              <p className="text-sm opacity-70">{station.location} - {station.strategyKey}</p>
            </Link>
          ))}
        </div>
      </Card>
      <Card>
        <h2 className="mb-2 font-display">Nueva estación</h2>
        <StationForm
          onSubmit={(values) => {
            createMutation.mutate(values, {
              onSuccess: () => toast.success("Estación creada"),
              onError: () => toast.error("No se pudo crear")
            });
          }}
        />
        <Button className="mt-3 w-full" onClick={() => window.location.reload()}>Refrescar</Button>
      </Card>
    </div>
  );
}
