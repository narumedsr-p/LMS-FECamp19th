import { Skeleton } from "@/components/ui/skeleton";

export function ChatBubbleSkeleton() {
  return (
    <div className="flex flex-col gap-4 p-4">
      <div className="flex flex-col gap-2">
        <Skeleton className="h-4 w-[100px] rounded-lg bg-cream-A" />
        <Skeleton className="h-12 w-[250px] rounded-2xl rounded-tl-none bg-cream-A" />{" "}
      </div>
      <div className="flex flex-col items-end gap-2">
        <Skeleton className="h-4 w-[100px] rounded-lg bg-cream-A" />
        <Skeleton className="h-12 w-[200px] rounded-2xl rounded-tr-none bg-cream-A" />
      </div>
      <div className="flex flex-col gap-2">
        <Skeleton className="h-4 w-[100px] rounded-lg bg-cream-A" />
        <Skeleton className="h-12 w-[250px] rounded-2xl rounded-tl-none bg-cream-A" />{" "}
      </div>
    </div>
  );
}
