# Architecture Overview

## Design

The application follows a simple 3-class OOP design:

```
Main.java
  └── handles user input/output loop
      └── TaskManager.java
            └── manages a List<Task>
                  └── Task.java
                        └── stores id, title, description, status
```

## Class Responsibilities

| Class | Responsibility |
|-------|---------------|
| `Main` | Entry point, UI loop, reads user input |
| `TaskManager` | Add, complete, delete, list tasks |
| `Task` | Data model, auto-incremented ID |

## Future Improvements

- Persist tasks to a file (JSON or CSV)
- Add due dates and priority levels
- Build a simple GUI with JavaFX
