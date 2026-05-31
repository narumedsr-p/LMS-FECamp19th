"use client"

import * as React from "react"
import {
  Dialog,
  DialogContent,
  DialogFooter,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "@/components/ui/dialog"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Textarea } from "@/components/ui/textarea"
import { Label } from "@/components/ui/label"

interface AddFileDialogProps {
  trigger?: React.ReactNode
  onFileAdd?: (file: File, name: string, description: string) => void
}

export function AddFileDialog({ trigger, onFileAdd }: AddFileDialogProps) {
  const [open, setOpen] = React.useState(false)
  const [selectedFile, setSelectedFile] = React.useState<File | null>(null)
  const [fileName, setFileName] = React.useState("")
  const [description, setDescription] = React.useState("")
  const fileInputRef = React.useRef<HTMLInputElement>(null)

  const handleFileSelect = (event: React.ChangeEvent<HTMLInputElement>) => {
    const file = event.target.files?.[0]
    if (file) {
      setSelectedFile(file)
      setFileName(file.name)
    }
  }

  const handleSelectFileClick = () => {
    fileInputRef.current?.click()
  }

  const handleAdd = () => {
    if (selectedFile && onFileAdd) {
      onFileAdd(selectedFile, fileName, description)
    }
    handleClose()
  }

  const handleClose = () => {
    setOpen(false)
    setSelectedFile(null)
    setFileName("")
    setDescription("")
  }

  return (
    <Dialog open={open} onOpenChange={setOpen}>
      <DialogTrigger asChild>
        {trigger || <Button className="bg-white hover:bg-gray-100 text-black rounded-lg border border-gray-300">เพิ่มไฟล์</Button>}
      </DialogTrigger>
      <DialogContent className="sm:max-w-[425px]">
        <DialogHeader>
          <DialogTitle>เพิ่มไฟล์</DialogTitle>
        </DialogHeader>
        <div className="grid gap-4 py-4">
          <div className="space-y-2">
            <input
              ref={fileInputRef}
              type="file"
              onChange={handleFileSelect}
              className="hidden"
            />
            <Button
              type="button"
              variant="outline"
              onClick={handleSelectFileClick}
              className="w-full"
            >
              Select file
            </Button>
            {selectedFile && (
              <p className="text-sm text-muted-foreground text-center">
                {selectedFile.name}
              </p>
            )}
          </div>

          <div className="space-y-2">
            <Label htmlFor="filename">ชื่อไฟล์</Label>
            <Input
              id="filename"
              value={fileName}
              onChange={(e) => setFileName(e.target.value)}
              placeholder="ชื่อ (default: the uploaded file's name)"
            />
          </div>

          <div className="space-y-2">
            <Label htmlFor="description">รายละเอียด</Label>
            <Textarea
              id="description"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              placeholder="รายละเอียดเกี่ยวกับไฟล์..."
              className="min-h-[100px] resize-none"
            />
          </div>
        </div>
        <DialogFooter className="gap-2">
          <Button
            type="button"
            variant="outline"
            onClick={handleClose}
          >
            ยกเลิก
          </Button>
          <Button
            type="button"
            onClick={handleAdd}
            disabled={!selectedFile}
            className="bg-gray-400 hover:bg-gray-500 text-white"
          >
            เพิ่ม
          </Button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  )
}
