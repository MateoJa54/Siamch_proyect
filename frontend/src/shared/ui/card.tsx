import { ReactNode } from "react";
import { cn } from "@/shared/utils/cn";

export function Card({ className, children }: { className?: string; children: ReactNode }) {
  return <section className={cn("rounded-2xl border border-muted bg-card p-4 shadow-sm", className)}>{children}</section>;
}
