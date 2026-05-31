import AuthCard from "@/components/auth/AuthCard"
import ResetPasswordForm from "@/components/auth/ResetPasswordForm"

export default function SignUpPage() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-muted">
        <AuthCard
            title="Reset Password"
        >
        <ResetPasswordForm />
        </AuthCard>
    </div>

  )
}
