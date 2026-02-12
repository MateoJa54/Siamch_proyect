export function EmptyState({ message }: { message: string }) {
  return <div className="rounded-xl border border-dashed border-muted p-8 text-center text-sm text-slate-500">{message}</div>;
}
