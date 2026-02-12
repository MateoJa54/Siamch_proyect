import { ButtonHTMLAttributes } from "react";
import { cn } from "@/shared/utils/cn";

export function Button({ className, ...props }: ButtonHTMLAttributes<HTMLButtonElement>) {
  return (
    <button
      className={cn(
        "rounded-lg bg-accent px-4 py-2 text-white transition hover:opacity-90 disabled:opacity-50",
        className
      )}
      {...props}
    />
  );
}
