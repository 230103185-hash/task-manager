package com.taskmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("=== Task Manager ===");

        do {
            System.out.println("\n1. Add task");
            System.out.println("2. View all tasks");
            System.out.println("3. Complete task");
            System.out.println("4. Delete task");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Task title: ");
                    String title = scanner.nextLine();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine();
                    manager.addTask(new Task(title, desc));
                    System.out.println("Task added!");
                    break;
                case 2:
                    manager.printTasks();
                    break;
                case 3:
                    System.out.print("Task ID to complete: ");
                    int completeId = scanner.nextInt();
                    manager.completeTask(completeId);
                    break;
                case 4:
                    System.out.print("Task ID to delete: ");
                    int deleteId = scanner.nextInt();
                    manager.deleteTask(deleteId);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
