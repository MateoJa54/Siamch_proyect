import { useMemo, useState } from "react";
import { toast } from "sonner";
import { useAckAlert, useAlerts, useResolveAlert } from "./useAlerts";
import { Card } from "@/shared/ui/card";
import { Select } from "@/shared/ui/select";
import { Button } from "@/shared/ui/button";
import { Badge } from "@/shared/ui/badge";
import { Loading } from "@/shared/ui/loading";
import { EmptyState } from "@/shared/ui/empty-state";

export function AlertsPage() {
  const [severity, setSeverity] = useState("ALL");
  const [state, setState] = useState("ALL");
  const { data, isLoading } = useAlerts();
  const ackMutation = useAckAlert();
  const resolveMutation = useResolveAlert();

  const filtered = useMemo(() => {
    return (data ?? []).filter((a) => (severity === "ALL" ? true : a.severity === severity) && (state === "ALL" ? true : a.state === state));
  }, [data, severity, state]);

  return (
    <Card>
      <h1 className="mb-4 font-display text-2xl">Alertas</h1>
      <div className="mb-4 grid gap-2 md:grid-cols-2">
        <Select value={severity} onChange={(e) => setSeverity(e.target.value)}>
          <option value="ALL">Todas las severidades</option>
          <option value="LOW">LOW</option>
          <option value="MEDIUM">MEDIUM</option>
          <option value="HIGH">HIGH</option>
          <option value="CRITICAL">CRITICAL</option>
        </Select>
        <Select value={state} onChange={(e) => setState(e.target.value)}>
          <option value="ALL">Todos los estados</option>
          <option value="NEW">NEW</option>
          <option value="ACKED">ACKED</option>
          <option value="RESOLVED">RESOLVED</option>
        </Select>
      </div>

      {isLoading && <Loading />}
      {!isLoading && filtered.length === 0 && <EmptyState message="No hay alertas para el filtro seleccionado" />}

      <div className="overflow-x-auto">
        <table className="w-full text-sm">
          <thead>
            <tr className="text-left"><th>Fecha</th><th>Mensaje</th><th>Severidad</th><th>Estado</th><th>Acciones</th></tr>
          </thead>
          <tbody>
            {filtered.map((alert) => (
              <tr key={alert.id} className="border-t border-muted">
                <td>{new Date(alert.timestamp).toLocaleString()}</td>
                <td>{alert.message}</td>
                <td><Badge tone={alert.severity === "CRITICAL" ? "danger" : "default"}>{alert.severity}</Badge></td>
                <td><Badge tone={alert.state === "RESOLVED" ? "ok" : "default"}>{alert.state}</Badge></td>
                <td className="space-x-2 py-2">
                  <Button
                    className="px-2 py-1 text-xs"
                    disabled={alert.state !== "NEW"}
                    onClick={() => ackMutation.mutate(alert.id, {
                      onSuccess: () => toast.success("Alerta reconocida"),
                      onError: () => toast.error("No se pudo reconocer")
                    })}
                  >
                    Ack
                  </Button>
                  <Button
                    className="px-2 py-1 text-xs"
                    disabled={alert.state === "RESOLVED"}
                    onClick={() => resolveMutation.mutate(alert.id, {
                      onSuccess: () => toast.success("Alerta resuelta"),
                      onError: () => toast.error("No se pudo resolver")
                    })}
                  >
                    Resolve
                  </Button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </Card>
  );
}
