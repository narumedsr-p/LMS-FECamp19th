import AuthCard from "@/components/auth/AuthCard"
import LoginForm from "@/components/auth/LoginForm"

export default function LoginPage() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-cream-main">
        <AuthCard
            title="Log in"
        >
        <LoginForm />
        </AuthCard>
    </div>

  )
}
