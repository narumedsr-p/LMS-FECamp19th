import {
  Card,
  CardHeader,
  CardTitle,
  CardDescription,
  CardContent,
} from "@/components/ui/card"

interface AuthCardProps {
  title: string
  description?: string
  children: React.ReactNode
}

export default function AuthCard({
  title,
  description,
  children,
}: AuthCardProps) {
  return (
    <Card className="w-full max-w-sm bg-cream-main border-2 border-tan-B rounded-2xl">
      <CardHeader className="px-10 pt-5 ">
        <CardTitle className="text-4xl font-header font-medium">
          {title}
        </CardTitle>
        {description && (
          <CardDescription className="text-center">
            {description}
          </CardDescription>
        )}
      </CardHeader>

      <CardContent className="px-10 pb-5">
        {children}
      </CardContent>
    </Card>
  )
}
