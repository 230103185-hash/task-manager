package com.taskmanager;

public class Task {
    private static int counter = 1;

    private int id;
    private String title;
    private String description;
    private boolean completed;

    public Task(String title, String description) {
        this.id = counter++;
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public String toString() {
        String status = completed ? "[DONE]" : "[PENDING]";
        return String.format("#%d %s %s - %s", id, status, title, description);
    }
}
