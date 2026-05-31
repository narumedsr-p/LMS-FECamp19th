export interface Board {
  boardId: number;
  subject: string;
  topic: string;
  description: string;
  firstname: string;
  lastname: string;
  firstMessage: Interact | null;
  lastestMessage: Interact | null;
  resolved: boolean;
  isOwner: boolean;
  createdAt: string;
  updatedAt: string;
}

export interface BoardsMeta {
  totalItems: number;
  limit: number;
  totalPages: number;
  currentPage: number;
}
export interface BoardRequestBody {
  subject: string;
  topic: string;
  description: string;
}

export interface BoardsResponse {
  status: string;
  data: Array<Board>;
  meta: BoardsMeta;
}
export interface BoardResponse {
  status: string;
  data: Board;
}
export interface InteractAuthor {
  displayName: string;
  roles: Array<string>;
}

export interface Interact {
  conversationId: number;
  message: string;
  author: InteractAuthor;
  isOwner: boolean;
  createdAt: string;
  updatedAt: string;
  materialUrls?: Array<string>;
}

export interface InteractsResponse {
  status: string;
  data: Array<Interact>;
  meta: BoardsMeta;
}

export interface InteractRequestBody {
  message: string;
  files?: Array<File>;
}

export interface UpdateBoardRequestBody {
  topic?: string;
  description?: string;
  resolved?: boolean;
}

export type MessageSender = "user" | "other";

export interface FileAttachment {
  id: string;
  name: string;
  url: string;
  type: "image" | "file";
  size?: number;
}

export interface Message {
  id: string;
  sender: MessageSender;
  content: string;
  timestamp: string;
  avatar?: string;
  initials: string;
  attachments?: Array<FileAttachment>;
}

export interface ChatHeaderProps {
  name: string;
  initials: string;
  avatar?: string;
}

export interface MessageBubbleProps {
  sender: MessageSender;
  content: string;
  timestamp: string;
  initials: string;
  avatar?: string;
  attachments?: Array<FileAttachment>;
  onImageClick?: (url: string) => void;
  isOwner?: boolean;
  isStaff?: boolean;
  conversationId?: number;
  onEdit?: (conversationId: number, newMessage: string) => void;
  onDelete?: (conversationId: number) => void;
}

export interface ChatInputProps {
  value: string;
  onChange: (value: string) => void;
  onSend: () => void;
  onFileSelect: (files: FileList, type: "file" | "image") => void;
  pendingAttachments: Array<FileAttachment>;
  onRemoveAttachment: (index: number) => void;
  disabled?: boolean;
}
