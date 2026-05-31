"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"
import { AlertDialog, AlertDialogContent, AlertDialogHeader, AlertDialogTitle, AlertDialogDescription, AlertDialogAction, AlertDialogFooter} from "@/components/ui/alert-dialog"
import { useRouter } from "next/navigation"


export default function ResetPasswordForm() {
  const [password, setPassword] = useState("")
  const [confirmPassword, setConfirmPassword] = useState("")
  const [submitted, setSubmitted] = useState(false)
  const [open, setOpen] = useState(false)
  const router = useRouter()

  // validation
  const hasMinLength = password.length >= 8
  const hasNumber = /\d/.test(password)
  const passwordValid = hasMinLength && hasNumber
  const passwordMatch = password === confirmPassword

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    setSubmitted(true)
    if (!passwordValid || !passwordMatch) return

    // reset password
    setOpen(true) 
  }

  return (
    <>
      <form className="space-y-6" onSubmit={handleSubmit}>
        <div className="space-y-3">
          <Label htmlFor="new-password" className="block mb-2">New Password</Label>
          <Input
            id="new-password"
            type="password"
            className="bg-muted"
            value={password}
            onChange={(e) => {
              setPassword(e.target.value)
              setSubmitted(false)
            }}
          />
        </div>

        <div className="space-y-3">
          <Label htmlFor="confirm-password" className="block mb-2">Re-enter New Password</Label>
          <Input
            id="confirm-password"
            type="password"
            className="bg-muted"
            value={confirmPassword}
            onChange={(e) => {
              setConfirmPassword(e.target.value)
              setSubmitted(false)
            }}
          />

          {submitted && !passwordMatch && (
            <p className="text-destructive text-xs">
              Password does not match
            </p>
          )}

          {password && !passwordValid && (
            <div>
              <p className="text-destructive text-xs">
                Password must contain:
              </p>
              <ul className="list-disc pl-4 text-destructive text-xs">
                {!hasMinLength && <li>at least 8 characters</li>}
                {!hasNumber && <li>at least 1 number</li>}
              </ul>
            </div>
          )}
        </div>

        <div className="flex items-center justify-between">
          <Button
            type="submit"
            className="rounded-full px-6"
            disabled={submitted && (!passwordValid || !passwordMatch)}
          >
            Reset
          </Button>
        </div>
        
      </form>
      <AlertDialog open={open} onOpenChange={setOpen}>
        <AlertDialogContent className="
          top-20
          left-1/2
          translate-x-[-50%]
          translate-y-0
        ">
          <AlertDialogHeader>
            <AlertDialogTitle>Password Reset</AlertDialogTitle>
            <AlertDialogDescription>
              Your password has been reset successfully.
            </AlertDialogDescription>
          </AlertDialogHeader>

          <AlertDialogFooter>
            <AlertDialogAction onClick={() => {
              setOpen(false)
              router.push("/login")
            }}>
              Go to login
            </AlertDialogAction>
          </AlertDialogFooter>
        </AlertDialogContent>
      </AlertDialog>
    </> 
      
  )
}
