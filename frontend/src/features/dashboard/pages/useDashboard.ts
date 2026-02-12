import { useQuery } from "@tanstack/react-query";
import { apiClient } from "@/shared/api/client";
import { Reading } from "@/features/readings/components/useReadings";

export type DashboardSummary = {
  totalStations: number;
  totalAlerts: number;
  readingsLast24h: number;
  criticalAlerts: number;
  latestReadings: Reading[];
};

export function useDashboard() {
  return useQuery({
    queryKey: ["dashboard"],
    queryFn: () => apiClient<DashboardSummary>("/api/dashboard/summary")
  });
}
