import { forwardRef, InputHTMLAttributes } from "react";
import { cn } from "@/shared/utils/cn";

export const Input = forwardRef<HTMLInputElement, InputHTMLAttributes<HTMLInputElement>>(
  ({ className, ...props }, ref) => {
    return <input ref={ref} {...props} className={cn("w-full rounded-lg border border-muted bg-transparent px-3 py-2", className)} />;
  }
);

Input.displayName = "Input";
