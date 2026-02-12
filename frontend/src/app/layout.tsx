import { Link, NavLink, Outlet } from "react-router-dom";
import { Droplets, Gauge, AlertTriangle, Building2, Moon, Sun } from "lucide-react";
import { useTheme } from "@/shared/hooks/useTheme";

const items = [
  { to: "/", label: "Dashboard", icon: Gauge },
  { to: "/stations", label: "Stations", icon: Building2 },
  { to: "/alerts", label: "Alerts", icon: AlertTriangle }
];

export function AppLayout() {
  const { theme, toggleTheme } = useTheme();

  return (
    <div className="min-h-screen md:flex">
      <aside className="md:w-64 bg-card border-r border-muted p-4">
        <Link to="/" className="flex items-center gap-2 font-display text-xl">
          <Droplets className="text-accent" /> SIAM-CH
        </Link>
        <nav className="mt-6 space-y-2">
          {items.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              className={({ isActive }) =>
                `flex items-center gap-2 rounded-lg px-3 py-2 ${isActive ? "bg-accent text-white" : "hover:bg-muted"}`
              }
            >
              <item.icon size={16} /> {item.label}
            </NavLink>
          ))}
        </nav>
        <button onClick={toggleTheme} className="mt-6 flex items-center gap-2 rounded-lg border px-3 py-2">
          {theme === "dark" ? <Sun size={16} /> : <Moon size={16} />} {theme === "dark" ? "Light" : "Dark"} mode
        </button>
      </aside>
      <main className="flex-1 p-4 md:p-6">
        <Outlet />
      </main>
    </div>
  );
}
