"use client";

import { Button } from "@/components/ui/button";
import {
  Form,
  FormControl,
  FormField,
  FormItem,
  FormLabel,
  FormMessage,
} from "@/components/ui/form";
import { Input } from "@/components/ui/input";
import { zodResolver } from "@hookform/resolvers/zod";
import { signIn } from "next-auth/react";
import { Eye, EyeOff, Loader2 } from "lucide-react";
import { useRouter } from "next/navigation";
import { useState, useEffect } from "react";
import { useForm } from "react-hook-form";
import { toast } from "sonner";
import { z } from "zod";

const loginSchema = z.object({
  username: z.string().min(1, "Username is required"),
  password: z.string().min(1, "Password is required"),
});

type LoginSchema = z.infer<typeof loginSchema>;

export default function LoginForm() {
  const router = useRouter();
  const [showPassword, setShowPassword] = useState(false);

  useEffect(() => {
    fetch("/api/auth/providers");
    fetch("/api/auth/csrf");
  }, []);

  const form = useForm<LoginSchema>({
    resolver: zodResolver(loginSchema),
    defaultValues: { username: "", password: "" },
  });

  async function onSubmit(values: LoginSchema) {
    const res = await signIn("credentials", {
      username: values.username,
      password: values.password,
      redirect: false,
    });

    if (res?.error) {
      const errorMessages: Record<string, string> = {
        CredentialsSignin: "ชื่อผู้ใช้หรือรหัสผ่านไม่ถูกต้อง",
        Configuration: "เกิดข้อผิดพลาดในการตั้งค่าระบบ",
        AccessDenied: "คุณไม่มีสิทธิ์เข้าถึง",
        Verification: "การยืนยันตัวตนล้มเหลว",
        Default: "เกิดข้อผิดพลาดในการเข้าสู่ระบบ",
      };

      const errorMessage = errorMessages[res.error] || errorMessages.Default;

      toast.error(errorMessage);
      console.error("[Login_Error]", {
        type: res.error,
        status: res.status,
        ok: res.ok,
        url: res.url,
      });
      return;
    }

    if (res?.ok) {
      toast.success("เข้าสู่ระบบสำเร็จ");
      router.push("/");
      return;
    }

    toast.error("เกิดข้อผิดพลาดที่ไม่คาดคิด");
    console.error("[Login_Unexpected]", res);
  }

  return (
    <Form {...form}>
      <form className="space-y-6" onSubmit={form.handleSubmit(onSubmit)}>
        <FormField
          control={form.control}
          name="username"
          render={({ field }) => (
            <FormItem>
              <FormLabel className="text-brown-A text-lg font-semibold">Username</FormLabel>
              <FormControl>
                <Input
                  className="bg-cream-main border-tan-B not-placeholder-shown:bg-cream-A border"
                  type="text"
                  {...field}
                />
              </FormControl>
              <FormMessage />
            </FormItem>
          )}
        />

        <FormField
          control={form.control}
          name="password"
          render={({ field }) => (
            <FormItem>
              <FormLabel className="text-brown-A text-lg font-semibold">Password</FormLabel>
              <FormControl>
                <div className="relative">
                  <Input
                    className="bg-cream-main border-tan-B not-placeholder-shown:bg-cream-A border pr-10"
                    type={showPassword ? "text" : "password"}
                    {...field}
                  />
                  <button
                    type="button"
                    onClick={() => setShowPassword((v) => !v)}
                    className="text-brown-main cursor-pointer absolute top-1/2 right-3 -translate-y-1/2"
                    tabIndex={-1}
                  >
                    {showPassword ? <Eye size={18} /> : <EyeOff size={18} />}
                  </button>
                </div>
              </FormControl>
              <FormMessage />
            </FormItem>
          )}
        />

        <div className="flex items-center justify-between">
          <Button
            type="submit"
            className="bg-brown-main text-tan-B border-brown-B hover:bg-brown-A cursor-pointer rounded-full border-3 px-6 text-lg font-semibold"
            disabled={form.formState.isSubmitting}
          >
            {form.formState.isSubmitting ? (
              <>
                <Loader2 className="animate-spin" />
                กำลังเข้าสู่ระบบ...
              </>
            ) : (
              "Log in"
            )}
          </Button>
        </div>
      </form>
    </Form>
  );
}