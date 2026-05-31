"use client"

import * as React from "react"
import { cn } from "@/lib/utils"
import { Card, CardContent } from "@/components/ui/card"

interface AnnouncementCardProps extends React.ComponentProps<typeof Card> {
  title: string
  description: string
  date: string
  time?: string
  variant?: "default" | "important" | "info"
}

export function AnnouncementCard({
  className,
  title,
  description,
  date,
  time,
  variant = "default",
  ...props
}: AnnouncementCardProps) {
  const variantStyles = {
    default: "border-border",
    important: "border-l-4 border-l-red-300",
    info: "border-l-4 border-l-primary",
  }

  return (
    <Card
      className={cn(
        "transition-all hover:shadow-md",
        variantStyles[variant],
        className
      )}
      {...props}
    >
      <CardContent className="pt-6">
        <div className="flex gap-4">
          <div className="flex-shrink-0 text-center min-w-[80px] bg-white-400 rounded-lg p-2">
            <div className="text-sm text-gray-600 font-medium">{date}</div>
            {time && (
              <div className="text-sm text-gray-600 font-medium">{time}</div>
            )}
          </div>
          <div className="flex-1 border-l-2 border-border pl-4">
            <h3 className="font-semibold text-base mb-2">{title}</h3>
            <p className="text-sm text-muted-foreground line-clamp-3">
              {description}
            </p>
          </div>
        </div>
      </CardContent>
    </Card>
  )
}
