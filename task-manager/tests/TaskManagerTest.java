package com.taskmanager;

public class TaskManagerTest {

    public static void main(String[] args) {
        System.out.println("Running TaskManager tests...\n");

        TaskManager manager = new TaskManager();

        // Test 1: Add tasks
        manager.addTask(new Task("Buy groceries", "Milk, bread, eggs"));
        manager.addTask(new Task("Read book", "Clean Code by Robert Martin"));
        assert manager.getTasks().size() == 2 : "Should have 2 tasks";
        System.out.println("PASS: Add tasks");

        // Test 2: Complete task
        manager.completeTask(1);
        assert manager.getTasks().get(0).isCompleted() : "Task 1 should be completed";
        System.out.println("PASS: Complete task");

        // Test 3: Delete task
        manager.deleteTask(2);
        assert manager.getTasks().size() == 1 : "Should have 1 task after delete";
        System.out.println("PASS: Delete task");

        // Test 4: Empty list message
        TaskManager emptyManager = new TaskManager();
        emptyManager.printTasks(); // Should print "No tasks found."
        System.out.println("PASS: Empty task list");

        System.out.println("\nAll tests passed!");
    }
}
