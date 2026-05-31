// components/auth/LoginForm.tsx
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"

export default function LoginForm() {
  return (
    <form className="space-y-6">
      <div className="space-y-3">
        <Label htmlFor="username" className="block mb-2">Username</Label>
        <Input
          className="bg-muted"
          id="username"
          type="text"
        />
        <p className="text-destructive text-xs">Invalid username</p>
      </div>

      <div className="space-y-3">
        <Label htmlFor="password" className="block mb-2">Password</Label>
        <Input
          className="bg-muted"
          id="password"
          type="password"
        />
        <div>
          <p className="text-destructive text-xs">Password must contain:</p>
          <ul className="list-disc pl-4 text-destructive text-xs">
            <li>at least 8 characters</li>
            <li>at least 1 number</li>
          </ul>
        </div>
      </div>

      <div className="flex items-center justify-between">
        <Button
          type="submit"
          className="rounded-full px-6"
        >
          Sign up
        </Button>
      </div>
    </form>
  )
}
