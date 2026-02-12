import { ReactNode } from "react";
import { cn } from "@/shared/utils/cn";

export function Badge({ children, tone = "default" }: { children: ReactNode; tone?: "default" | "danger" | "ok" }) {
  return (
    <span
      className={cn(
        "rounded-full px-2 py-1 text-xs",
        tone === "danger" && "bg-red-100 text-red-700",
        tone === "ok" && "bg-emerald-100 text-emerald-700",
        tone === "default" && "bg-muted text-fg"
      )}
    >
      {children}
    </span>
  );
}
