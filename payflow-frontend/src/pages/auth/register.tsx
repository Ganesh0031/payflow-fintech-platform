import AuthLayout from "../../components/auth/AuthLayout";
import RegisterForm from "../../components/auth/RegisterForm";

export default function Register() {
  return (
    <AuthLayout
      title="Create Account"
      subtitle="Join PayFlow and manage your finances smarter."
    >
      <RegisterForm />
    </AuthLayout>
  );
}