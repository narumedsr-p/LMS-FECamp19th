"use client";
import {
  Pagination,
  PaginationContent,
  PaginationEllipsis,
  PaginationItem,
  PaginationLink,
  PaginationNext,
  PaginationPrevious,
} from "@/components/ui/pagination";
import { useSidebar } from "@/components/ui/sidebar";
import { cn } from "@/lib/utils";
import type { BoardsMeta } from "@/types/messageTypes";
import { useRouter, useSearchParams } from "next/navigation";

interface PaginationQnaProps {
  meta: BoardsMeta;
  baseUrl: string;
  resolved: boolean | null;
  onlyMe?: boolean;
  subject?: string;
}

export function PaginationQna({
  meta,
  baseUrl,
  resolved,
  onlyMe,
  subject,
}: PaginationQnaProps) {
  const { currentPage, totalPages } = meta;
  const searchParams = useSearchParams();
  const router = useRouter();
  const { isMobile, setOpenMobile } = useSidebar();

  const navigate = (url: string) => {
    router.push(url);
    if (isMobile) setOpenMobile(true);
  };

  const createPageUrl = (page: number) => {
    const safePage = Math.max(1, Math.min(page, totalPages));
    const params = new URLSearchParams(searchParams.toString());
    params.set("page", safePage.toString());
    if (resolved !== null) {
      params.set("resolved", String(resolved));
    }
    if (onlyMe !== undefined) {
      params.set("onlyMe", String(onlyMe));
    }
    if (subject) {
      params.set("subject", subject);
    } else {
      params.delete("subject");
    }
    return `${baseUrl}?${params.toString()}`;
  };

  const getPageNumbers = () => {
    const pages: Array<number | "ellipsis"> = [];

    for (let i = 1; i <= totalPages; i++) {
      if (
        i === 1 ||
        i === totalPages ||
        (i >= currentPage - 1 && i <= currentPage + 1)
      ) {
        pages.push(i);
      } else if (pages[pages.length - 1] !== "ellipsis") {
        pages.push("ellipsis");
      }
    }

    return pages;
  };

  return (
    <Pagination className="mt-2">
      <PaginationContent>
        <PaginationItem>
          <PaginationPrevious
            href={createPageUrl(currentPage - 1)}
            aria-disabled={currentPage <= 1}
            className={cn(
              "text-brown-main hover:bg-white/10",
              currentPage <= 1 ? "pointer-events-none opacity-50" : "",
            )}
            onClick={(e) => {
              e.preventDefault();
              if (currentPage > 1) navigate(createPageUrl(currentPage - 1));
            }}
          />
        </PaginationItem>

        {getPageNumbers().map((page, i) =>
          page === "ellipsis" ? (
            <PaginationItem key={`ellipsis-${i}`}>
              <PaginationEllipsis className="text-brown-main" />
            </PaginationItem>
          ) : (
            <PaginationItem key={page}>
              <PaginationLink
                href={createPageUrl(page)}
                isActive={currentPage === page}
                className={
                  currentPage === page
                    ? "bg-cream-main text-brown-main hover:bg-cream-main/90 border-none"
                    : "text-brown-main hover:bg-white/10"
                }
                onClick={(e) => {
                  e.preventDefault();
                  navigate(createPageUrl(page));
                }}
              >
                {page}
              </PaginationLink>
            </PaginationItem>
          ),
        )}

        <PaginationItem>
          <PaginationNext
            href={createPageUrl(currentPage + 1)}
            aria-disabled={currentPage >= totalPages}
            className={cn(
              "text-brown-main hover:bg-white/10",
              currentPage >= totalPages ? "pointer-events-none opacity-50" : "",
            )}
            onClick={(e) => {
              e.preventDefault();
              if (currentPage < totalPages)
                navigate(createPageUrl(currentPage + 1));
            }}
          />
        </PaginationItem>
      </PaginationContent>
    </Pagination>
  );
}
