package com.todo;

import java.util.ArrayList;

public class TaskManager {

    // The list that holds all tasks.
    private ArrayList<Task> tasks = new ArrayList<>();

    // Keeps track of the next id to assign to a new task.
    private int nextId = 1;

    // Creates a new Task with the given title and adds it to the list.
    public void addTask(String title) {
        tasks.add(new Task(nextId, title));
        nextId++;
    }

    // Returns the full list of tasks so other classes can read them.
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    // Finds the task with the given id and marks it as done.
    // Prints an error message if no task with that id exists.
    public void markDone(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markDone();
                return;
            }
        }
        System.out.println("No task found with id " + id + ".");
    }

    // Removes the task with the given id from the list.
    // Prints an error message if no task with that id exists.
    public void deleteTask(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                return;
            }
        }
        System.out.println("No task found with id " + id + ".");
    }
}

