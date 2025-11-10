package com.techflow.gerenciadordetarefas;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) { tasks.add(task); }

    public List<Task> getTasks() { return tasks; }

    public Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) return task;
        }
        return null;
    }

    public void updateTask(int id, String title, String description, boolean completed) {
        Task task = findTaskById(id);
        if (task != null) {
            task.setTitle(title);
            task.setDescription(description);
            task.setCompleted(completed);
        }
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }
}
