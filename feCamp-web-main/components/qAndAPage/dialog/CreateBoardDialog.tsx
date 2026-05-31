"use client";

import { zodResolver } from "@hookform/resolvers/zod";
import Image from "next/image";
import { useEffect, useState } from "react";
import { useForm } from "react-hook-form";
import * as z from "zod";

import { Button } from "@/components/ui/button";
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "@/components/ui/dialog";
import {
  Form,
  FormControl,
  FormField,
  FormItem,
  FormLabel,
  FormMessage,
} from "@/components/ui/form";
import { Input } from "@/components/ui/input";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";
import { Textarea } from "@/components/ui/textarea";
import { useCreateBoard } from "@/hooks/useApi";
import { SUBJECTS } from "@/lib/constants";

const formSchema = z.object({
  topic: z.string().min(2, "หัวข้อต้องมีอย่างน้อย 1 ตัวอักษร").max(30),
  description: z.string().min(5, "กรุณาใส่รายละเอียดเพิ่มเติม"),
  subject: z.string().min(1, "กรุณาเลือกวิชา"),
});

type FormValues = z.infer<typeof formSchema>;

export function CreateBoardDialog() {
  const [dialogOpen, setDialogOpen] = useState(false);
  const { mutate: createBoard, isPending: isCreating } = useCreateBoard();
  const [mounted, setMounted] = useState(false);
  useEffect(() => {
    setMounted(true);
  }, []);
  const form = useForm<FormValues>({
    resolver: zodResolver(formSchema),
    defaultValues: {
      topic: "",
      description: "",
      subject: SUBJECTS[0] || "",
    },
  });

  const onSubmit = (values: FormValues) => {
    createBoard(values, {
      onSuccess: () => {
        setDialogOpen(false);
        form.reset();
      },
    });
  };
  if (!mounted) {
    return (
      <Button
        variant="outline"
        className="flex h-auto w-full cursor-not-allowed flex-row items-center justify-center gap-2 rounded-xl border-2 border-dashed border-gray-300 p-6 opacity-50"
        disabled
      >
        <span className="font-bold text-gray-400">Loading...</span>
      </Button>
    );
  }

  return (
    <Dialog open={dialogOpen} onOpenChange={setDialogOpen}>
      <DialogTrigger asChild>
        <Button
          variant="outline"
          className="border-brown-main bg-cream-C hover:bg-cream-B flex h-auto w-full cursor-pointer flex-row items-center justify-start gap-6 rounded-xl border-4 border-dashed p-6 transition-colors"
        >
          <div className="flex h-10 w-10 shrink-0 items-center justify-center">
            <Image
              src="/qAndA/Button.png"
              alt="Create Question"
              width={40}
              height={40}
              className="object-contain"
            />
          </div>
          <h4 className="text-brown-main text-2xl font-semibold">
            ถามคำถามเลย
          </h4>
        </Button>
      </DialogTrigger>

      <DialogContent className="bg-cream-main text-brown-main sm:max-w-[425px]">
        <DialogHeader>
          <DialogTitle className="text-brown-main font-bold">ถามคำถามใหม่</DialogTitle>
          <DialogDescription className="text-brown-main ">กรุณากรอกรายละเอียดคำถามของคุณ</DialogDescription>
        </DialogHeader>

        <Form {...form}>
          <form
            onSubmit={form.handleSubmit(onSubmit)}
            className="space-y-4 py-4"
          >
            <FormField
              control={form.control}
              name="topic"
              render={({ field }) => (
                <FormItem>
                  <FormLabel className="font-semibold">หัวข้อ</FormLabel>
                  <FormControl>
                    <Input
                      placeholder="หัวข้อของคำถาม"
                      className="bg-cream-main border-tan-B focus-visible:ring-tan-B"
                      {...field}
                    />
                  </FormControl>
                  <FormMessage />
                </FormItem>
              )}
            />

            <FormField
              control={form.control}
              name="description"
              render={({ field }) => (
                <FormItem>
                  <FormLabel className="font-semibold">รายละเอียด</FormLabel>
                  <FormControl>
                    <Textarea
                      placeholder="รายละเอียดของคำถาม"
                      className="bg-cream-main border-tan-B focus-visible:ring-tan-main min-h-[100px]"
                      {...field}
                    />
                  </FormControl>
                  <FormMessage />
                </FormItem>
              )}
            />

            <FormField
              control={form.control}
              name="subject"
              render={({ field }) => (
                <FormItem>
                  <FormLabel className="font-semibold">วิชา</FormLabel>
                  <Select
                    onValueChange={field.onChange}
                    defaultValue={field.value}
                  >
                    <FormControl>
                      <SelectTrigger className="bg-cream-A border-tan-B focus:ring-tan-B cursor-pointer">
                        <SelectValue placeholder="เลือกวิชา" />
                      </SelectTrigger>
                    </FormControl>
                    <SelectContent className="bg-cream-A border-tan-B">
                      {SUBJECTS.map((subject) => (
                        <SelectItem
                          key={subject}
                          value={subject}
                          className="focus:bg-cream-B focus:text-brown-main cursor-pointer"
                        >
                          {subject}
                        </SelectItem>
                      ))}
                    </SelectContent>
                  </Select>
                  <FormMessage />
                </FormItem>
              )}
            />

            <Button
              type="submit"
              disabled={isCreating}
              className="bg-brown-main text-cream-main w-full cursor-pointer"
            >
              {isCreating ? "กำลังสร้าง..." : "สร้างคำถาม"}
            </Button>
          </form>
        </Form>
      </DialogContent>
    </Dialog>
  );
}
