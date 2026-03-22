# Commit Log

| Step | Commit Message | What Changed and Why |
|------|----------------|----------------------|
| 1 | `chore: set up project folders and empty files` | Created the folder structure, `.gitignore`, `README.md`, `COMMITS.md`, and empty Java class shells. This gives us a clean starting point and a git history from the very beginning. |
| 2 | `feat: add Task class with id, title, and isDone` | Implemented `Task.java` — a plain class with three fields (`id`, `title`, `isDone`), a constructor, a `markDone()` method, and a `toString()` for readable output. |
| 3 | `feat: add TaskManager with add, view, complete, delete` | Implemented `TaskManager.java` — holds the `ArrayList<Task>`, manages the next id counter, and provides the four core operations. It never prints anything; printing is left to the UI layer. |
| 4 | `feat: add ConsoleUI and Main — app is now working` | Implemented `ConsoleUI.java` (all Scanner and System.out logic) and `Main.java` (the while loop that ties everything together). The app is now fully usable from the terminal. |
| 5 | `docs: add comments, complete README and COMMITS` | Added plain-English `//` comments above every method in all four files. Filled in `README.md` with compile/run instructions. Filled in this `COMMITS.md` table. |
