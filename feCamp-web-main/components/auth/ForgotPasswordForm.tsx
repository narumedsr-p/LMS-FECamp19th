"use client"

import { useEffect, useState } from "react"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"
import Link from "next/link"

export default function ForgotPasswordForm() {
  const [email, setEmail] = useState("")
  const [error, setError] = useState<string | null>(null)
  const [loading, setLoading] = useState(false)
  const [success, setSuccess] = useState(false)
  const [cooldown, setCooldown] = useState(0)

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()

    if (!email) {
      setError("Email is required")
      return
    }

    if (!email.includes("@")) {
      setError("Invalid email address")
      return
    }

    setError(null)
    setLoading(true)

    // mock API
    setTimeout(() => {
      setLoading(false)
      setSuccess(true)
      setCooldown(30)
    }, 1000)
  }

  // resend email cooldown
  useEffect(() => {
    if (cooldown === 0) return

    const timer = setInterval(() => {
      setCooldown((prev) => prev - 1)
    }, 1000)

    return () => clearInterval(timer)
  }, [cooldown])

  return (
    <form onSubmit={handleSubmit} className="space-y-6">
      <div className="space-y-3">
        <Label htmlFor="email" className="block mb-2">
          Email
        </Label>

        <Input
          id="email"
          type="text"
          className="bg-muted"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          autoFocus
          disabled={loading || success}
        />

        {error && (
          <p className="text-destructive text-xs">{error}</p>
        )}
        {success && (
          <p className="text-sm text-muted-foreground">
            If this email exists, we’ve sent a reset link.
          </p>
        )}
      </div>

      <div className="flex items-center justify-between gap-4">
        <Button
          type="submit"
          className="rounded-full px-6"
          disabled={loading || cooldown > 0}
        >
          {loading
            ? "Sending..."
            : cooldown > 0
              ? `Resend in ${cooldown}s`
              : success
                ? "Resend email"
                : "Reset password"}
        </Button>
        <Link
          href="/login"
          className="text-sm underline text-muted-foreground hover:text-foreground"
        >
          Back to log in
        </Link>
      </div>
    </form>
  )
}
