import { useForm } from "react-hook-form";
import { z } from "zod";
import { zodResolver } from "@hookform/resolvers/zod";
import { Button } from "@/shared/ui/button";
import { Input } from "@/shared/ui/input";
import { Select } from "@/shared/ui/select";

const schema = z.object({
  name: z.string().min(3),
  location: z.string().min(3),
  strategyKey: z.enum(["THRESHOLD", "ZSCORE", "PREDICTIVE"])
});

export type StationFormValues = z.infer<typeof schema>;

export function StationForm({
  onSubmit,
  defaultValues
}: {
  onSubmit: (values: StationFormValues) => void;
  defaultValues?: StationFormValues;
}) {
  const { register, handleSubmit, formState: { errors } } = useForm<StationFormValues>({
    resolver: zodResolver(schema),
    defaultValues: defaultValues ?? { name: "", location: "", strategyKey: "THRESHOLD" }
  });

  return (
    <form className="space-y-3" onSubmit={handleSubmit(onSubmit)}>
      <div>
        <Input placeholder="Nombre estación" {...register("name")} />
        {errors.name && <p className="text-xs text-red-600">Nombre inválido</p>}
      </div>
      <div>
        <Input placeholder="Ubicación" {...register("location")} />
        {errors.location && <p className="text-xs text-red-600">Ubicación inválida</p>}
      </div>
      <div>
        <Select {...register("strategyKey")}>
          <option value="THRESHOLD">Threshold</option>
          <option value="ZSCORE">ZScore</option>
          <option value="PREDICTIVE">Predictive</option>
        </Select>
      </div>
      <Button type="submit">Guardar</Button>
    </form>
  );
}
