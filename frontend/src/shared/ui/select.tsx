import { forwardRef, SelectHTMLAttributes } from "react";
import { cn } from "@/shared/utils/cn";

export const Select = forwardRef<HTMLSelectElement, SelectHTMLAttributes<HTMLSelectElement>>(
  ({ className, ...props }, ref) => {
    return <select ref={ref} {...props} className={cn("w-full rounded-lg border border-muted bg-transparent px-3 py-2", className)} />;
  }
);

Select.displayName = "Select";
