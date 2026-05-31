"use client"

import * as React from "react"
import { Card, CardContent, CardHeader } from "@/components/ui/card"
import { cn } from "@/lib/utils"

interface SubjectCardProps extends React.ComponentProps<typeof Card> {
  subject: string
  title: string
  teacher?: string
  code?: string
  topics?: string[]
  imageUrl?: string
}

export function SubjectCard({
  className,
  subject,
  title,
  teacher,
  code,
  topics = [],
  imageUrl,
  ...props
}: SubjectCardProps) {
  return (
    <Card
      className={cn(
        "w-full max-w-sm bg-white",
        className
      )}
      {...props}
    >
      <CardHeader className="pb-2">
        <div className="text-sm font-medium text-gray-700">{subject}</div>
      </CardHeader>
      <CardContent className="space-y-3">
        <div className="flex items-start justify-between">
          <div className="flex-1">
            <h3 className="text-2xl font-bold text-gray-900">{title}</h3>
            {teacher && (
              <p className="text-sm text-gray-600 mt-1">
                {teacher}
              </p>
            )}
            {code && (
              <p className="text-sm text-gray-600">{code}</p>
            )}
          </div>
        </div>
        {topics.length > 0 && (
          <div className="bg-gray-50 rounded-lg p-3">
            <p className="text-xs text-gray-700 leading-relaxed">
              {topics.join(", ")}
            </p>
          </div>
        )}
      </CardContent>
    </Card>
  )
}
