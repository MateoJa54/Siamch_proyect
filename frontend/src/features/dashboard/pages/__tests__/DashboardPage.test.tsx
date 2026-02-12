import { render, screen } from "@testing-library/react";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { DashboardPage } from "../DashboardPage";
import { vi } from "vitest";

vi.mock("../useDashboard", () => ({
  useDashboard: () => ({
    isLoading: false,
    data: { totalStations: 1, totalAlerts: 2, readingsLast24h: 3, criticalAlerts: 1, latestReadings: [] }
  })
}));

vi.mock("@/features/alerts/pages/useAlerts", () => ({
  useAlerts: () => ({ data: [] })
}));

describe("DashboardPage", () => {
  it("renders KPIs", () => {
    render(
      <QueryClientProvider client={new QueryClient()}>
        <DashboardPage />
      </QueryClientProvider>
    );

    expect(screen.getByText("Estaciones")).toBeInTheDocument();
    expect(screen.getByText("1")).toBeInTheDocument();
  });
});
