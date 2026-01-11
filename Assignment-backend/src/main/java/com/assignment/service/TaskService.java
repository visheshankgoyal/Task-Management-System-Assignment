package com.assignment.service;

import java.util.List;

import com.assignment.entity.Task;

public interface TaskService {
	Task createTask(Task task);
    Task updateTask(Long id, Task taskDetails);
    void deleteTask(Long id);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    // Needed for Admin 
    List<Task> getTasksByUsername(String username);
}
