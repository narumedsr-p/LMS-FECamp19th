import { Navbar } from "@/components/shared/Navbar";
import { Footer } from "@/components/shared/Footer";
import { FeedbackClass } from "@/components/feedbackPage/FeedbackClass";

export default function FeedbackClassPage() {
  return (
    <div className="flex flex-col min-h-screen bg-zinc-50">
      <Navbar />
      <main className="flex flex-1 items-start justify-center px-4 py-10">
        <div className="w-full max-w-xl rounded-2xl border border-border bg-white p-8 shadow-sm">
          <div className="mb-6 text-center">
            <h1 className="text-xl font-semibold">Feedback คาบเรียน</h1>
            <p className="mt-1 text-xs text-black">
              ข้อมูลของน้อง ๆ จะถูกเก็บเป็นความลับ 100%
            </p>
          </div>
          <FeedbackClass />
        </div>
      </main>
      <Footer />
    </div>
  );
}
