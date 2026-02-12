import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { apiClient } from "@/shared/api/client";

export type Station = {
  id: string;
  name: string;
  location: string;
  strategyKey: string;
};

export function useStations() {
  return useQuery({
    queryKey: ["stations"],
    queryFn: () => apiClient<Station[]>("/api/stations")
  });
}

export function useStation(id?: string) {
  return useQuery({
    queryKey: ["station", id],
    queryFn: () => apiClient<Station>(`/api/stations/${id}`),
    enabled: !!id
  });
}

export function useCreateStation() {
  const qc = useQueryClient();
  return useMutation({
    mutationFn: (payload: Omit<Station, "id">) =>
      apiClient<Station>("/api/stations", { method: "POST", body: JSON.stringify(payload) }),
    onSuccess: () => qc.invalidateQueries({ queryKey: ["stations"] })
  });
}

export function useUpdateStation(id: string) {
  const qc = useQueryClient();
  return useMutation({
    mutationFn: (payload: Omit<Station, "id">) =>
      apiClient<Station>(`/api/stations/${id}`, { method: "PUT", body: JSON.stringify(payload) }),
    onSuccess: () => {
      qc.invalidateQueries({ queryKey: ["stations"] });
      qc.invalidateQueries({ queryKey: ["station", id] });
    }
  });
}
