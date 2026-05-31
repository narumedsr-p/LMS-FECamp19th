import {
  Announcement,
  Attendance,
  AttendanceLog,
  Baan,
  Board,
  CamperAnswer,
  Classroom,
  Conversation,
  ExamSolution,
  Feedback,
  Material,
  Remark,
  Schedule,
  Score,
} from "@/types/classTypes";
import {
  Camper,
  Permission,
  Role,
  RolePermission,
  Staff,
  User,
  UserRole,
} from "@/types/userTypes";

// ==================== MOCK USERS ====================

export const mockUsers: Array<User> = [
  {
    userId: 1,
    username: "somchai_camper",
    password: "$2b$10$hashed_password_example",
    profileType: "CAMPER",
  },
  {
    userId: 2,
    username: "suda_camper",
    password: "$2b$10$hashed_password_example",
    profileType: "CAMPER",
  },
  {
    userId: 3,
    username: "staff_wichai",
    password: "$2b$10$hashed_password_example",
    profileType: "STAFF",
  },
  {
    userId: 4,
    username: "staff_somying",
    password: "$2b$10$hashed_password_example",
    profileType: "STAFF",
  },
];

// ==================== MOCK ROLES ====================

export const mockRoles: Array<Role> = [
  {
    roleId: 1,
    roleName: "Camper",
  },
  {
    roleId: 2,
    roleName: "RegularStaff",
  },
  {
    roleId: 3,
    roleName: "RoomStaff",
  },
  {
    roleId: 4,
    roleName: "VCK",
  },
  {
    roleId: 5,
    roleName: "Register",
  },
  {
    roleId: 6,
    roleName: "Nurse",
  },
  {
    roleId: 7,
    roleName: "Supply",
  },
  {
    roleId: 8,
    roleName: "Admin",
  },
];

// ==================== MOCK PERMISSIONS ====================

export const mockPermissions: Array<Permission> = [
  {
    permissionId: 1,
    permissionType: "VIEW_CLASSROOM",
  },
  {
    permissionId: 2,
    permissionType: "MANAGE_CLASSROOM",
  },
  {
    permissionId: 3,
    permissionType: "VIEW_ATTENDANCE",
  },
  {
    permissionId: 4,
    permissionType: "MANAGE_ATTENDANCE",
  },
  {
    permissionId: 5,
    permissionType: "GRADE_EXAMS",
  },
  {
    permissionId: 6,
    permissionType: "VIEW_MEDICAL_RECORDS",
  },
  {
    permissionId: 7,
    permissionType: "SYSTEM_ADMIN",
  },
];

// ==================== MOCK USER ROLES ====================

export const mockUserRoles: Array<UserRole> = [
  {
    userRoleId: 1,
    userId: 1,
    roleId: 1, // Camper
  },
  {
    userRoleId: 2,
    userId: 2,
    roleId: 1, // Camper
  },
  {
    userRoleId: 3,
    userId: 3,
    roleId: 2, // RegularStaff
  },
  {
    userRoleId: 4,
    userId: 4,
    roleId: 4, // VCK
  },
];

// ==================== MOCK ROLE PERMISSIONS ====================

export const mockRolePermissions: Array<RolePermission> = [
  { rolePermissionId: 1, roleId: 1, permissionId: 1 }, // Camper -> VIEW_CLASSROOM
  { rolePermissionId: 2, roleId: 2, permissionId: 1 }, // RegularStaff -> VIEW_CLASSROOM
  { rolePermissionId: 3, roleId: 2, permissionId: 2 }, // RegularStaff -> MANAGE_CLASSROOM
  { rolePermissionId: 4, roleId: 4, permissionId: 5 }, // VCK -> GRADE_EXAMS
  { rolePermissionId: 5, roleId: 6, permissionId: 6 }, // Nurse -> VIEW_MEDICAL_RECORDS
  { rolePermissionId: 6, roleId: 8, permissionId: 7 }, // Admin -> SYSTEM_ADMIN
];

// ==================== MOCK BAANS ====================

export const mockBaans: Array<Baan> = [
  {
    baanId: 1,
    title: "บ้านสีแดง",
    description: "บ้านน้อยสีแดงสดใส พร้อมเพื่อนมิตรที่ดี",
  },
  {
    baanId: 2,
    title: "บ้านสีน้ำเงิน",
    description: "บ้านสีน้ำเงินแห่งความมั่นใจและความสามัคคี",
  },
  {
    baanId: 3,
    title: "บ้านสีเหลือง",
    description: "บ้านสีเหลืองสดใสแห่งความหวังและพลัง",
  },
];

// ==================== MOCK CAMPERS ====================

export const mockCampers: Array<Camper> = [
  {
    userId: 1,
    baan: {
      baan_id: 2,
      baan_name: "บ้านสีน้ำเงิน",
    },
    name: "สมชาย",
    surname: "ใจดี",
    nickname: "ชาย",
    contactTel: "081-234-5678",
    parentTel: "082-111-2222",
    parentRelation: "พ่อ",
    school: "โรงเรียนสาธิตจุฬาลงกรณ์มหาวิทยาลัย",
    contactEmail: "somchai@example.com",
    idLine: "@somchai_line",
    feYear: 19,
    healthInfo: "แพ้ถั่ว",
    foodInfo: "ไม่ทานเผ็ด",
    certificate: "ได้รับวุฒิบัตร FE18",
    shirtSize: "",
    medicine: "",
    drugAllergy: "",
    medicalCondition: "",
    gender: "ชาย",
    totalRemarks: 0,
    unreadRemarks: 0,
    examId: 0
  },
  {
    userId: 2,
    baan: {
      baan_id: 2,
      baan_name: "บ้านสีน้ำเงิน",
    },
    name: "สุดา",
    surname: "รักเรียน",
    nickname: "ดา",
    contactTel: "085-678-9012",
    parentTel: "086-333-4444",
    parentRelation: "แม่",
    school: "โรงเรียนเตรียมอุดมศึกษา",
    contactEmail: "suda@example.com",
    idLine: "@suda_line",
    feYear: 19,
    healthInfo: "ไม่มีโรคประจำตัว",
    foodInfo: "ทานได้ทุกอย่าง",
    certificate: "ยังไม่ได้รับ",
    shirtSize: "",
    medicine: "",
    drugAllergy: "",
    medicalCondition: "",
    gender: "หญิง",
    totalRemarks: 0,
    unreadRemarks: 0,
    examId: 0
  },
];


// ==================== MOCK STAFF ====================

export const mockStaff: Array<Staff> = [
  {
    userId: 3,
    baan: { baan_id: 1, baan_name: "บ้านสีแดง" },
    name: "วิชัย",
    surname: "ดูแลดี",
    nickname: "พี่ไว",
    contactTel: "087-890-1234",
    contactEmail: "wichai@staff.example.com",
    idLine: "@wichai_staff",
    feYear: 15,
    engineerDepartment: "CEDT",
    healthInfo: "สุขภาพแข็งแรง",
    foodInfo: "ทานได้ทุกอย่าง",
    medicalCondition: "ไม่มี",
    drugAllergy: "ไม่มี",
    medicine: "ไม่มี",
    gender: "M",
    shirtSize: "L",
    profileType: "STAFF",
  },
  {
    userId: 4,
    baan: { baan_id: 2, baan_name: "บ้านสีน้ำเงิน" },
    name: "สมหญิง",
    surname: "รักงาน",
    nickname: "พี่หญิง",
    contactTel: "088-901-2345",
    contactEmail: "somying@staff.example.com",
    idLine: "@somying_staff",
    feYear: 16,
    engineerDepartment: "CP",
    healthInfo: "สุขภาพแข็งแรง",
    foodInfo: "ทานได้ทุกอย่าง",
    medicalCondition: "ไม่มี",
    drugAllergy: "ไม่มี",
    medicine: "ไม่มี",
    gender: "F",
    shirtSize: "S",
    profileType: "STAFF",
  },
];

// ==================== MOCK CLASSROOMS ====================

export const mockClassrooms: Array<Classroom> = [
  {
    classId: 1,
    subject: "TPAT3",
    baanId: 1,
  },
  {
    classId: 2,
    subject: "MATHS",
    baanId: 1,
  },
  {
    classId: 3,
    subject: "PHYSICS",
    baanId: 2,
  },
  {
    classId: 4,
    subject: "CHEMISTRY",
    baanId: 2,
  },
];

// ==================== MOCK SCHEDULES ====================

export const mockSchedules: Array<Schedule> = [
  {
    scheduleId: 1,
    startTime: "2026-01-20T09:00:00Z",
    endTime: "2026-01-20T12:00:00Z",
    classId: 1,
  },
  {
    scheduleId: 2,
    startTime: "2026-01-20T13:00:00Z",
    endTime: "2026-01-20T16:00:00Z",
    classId: 2,
  },
  {
    scheduleId: 3,
    startTime: "2026-01-21T09:00:00Z",
    endTime: "2026-01-21T12:00:00Z",
    classId: 3,
  },
  {
    scheduleId: 4,
    startTime: "2026-01-21T13:00:00Z",
    endTime: "2026-01-21T16:00:00Z",
    classId: 4,
  },
];

// ==================== MOCK MATERIALS ====================

export const mockMaterials: Array<Material> = [
  {
    materialId: 1,
    title: "TPAT3 เอกสารประกอบการสอน สัปดาห์ที่ 1",
    description: "เอกสารประกอบการสอนวิชา TPAT3 เรื่องความสัมพันธ์และฟังก์ชัน",
    modifiedAt: "2026-01-15T10:00:00Z",
    fileUrl: "/materials/tpat3-week1.pdf",
    classId: 1,
  },
  {
    materialId: 2,
    title: "แบบฝึกหัดคณิตศาสตร์ เรื่องแคลคูลัส",
    description: "แบบฝึกหัดเรื่องแคลคูลัสเบื้องต้น พร้อมเฉลย",
    modifiedAt: "2026-01-16T14:00:00Z",
    fileUrl: "/materials/maths-calculus-exercise.pdf",
    classId: 2,
  },
  {
    materialId: 3,
    title: "สรุปสูตรฟิสิกส์ กลศาสตร์",
    description: "สรุปสูตรสำคัญเรื่องกลศาสตร์",
    modifiedAt: "2026-01-17T09:00:00Z",
    fileUrl: "/materials/physics-mechanics-formulas.pdf",
    classId: 3,
  },
  {
    materialId: 4,
    title: "ตารางธาตุและสมบัติ",
    description: "ตารางธาตุพร้อมสมบัติทางเคมีที่สำคัญ",
    modifiedAt: "2026-01-17T11:00:00Z",
    fileUrl: "/materials/chemistry-periodic-table.pdf",
    classId: 4,
  },
];

// ==================== MOCK ANNOUNCEMENTS ====================

export const mockAnnouncements: Array<Announcement> = [
  {
    announcementId: 1,
    title: "ยินดีต้อนรับสู่วิชา TPAT3",
    description:
      "ยินดีต้อนรับน้องๆ ทุกคนเข้าสู่วิชา TPAT3 อย่าลืมทำการบ้านและทบทวนบทเรียนเป็นประจำนะครับ",
    announcedAt: "2026-01-15T08:00:00Z",
    classId: 1,
  },
  {
    announcementId: 2,
    title: "สอบกลางภาควิชาคณิตศาสตร์",
    description:
      "สอบกลางภาคในวันที่ 15 กุมภาพันธ์ 2026 ขอให้ทุกคนเตรียมตัวให้ดี",
    announcedAt: "2026-01-16T15:00:00Z",
    classId: 2,
  },
  {
    announcementId: 3,
    title: "ตารางเรียนชดเชยวิชาฟิสิกส์",
    description:
      "เนื่องจากวันหยุดราชการ จะมีการเรียนชดเชยในวันเสาร์ที่ 25 มกราคม 2026",
    announcedAt: "2026-01-18T10:00:00Z",
    classId: 3,
  },
  {
    announcementId: 4,
    title: "ทดลองเคมี - อย่าลืมชุดปฏิบัติการ",
    description:
      "สัปดาห์หน้าเราจะทำการทดลองเคมี กรุณานำชุดปฏิบัติการมาด้วยนะครับ",
    announcedAt: "2026-01-17T14:00:00Z",
    classId: 4,
  },
];

// ==================== MOCK CAMPER ANSWERS ====================

export const mockCamperAnswers: Array<CamperAnswer> = [
  {
    answerId: 1,
    answers: "A,B,C,D,A",
    camperId: 1,
    questionNumber: 1,
    testType: "PRETEST",
    subject: "TPAT3",
    qType: "MCQ",
  },
  {
    answerId: 2,
    answers:
      "การหาความสัมพันธ์ระหว่างตัวแปร x และ y สามารถทำได้โดยการใช้สูตร y = mx + c",
    camperId: 1,
    questionNumber: 5,
    testType: "PRETEST",
    subject: "TPAT3",
    qType: "SAQ",
  },
  {
    answerId: 3,
    answers: "B,C,A,D,B",
    camperId: 2,
    questionNumber: 1,
    testType: "PRETEST",
    subject: "MATHS",
    qType: "MCQ",
  },
];

// ==================== MOCK EXAM SOLUTIONS ====================

export const mockExamSolutions: Array<ExamSolution> = [
  {
    solutionId: 1,
    testType: "PRETEST",
    subject: "TPAT3",
    qType: "MCQ",
    questionNumber: 1,
    exams:
      "ข้อใดคือคำนิยามของฟังก์ชัน? A) ความสัมพันธ์ที่แต่ละค่า x มีค่า y เพียงค่าเดียว B) ความสัมพันธ์ใดๆ C) กราฟเส้นตรง D) สมการ",
    solutions: "A",
  },
  {
    solutionId: 2,
    testType: "PRETEST",
    subject: "TPAT3",
    qType: "SAQ",
    questionNumber: 5,
    exams: "อธิบายความหมายของความชันในสมการเส้นตรง y = mx + c",
    solutions:
      "ค่าความชัน m แสดงถึงอัตราการเปลี่ยนแปลงของ y เมื่อ x เพิ่มขึ้น 1 หน่วย หรือความชันของเส้นตรง",
  },
  {
    solutionId: 3,
    testType: "POSTTEST",
    subject: "PHYSICS",
    qType: "MCQ",
    questionNumber: 1,
    exams:
      "กฎการเคลื่อนที่ข้อที่ 1 ของนิวตันคืออะไร? A) F=ma B) วัตถุคงสภาพ C) แรงต้านอากาศ D) ความเร่ง",
    solutions: "B",
  },
];

// ==================== MOCK SCORES ====================

export const mockScores: Array<Score> = [
  {
    scoreId: 1,
    camperId: 1,
    testType: "PRETEST",
    subject: "TPAT3",
    gradedAt: "2026-01-18T15:30:00Z",
    score: 85.5,
  },
  {
    scoreId: 2,
    camperId: 2,
    testType: "PRETEST",
    subject: "MATHS",
    gradedAt: "2026-01-18T16:00:00Z",
    score: 92.0,
  },
  {
    scoreId: 3,
    camperId: 1,
    testType: "POSTTEST",
    subject: "PHYSICS",
    gradedAt: "2026-02-15T14:00:00Z",
    score: 88.5,
  },
];

// ==================== MOCK ATTENDANCE ====================

export const mockAttendances: Array<Attendance> = [
  {
    attendanceId: 1,
    date: "2026-01-20T00:00:00Z",
    title: "เช็คชื่อเช้า",
    description: "เช็คชื่อหน้าเสาธง",
  },
  {
    attendanceId: 2,
    date: "2026-01-20T00:00:00Z",
    title: "เช็คชื่อก่อนนอน",
    description: "เช็คชื่อที่บ้าน",
  },
  {
    attendanceId: 3,
    date: "2026-01-21T00:00:00Z",
    title: "เช็คชื่อเช้า",
    description: "เช็คชื่อหน้าเสาธง",
  },
];

// ==================== MOCK ATTENDANCE LOGS ====================

export const mockAttendanceLogs: Array<AttendanceLog> = [
  {
    attendanceLogId: 1,
    camperId: 1,
    staffId: 3,
    attendanceId: 1,
    timestamp: "2026-01-20T06:30:00Z",
  },
  {
    attendanceLogId: 2,
    camperId: 2,
    staffId: 3,
    attendanceId: 1,
    timestamp: "2026-01-20T06:31:00Z",
  },
  {
    attendanceLogId: 3,
    camperId: 1,
    staffId: 4,
    attendanceId: 2,
    timestamp: "2026-01-20T22:00:00Z",
  },
];

// ==================== MOCK FEEDBACK ====================

export const mockFeedbacks: Array<Feedback> = [
  {
    feedbackId: 1,
    title: "ชอบวิชานี้มาก",
    description: "วิชา TPAT3 สนุกและเข้าใจง่ายค่ะ พี่สอนดีมากเลยค่ะ",
    datetime: "2026-01-19T20:00:00Z",
    classId: 1,
  },
  {
    feedbackId: 2,
    title: "อาหารอร่อยมาก",
    description: "อาหารในค่ายอร่อยทุกมื้อเลยครับ ขอบคุณพ่อครัวมากๆ",
    datetime: "2026-01-20T12:30:00Z",
    classId: null,
  },
];

// ==================== MOCK REMARKS ====================

export const mockRemarks: Array<Remark> = [
  {
    remarkId: 1,
    staffId: 3,
    title: "บ้านสีแดงทำดีมาก",
    note: "น้องๆ บ้านสีแดงมีความรับผิดชอบและช่วยเหลือกันเป็นอย่างดี",
    createdAt: "2026-01-20T21:00:00Z",
    baanId: 1,
    staffNickname: ""
  },
  {
    remarkId: 2,
    staffId: 4,
    title: "ควรปรับปรุงความเป็นระเบียบ",
    note: "บ้านสีน้ำเงินควรปรับปรุงความเป็นระเบียบเรียบร้อยของบ้านเพิ่มเติม",
    createdAt: "2026-01-21T08:00:00Z",
    baanId: 2,
    staffNickname: ""
  },
];

// ==================== MOCK BOARDS ====================

export const mockBoards: Array<Board> = [
  {
    boardId: 1,
    subject: "TPAT3",
    topic: "ไม่เข้าใจโจทย์ข้อ 15",
    description:
      "พี่ครับ ผมไม่เข้าใจวิธีทำโจทย์ข้อ 15 ในใบงานครับ ช่วยอธิบายหน่อยได้ไหมครับ",
    classId: 1,
    timestamp: "2026-01-19T19:00:00Z",
    resolved: true,
    camperId: 1,
  },
  {
    boardId: 2,
    subject: "MATHS",
    topic: "สูตรแคลคูลัสเรื่องอินทิเกรต",
    description: "ขอสอบถามเกี่ยวกับวิธีหาอินทิเกรตของฟังก์ชันตรีโกณมิติครับ",
    classId: 2,
    timestamp: "2026-01-20T15:30:00Z",
    resolved: false,
    camperId: 2,
  },
];

// ==================== MOCK CONVERSATIONS ====================

export const mockConversations: Array<Conversation> = [
  {
    conversationId: 1,
    message:
      "น้องลองดูที่สูตรการแยกตัวประกอบก่อนนะครับ จะช่วยให้ทำโจทย์ข้อนี้ง่ายขึ้น",
    userId: 3,
    boardId: 1,
    timestamp: "2026-01-19T19:15:00Z",
  },
  {
    conversationId: 2,
    message: "ขอบคุณพี่ครับ ผมเข้าใจแล้วครับ",
    userId: 1,
    boardId: 1,
    timestamp: "2026-01-19T19:30:00Z",
  },
  {
    conversationId: 3,
    message:
      "สำหรับการหาอินทิเกรตของฟังก์ชันตรีโกณมิติ ให้ใช้สูตรพื้นฐานและการแทนค่านะครับ",
    userId: 4,
    boardId: 2,
    timestamp: "2026-01-20T16:00:00Z",
  },
];

// ==================== MOCK STAFFS ====================

export const mockStaffs: Array<Staff> = [
  {
    userId: 201,
    baan: { baan_id: 1, baan_name: "บ้านสีแดง" },
    name: "Thanakorn",
    surname: "Sukprasert",
    nickname: "Korn",
    contactTel: "0891234567",
    contactEmail: "thanakorn.su@camp.org",
    idLine: "korn_eng",
    feYear: 2563,
    engineerDepartment: "CP",
    healthInfo: "No allergies",
    foodInfo: "Halal",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "M",
    shirtSize: "L",
    profileType: "STAFF",
  },
  {
    userId: 202,
    baan: { baan_id: 1, baan_name: "บ้านสีแดง" },
    name: "Supattra",
    surname: "Wongsa",
    nickname: "Ploy",
    contactTel: "0982345678",
    contactEmail: "supattra.w@camp.org",
    idLine: "ploy_ie",
    feYear: 2564,
    engineerDepartment: "IE",
    healthInfo: "Asthma",
    foodInfo: "No seafood",
    medicalCondition: "Asthma",
    drugAllergy: "",
    medicine: "",
    gender: "F",
    shirtSize: "S",
    profileType: "STAFF",
  },
  {
    userId: 203,
    baan: { baan_id: 2, baan_name: "บ้านสีน้ำเงิน" },
    name: "Nattapong",
    surname: "Kittisak",
    nickname: "Boss",
    contactTel: "0913456789",
    contactEmail: "nattapong.k@camp.org",
    idLine: "boss_mech",
    feYear: 2562,
    engineerDepartment: "ME",
    healthInfo: "No medical condition",
    foodInfo: "Vegetarian",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "M",
    shirtSize: "XL",
    profileType: "STAFF",
  },
  {
    userId: 204,
    baan: { baan_id: 2, baan_name: "บ้านสีน้ำเงิน" },
    name: "Chayut",
    surname: "Sirisomboon",
    nickname: "Yu",
    contactTel: "0864567890",
    contactEmail: "chayut.s@camp.org",
    idLine: "yu_ee",
    feYear: 2563,
    engineerDepartment: "EE",
    healthInfo: "Allergic to penicillin",
    foodInfo: "No beef",
    medicalCondition: "",
    drugAllergy: "Penicillin",
    medicine: "",
    gender: "M",
    shirtSize: "M",
    profileType: "STAFF",
  },
  {
    userId: 205,
    baan: { baan_id: 3, baan_name: "บ้านสีเหลือง" },
    name: "Kanyarat",
    surname: "Boonyawat",
    nickname: "Mint",
    contactTel: "0955678901",
    contactEmail: "kanyarat.b@camp.org",
    idLine: "mint_env",
    feYear: 2564,
    engineerDepartment: "ENV",
    healthInfo: "No allergies",
    foodInfo: "No spicy",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "F",
    shirtSize: "S",
    profileType: "STAFF",
  },
  {
    userId: 206,
    baan: { baan_id: 3, baan_name: "บ้านสีเหลือง" },
    name: "Piyawat",
    surname: "Thongdee",
    nickname: "Ohm",
    contactTel: "0846789012",
    contactEmail: "piyawat.t@camp.org",
    idLine: "ohm_ai",
    feYear: 2565,
    engineerDepartment: "AI",
    healthInfo: "Migraine",
    foodInfo: "No pork",
    medicalCondition: "Migraine",
    drugAllergy: "",
    medicine: "",
    gender: "M",
    shirtSize: "M",
    profileType: "STAFF",
  },
  {
    userId: 207,
    baan: { baan_id: 0, baan_name: "-" },
    name: "Siriporn",
    surname: "Rattanakorn",
    nickname: "Aom",
    contactTel: "0927890123",
    contactEmail: "siriporn.r@camp.org",
    idLine: "aom_admin",
    feYear: 2561,
    engineerDepartment: "ADME",
    healthInfo: "No medical issues",
    foodInfo: "Normal",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "F",
    shirtSize: "M",
    profileType: "STAFF",
  },
  {
    userId: 208,
    baan: { baan_id: 4, baan_name: "บ้านที่ 4" },
    name: "Teerapat",
    surname: "Klangjai",
    nickname: "Pat",
    contactTel: "0818901234",
    contactEmail: "teerapat.k@camp.org",
    idLine: "pat_aero",
    feYear: 2563,
    engineerDepartment: "AERO",
    healthInfo: "Dust allergy",
    foodInfo: "No peanuts",
    medicalCondition: "",
    drugAllergy: "Dust",
    medicine: "",
    gender: "M",
    shirtSize: "L",
    profileType: "STAFF",
  },
  {
    userId: 209,
    baan: { baan_id: 4, baan_name: "บ้านที่ 4" },
    name: "Phitchaya",
    surname: "Meesuk",
    nickname: "Fah",
    contactTel: "0979012345",
    contactEmail: "phitchaya.m@camp.org",
    idLine: "fah_chem",
    feYear: 2564,
    engineerDepartment: "CHE",
    healthInfo: "No allergies",
    foodInfo: "Vegan",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "F",
    shirtSize: "XS",
    profileType: "STAFF",
  },
  {
    userId: 210,
    baan: { baan_id: 5, baan_name: "บ้านที่ 5" },
    name: "Worachet",
    surname: "Saelim",
    nickname: "Jet",
    contactTel: "0830123456",
    contactEmail: "worachet.s@camp.org",
    idLine: "jet_semi",
    feYear: 2565,
    engineerDepartment: "SEMI",
    healthInfo: "No medical issues",
    foodInfo: "No shellfish",
    medicalCondition: "",
    drugAllergy: "",
    medicine: "",
    gender: "M",
    shirtSize: "L",
    profileType: "STAFF",
  },
];
