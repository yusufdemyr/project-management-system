import Link from "next/link";

export default function Home() {
  return (
    <div className="flex min-h-screen flex-col bg-slate-50 dark:bg-slate-950">
      <header className="sticky top-0 z-50 w-full border-b border-slate-200 bg-white/80 backdrop-blur dark:border-slate-800 dark:bg-slate-950/80">
        <div className="container mx-auto flex h-16 items-center justify-between px-4">
          <div className="flex items-center gap-2">
            <div className="h-8 w-8 rounded-lg bg-blue-600 flex items-center justify-center">
              <span className="text-white font-bold">P</span>
            </div>
            <span className="text-lg font-bold text-slate-900 dark:text-slate-50">
              ProjectM
            </span>
          </div>
          <nav className="flex items-center gap-4">
            <Link
              href="/auth/login"
              className="px-4 py-2 text-sm font-medium text-slate-700 hover:text-blue-600 dark:text-slate-300 dark:hover:text-blue-400"
            >
              Sign In
            </Link>
            <Link
              href="/auth/register"
              className="rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 dark:focus:ring-offset-slate-900"
            >
              Get Started
            </Link>
          </nav>
        </div>
      </header>

      <main className="flex-1">
        <section className="container mx-auto flex flex-col items-center justify-center gap-8 py-24 px-4 text-center md:py-32">
          <div className="space-y-4">
            <h1 className="text-4xl font-extrabold tracking-tight text-slate-900 dark:text-slate-50 sm:text-5xl md:text-6xl">
              Manage projects with{" "}
              <span className="text-blue-600">confidence</span>
            </h1>
            <p className="mx-auto max-w-2xl text-lg text-slate-600 dark:text-slate-400 md:text-xl">
              A powerful, intuitive, and modern project management system designed
              to help you track tasks, collaborate with your team, and deliver
              projects on time.
            </p>
          </div>
          <div className="flex flex-col gap-4 sm:flex-row">
            <Link
              href="/auth/register"
              className="inline-flex h-12 items-center justify-center rounded-lg bg-blue-600 px-8 text-base font-medium text-white shadow-lg transition-colors hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 dark:focus:ring-offset-slate-900"
            >
              Start for free
            </Link>
            <Link
              href="/dashboard"
              className="inline-flex h-12 items-center justify-center rounded-lg border border-slate-200 bg-white px-8 text-base font-medium text-slate-900 shadow-sm transition-colors hover:bg-slate-50 focus:outline-none focus:ring-2 focus:ring-slate-500 focus:ring-offset-2 dark:border-slate-800 dark:bg-slate-950 dark:text-slate-50 dark:hover:bg-slate-900 dark:focus:ring-offset-slate-900"
            >
              View Demo
            </Link>
          </div>
        </section>

        <section className="border-t border-slate-200 bg-white py-16 dark:border-slate-800 dark:bg-slate-950">
          <div className="container mx-auto grid gap-8 px-4 sm:grid-cols-2 md:grid-cols-3">
            <div className="rounded-xl border border-slate-100 bg-slate-50 p-6 dark:border-slate-800 dark:bg-slate-900">
              <h3 className="mb-2 text-xl font-bold text-slate-900 dark:text-slate-50">
                Task Tracking
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Create, assign, and track tasks with ease. Monitor progress and
                deadlines with our intuitive visual boards.
              </p>
            </div>
            <div className="rounded-xl border border-slate-100 bg-slate-50 p-6 dark:border-slate-800 dark:bg-slate-900">
              <h3 className="mb-2 text-xl font-bold text-slate-900 dark:text-slate-50">
                Team Collaboration
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Work together seamlessly. Comment on tasks, share files, and keep
                everyone in the loop.
              </p>
            </div>
            <div className="rounded-xl border border-slate-100 bg-slate-50 p-6 dark:border-slate-800 dark:bg-slate-900">
              <h3 className="mb-2 text-xl font-bold text-slate-900 dark:text-slate-50">
                Analytics & Reports
              </h3>
              <p className="text-slate-600 dark:text-slate-400">
                Gain insights into your team's performance with detailed reports
                and visual analytics.
              </p>
            </div>
          </div>
        </section>
      </main>

      <footer className="border-t border-slate-200 bg-white py-8 dark:border-slate-800 dark:bg-slate-950">
        <div className="container mx-auto px-4 text-center text-sm text-slate-600 dark:text-slate-400">
          &copy; {new Date().getFullYear()} Project Management System. All
          rights reserved.
        </div>
      </footer>
    </div>
  );
}
