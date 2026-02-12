import { useQuery } from "@tanstack/react-query";
import { apiClient } from "@/shared/api/client";

export type Reading = {
  id: string;
  stationId: string;
  timestamp: string;
  ph: number;
  temperature: number;
  turbidity: number;
  dissolvedOxygen: number;
  conductivity: number;
  tds: number;
  freeChlorine: number;
};

export function useReadings(stationId?: string) {
  const to = new Date();
  const from = new Date(Date.now() - 1000 * 60 * 60 * 24 * 7);
  return useQuery({
    queryKey: ["readings", stationId, from.toISOString(), to.toISOString()],
    queryFn: () =>
      apiClient<Reading[]>(
        `/api/readings?stationId=${stationId}&from=${encodeURIComponent(from.toISOString())}&to=${encodeURIComponent(to.toISOString())}`
      ),
    enabled: !!stationId
  });
}
