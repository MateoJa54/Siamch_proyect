import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { apiClient } from "@/shared/api/client";

export type Alert = {
  id: string;
  stationId: string;
  timestamp: string;
  type: string;
  severity: "LOW" | "MEDIUM" | "HIGH" | "CRITICAL";
  message: string;
  state: "NEW" | "ACKED" | "RESOLVED";
  triggeredByReadingId: string;
};

export function useAlerts(stationId?: string) {
  const query = stationId ? `/api/alerts?stationId=${stationId}` : "/api/alerts";
  return useQuery({ queryKey: ["alerts", stationId], queryFn: () => apiClient<Alert[]>(query) });
}

export function useAckAlert() {
  const qc = useQueryClient();
  return useMutation({
    mutationFn: (id: string) => apiClient(`/api/alerts/${id}/ack`, { method: "PATCH" }),
    onSuccess: () => qc.invalidateQueries({ queryKey: ["alerts"] })
  });
}

export function useResolveAlert() {
  const qc = useQueryClient();
  return useMutation({
    mutationFn: (id: string) => apiClient(`/api/alerts/${id}/resolve`, { method: "PATCH" }),
    onSuccess: () => qc.invalidateQueries({ queryKey: ["alerts"] })
  });
}
