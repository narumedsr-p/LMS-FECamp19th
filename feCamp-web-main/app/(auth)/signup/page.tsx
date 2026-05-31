import AuthCard from "@/components/auth/AuthCard"
import SignUpForm from "@/components/auth/SignUpForm"

export default function SignUpPage() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-muted">
        <AuthCard
            title="Sign up"
        >
        <SignUpForm />
        </AuthCard>
    </div>

  )
}
