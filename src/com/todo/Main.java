package com.todo;

public class Main {

    // Entry point of the app. Creates one TaskManager and one ConsoleUI,
    // then runs the menu loop until the user chooses to exit.
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        ConsoleUI ui = new ConsoleUI();

        boolean running = true;

        while (running) {
            ui.showMenu();
            int choice = ui.getChoice();

            switch (choice) {
                case 1:
                    // Add a new task
                    String title = ui.getTitle();
                    manager.addTask(title);
                    ui.showMessage("Task added!");
                    break;

                case 2:
                    // Show all tasks
                    ui.showTasks(manager.getTasks());
                    break;

                case 3:
                    // Mark a task as done
                    ui.showTasks(manager.getTasks());
                    int doneId = ui.getId();
                    manager.markDone(doneId);
                    ui.showMessage("Task marked as done.");
                    break;

                case 4:
                    // Delete a task
                    ui.showTasks(manager.getTasks());
                    int deleteId = ui.getId();
                    manager.deleteTask(deleteId);
                    ui.showMessage("Task deleted.");
                    break;

                case 5:
                    // Exit the app
                    ui.showMessage("Goodbye!");
                    running = false;
                    break;

                default:
                    ui.showMessage("Invalid choice. Please enter 1 to 5.");
            }
        }
    }
}

