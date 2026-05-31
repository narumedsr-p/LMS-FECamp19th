FE Camp Web - Developer Guide

---

## Getting Started

### Prerequisites

- Node.js 18+
- npm

### Setup

**1. Install dependencies**

```bash
npm install
```

**2. Create `.env.local`** in the project root:

```env
# Backend API URL
NEXT_PUBLIC_API_URL=http://localhost:8080/api

# NextAuth secret (required for login)
AUTH_SECRET=your-random-secret-here
```

Generate a secure `AUTH_SECRET`:

```bash
openssl rand -base64 32
```

> `NEXT_PUBLIC_API_URL` defaults to `http://localhost:8000/api` if omitted.

**3. Start the development server**

```bash
npm run dev
```

Open [http://localhost:3000](http://localhost:3000) in your browser.

---

### Database Enums

```typescript
// Subject types
enum SUBJECT {
  TPAT3 = "TPAT3",
  MATHS = "MATHS",
  PHYSICS = "PHYSICS",
  CHEMISTRY = "CHEMISTRY",
}

// Test types
enum TESTTYPE {
  PRETEST = "PRETEST",
  POSTTEST = "POSTTEST",
  FINALTEST = "FINALTEST",
}

// Profile types
enum PROFILETYPE {
  CAMPER = "CAMPER",
  STAFF = "STAFF",
}

// Engineer departments
enum ENGINEERDEPARTMENT {
  SOFTWARE = "SOFTWARE",
  MECHANICAL = "MECHANICAL",
  ELECTRICAL = "ELECTRICAL",
  CIVIL = "CIVIL",
  CHEMICAL = "CHEMICAL",
}
```

### Core Entities

**User System:**

- `User` - Base user account
- `Role` - User roles (Admin, Instructor, etc.)
- `Permission` - Granular permissions
- `Camper` - Student profile
- `Staff` - Staff member profile

**Academic System:**

- `Classroom` - Class sessions
- `Schedule` - Class schedules
- `Material` - Learning materials
- `Announcement` - Class announcements
- `Attendance` - Attendance records

**Assessment System:**

- `CamperAnswer` - Student answers
- `ExamSolution` - Correct solutions
- `Score` - Test scores
- `Feedback` - Instructor feedback

**Community System:**

- `Baan` - Student groups/houses
- `Board` - Discussion boards
- `Conversation` - Messages/threads

All types are located in:

- `/types/userTypes.d.ts` - User and profile types
- `/types/classTypes.d.ts` - Academic and system types

### Available Scripts

| Script                   | Description                             |
| ------------------------ | --------------------------------------- |
| `npm run dev`            | Start development server with Turbopack |
| `npm run build`          | Build for production                    |
| `npm run start`          | Start production server                 |
| `npm run lint`           | Run ESLint                              |
| `npm run lint:fix`       | Auto-fix ESLint issues                  |
| `npm run lint:strict`    | TypeScript type checking                |
| `npm run prettier:check` | Check code formatting                   |
| `npm run prettier:clean` | Auto-format code                        |

---

## Git Workflow

### Commit Message Convention

We use **Conventional Commits** enforced by Commitlint and Husky.

#### Commit Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

#### Commit Types

| Type       | Description            | Example                                   |
| ---------- | ---------------------- | ----------------------------------------- |
| `feat`     | New feature            | `feat(auth): add login functionality`     |
| `fix`      | Bug fix                | `fix(navbar): resolve mobile menu issue`  |
| `docs`     | Documentation          | `docs(readme): update setup instructions` |
| `style`    | Code style changes     | `style(button): fix indentation`          |
| `refactor` | Code refactoring       | `refactor(types): restructure user types` |
| `test`     | Tests                  | `test(api): add user endpoint tests`      |
| `chore`    | Maintenance            | `chore(deps): update dependencies`        |
| `perf`     | Performance            | `perf(api): optimize query performance`   |
| `ci`       | CI/CD changes          | `ci(github): add deploy workflow`         |
| `build`    | Build system           | `build(webpack): update config`           |
| `revert`   | Revert previous commit | `revert: feat(auth): add login`           |

#### Examples

**Good commits:**

```bash
git commit -m "feat(classroom): add file upload dialog"
git commit -m "fix(types): correct Subject enum capitalization"
git commit -m "docs(api): document authentication endpoints"
git commit -m "refactor(components): extract shared button logic"
```

**Bad commits:**

```bash
git commit -m "updated stuff"
git commit -m "Fixed bug"
git commit -m "feat: Added new thing"
```

### Branch Strategy

```bash
main        # Production-ready code
feat/*   # New features
fix/*       # Bug fixes
hotfix/*    # Urgent production fixes
```

### Rebasing

#### Why Rebase?

- Keeps commit history linear and clean
- Makes code review easier
- Avoids unnecessary merge commits

#### Basic Rebase Workflow

**1. Update your branch with latest changes:**

```bash
# Make sure you're on your feature branch
git checkout feature/my-feature

# Fetch latest changes
git fetch origin

# Rebase onto develop (or main)
git rebase origin/develop
```

**2. Resolve conflicts (if any):**

````bash
# Fix conflicts in your editor
# Then stage resolved files
git add .

# Continue rebase
git rebase --continue

# Or abort if needed
git rebase --abort

#### Interactive Rebase

Clean up your commits before merging:

```bash
# Rebase last 3 commits
git rebase -i HEAD~3

# In the editor:
# pick abc123 feat(auth): add login
# squash def456 fix typo          # Combine this with previous
# reword ghi789 feat(auth): add signup  # Edit commit message
````

**Commands:**

- `pick` - Keep commit as-is
- `reword` - Keep commit, edit message
- `squash` - Combine with previous commit
- `fixup` - Like squash, but discard message
- `drop` - Remove commit

#### Rebase Best Practices

**DO:**

- Rebase feature branches regularly to stay updated
- Use interactive rebase to clean up work-in-progress commits
- Please use `--force-with-lease` instead of `--force`
- Please Rebase before creating pull requests

**DON'T:**

- Rebase public/shared branches (main, develop)
- Rebase after others have pulled your branch
- Force push without `--force-with-lease`

---

## Project Structure

```
feCamp-web/
├── app/                          # Next.js App Router
│   ├── globals.css              # Global styles with Tailwind
│   ├── layout.tsx               # Root layout
│   └── page.tsx                 # Home page
│
├── components/                   # React components
│   ├── auth/                    # Authentication components
│   │   └── LogOutDialog.tsx
│   ├── homePage/                # Home page components
│   │   ├── announcementCard.tsx
│   │   └── classroom/           # Classroom features
│   │       ├── addFileDialog.tsx
│   │       ├── DeleteFileDialog.tsx
│   │       └── FileDownloadCard.tsx
│   ├── shared/                  # Shared components
│   │   ├── Footer.tsx
│   │   └── Navbar.tsx
│   └── ui/                      # UI components (shadcn/ui)
│       ├── alert-dialog.tsx
│       ├── button.tsx
│       ├── card.tsx
│       └── ...
│
├── data/                        # Mock data
│   └── mockData.ts             # Comprehensive test data
│
├── lib/                         # Utilities
│   └── utils.ts                # Helper functions
│
├── types/                       # TypeScript definitions
│   ├── classTypes.d.ts         # Academic/system types
│   ├── userTypes.d.ts          # User/profile types
│   └── Global.d.ts             # Global types
│
├── public/                      # Static assets
│
├── .husky/                      # Git hooks
├── commitlint.config.ts         # Commit message rules
├── eslint.config.mjs            # ESLint configuration
├── next.config.ts               # Next.js configuration
├── postcss.config.js            # PostCSS configuration
├── tsconfig.json                # TypeScript configuration
└── package.json                 # Dependencies
```

---

## 📝 Development Guidelines

### 1. Type Safety

**Always use TypeScript types:**

```typescript
//  Good
const classroom: Classroom = {
  classroomId: "1",
  subject: SUBJECT.MATHS,
  // ...
};

//  Bad
const classroom = {
  classroomId: "1",
  subject: "MATHS", // Should use enum
  // ...
};
```

**Import types from type files:**

```typescript
import { User, Camper } from "@/types/userTypes";
import { Classroom, SUBJECT } from "@/types/classTypes";
```

### 2. Component Structure

```typescript
// components/MyComponent.tsx
import { FC } from 'react';

interface MyComponentProps {
  title: string;
  onSubmit: () => void;
}

export const MyComponent: FC<MyComponentProps> = ({ title, onSubmit }) => {
  return (
    <div>
      <h1>{title}</h1>
      <button onClick={onSubmit}>Submit</button>
    </div>
  );
};
```

### 3. Using Mock Data

```typescript
import { mockUsers, mockCampers, mockClassrooms } from "@/data/mockData";

// Use in development
const users = mockUsers;
const classroom = mockClassrooms[0];
```

### 4. Styling with Tailwind

```tsx
// Use utility classes
<div className="bg-background flex items-center gap-4 rounded-lg p-4">
  <h2 className="text-2xl font-bold">Title</h2>
</div>;

// Use cn() for conditional classes
import { cn } from "@/lib/utils";

<button
  className={cn(
    "rounded px-4 py-2",
    isActive && "bg-primary text-white",
    disabled && "cursor-not-allowed opacity-50",
  )}
>
  Click Me
</button>;
```

### 5. Code Quality

**Before committing:**

```bash
# Format code
npm run prettier:clean

# Fix linting issues
npm run lint:fix

# Check types
npm run lint:strict
```

**Husky will automatically:**

- Lint staged files
- Check commit message format
- Run type checking

---

### Type Errors

1. Run type checking:

```bash
npm run lint:strict
```

2. Check type imports:

```typescript
// Use .d.ts extension in type files
import type { User } from "@/types/userTypes";
```

## Additional Resources

- [Next.js Documentation](https://nextjs.org/docs)
- [React Documentation](https://react.dev)
- [TypeScript Handbook](https://www.typescriptlang.org/docs/)
- [Tailwind CSS](https://tailwindcss.com/docs)
- [Conventional Commits](https://www.conventionalcommits.org/)
- [Git Rebase Guide](https://git-scm.com/docs/git-rebase)
- [Chat GPT, Claude, whatever at least don't copy paste the code from LLM]

---
