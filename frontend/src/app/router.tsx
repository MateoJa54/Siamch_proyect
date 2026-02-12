import { createBrowserRouter, RouterProvider } from "react-router-dom";
import { AppLayout } from "@/app/layout";
import { DashboardPage } from "@/features/dashboard/pages/DashboardPage";
import { StationsPage } from "@/features/stations/pages/StationsPage";
import { StationDetailPage } from "@/features/stations/pages/StationDetailPage";
import { AlertsPage } from "@/features/alerts/pages/AlertsPage";

const router = createBrowserRouter([
  {
    path: "/",
    element: <AppLayout />,
    children: [
      { index: true, element: <DashboardPage /> },
      { path: "stations", element: <StationsPage /> },
      { path: "stations/:id", element: <StationDetailPage /> },
      { path: "alerts", element: <AlertsPage /> }
    ]
  }
]);

export function AppRouter() {
  return <RouterProvider router={router} />;
}
