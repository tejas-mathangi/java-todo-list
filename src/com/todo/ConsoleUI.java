package com.todo;

import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleUI {

    // Scanner reads what the user types in the terminal.
    private Scanner scanner = new Scanner(System.in);

    // Prints the main menu options to the screen.
    public void showMenu() {
        System.out.println("\n===== To-Do List =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark as Done");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.print("Your choice: ");
    }

    // Reads the user's menu choice and returns it as an int.
    // Returns -1 if the user types something that is not a number.
    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Asks the user to type a task title and returns it as a String.
    public String getTitle() {
        System.out.print("Enter task title: ");
        return scanner.nextLine().trim();
    }

    // Asks the user to type a task number (id) and returns it as an int.
    // Returns -1 if the user types something that is not a number.
    public int getId() {
        System.out.print("Enter task number: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Prints all tasks in the list. If the list is empty, says so.
    public void showTasks(ArrayList<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one!");
            return;
        }
        System.out.println("\n--- Your Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // Prints any message to the user.
    public void showMessage(String message) {
        System.out.println(message);
    }
}

