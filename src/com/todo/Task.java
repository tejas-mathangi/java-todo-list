package com.todo;

public class Task {

    int id;
    String title;
    boolean isDone;

    // Creates a new task with the given id and title. isDone is always false at the start.
    Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.isDone = false;
    }

    // Returns the id of this task.
    int getId() {
        return id;
    }

    // Returns the title of this task.
    String getTitle() {
        return title;
    }

    // Returns true if the task is done, false if it is still pending.
    boolean isDone() {
        return isDone;
    }

    // Marks this task as done.
    void markDone() {
        isDone = true;
    }

    // Returns a human-readable string like "[1] Buy milk - Pending" or "[2] Read book - Done".
    @Override
    public String toString() {
        String status = isDone ? "Done" : "Pending";
        return "[" + id + "] " + title + " - " + status;
    }
}
