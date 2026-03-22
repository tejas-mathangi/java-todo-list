# To-Do List App

A simple terminal-based To-Do List application written in Java.
Lets you add tasks, view them, mark them done, and delete them — all from the command line.

---

## How to Compile

```bash
javac -d out src/com/todo/*.java
```

## How to Run

```bash
java -cp out com.todo.Main
```

---

## Features

1. Add a task
2. View all tasks (numbered list)
3. Mark a task as done
4. Delete a task

The app runs in a loop showing a menu until you type **5** to exit.
Tasks only live while the app is running — nothing is saved to a file.

---

## Project Structure

```
todo-app/
├── .gitignore
├── README.md
├── COMMITS.md
└── src/
    └── com/todo/
        ├── Task.java          ← A task object (id, title, isDone)
        ├── TaskManager.java   ← Holds the list, add/view/complete/delete
        ├── ConsoleUI.java     ← All printing and user input lives here
        └── Main.java          ← Entry point, starts the app loop
```

---

## Requirements

- Java JDK 11 or higher
- No external libraries or build tools needed

