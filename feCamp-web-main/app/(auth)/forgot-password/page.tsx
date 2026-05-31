import AuthCard from "@/components/auth/AuthCard"
import ForgotPasswordForm from "@/components/auth/ForgotPasswordForm"

export default function SignUpPage() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-muted">
        <AuthCard
            title="Forgot Password"
        >
        <ForgotPasswordForm />
        </AuthCard>
    </div>

  )
}
