export function InfoRow({
  label,
  value,
  full = false,
}: {
  label: string;
  value?: string | number | null;
  full?: boolean;
}) {
  if (value === undefined || value === null || value === "") return null;
  return (
    <div className={full ? "col-span-2" : ""}>
      <p className="text-tan-A text-base font-medium">{label}</p>
      <p className="text-base font-medium">{value}</p>
    </div>
  );
}