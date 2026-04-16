# Task Manager

A simple command-line task management application built in Java.

---

## Problem Statement

Keeping track of daily tasks without a proper tool leads to missed deadlines and disorganization. This application provides a lightweight, terminal-based solution to manage tasks efficiently without any external dependencies.

---

## Features

- Add tasks with a title and description
- View all tasks with their status (Pending / Done)
- Mark tasks as completed
- Delete tasks by ID
- Unique auto-incremented task IDs

---

## Technology Stack

- **Language:** Java (JDK 8+)
- **Build:** Manual `javac` compilation (no build tool required)
- **Architecture:** OOP with separate `Task`, `TaskManager`, and `Main` classes

---

## Installation

1. Make sure you have Java installed:
   ```bash
   java -version
   ```

2. Clone the repository:
   ```bash
   git clone https://github.com/your-username/task-manager.git
   cd task-manager
   ```

3. Compile the source files:
   ```bash
   javac -d out src/com/taskmanager/*.java
   ```

4. Run the application:
   ```bash
   java -cp out com.taskmanager.Main
   ```

---

## Usage

Once launched, you will see a menu:

```
=== Task Manager ===

1. Add task
2. View all tasks
3. Complete task
4. Delete task
0. Exit
Choose:
```

- Enter `1` to add a new task (you will be prompted for a title and description)
- Enter `2` to list all tasks
- Enter `3` and provide a task ID to mark it as done
- Enter `4` and provide a task ID to remove it
- Enter `0` to exit

---

## Project Structure

```
task-manager/
├── src/
│   └── com/taskmanager/
│       ├── Main.java          # Entry point
│       ├── Task.java          # Task model
│       └── TaskManager.java   # Business logic
├── tests/
│   └── TaskManagerTest.java   # Manual tests
├── docs/
│   └── architecture.md        # Design notes
├── assets/                    # Reserved for future UI assets
├── README.md
├── .gitignore
└── LICENSE
```

---

## Running Tests

```bash
javac -d out src/com/taskmanager/*.java tests/TaskManagerTest.java
java -cp out com.taskmanager.TaskManagerTest
```
