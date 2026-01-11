package com.assignment.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.assignment.dao.TaskDao;
import com.assignment.entity.Task;
import com.assignment.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired private TaskDao taskDao;

    @Override public Task createTask(Task t) { return taskDao.save(t); }
    
    @Override public Task updateTask(Long id, Task details) {
        Task t = getTaskById(id);
        t.setTitle(details.getTitle());
        t.setDescription(details.getDescription());
        t.setCompleted(details.isCompleted());
        return taskDao.save(t);
    }

    @Override 
    public void deleteTask(Long id) { taskDao.deleteById(id); }
    
    @Override 
    public List<Task> getAllTasks() { return taskDao.findAll(); }
    
    @Override 
    public Task getTaskById(Long id) { 
        return taskDao.findById(id).orElseThrow(() -> new RuntimeException("Task not found")); 
    }

//    @Override 
//    public List<Task> getTasksByUsername(String username) {
//        // This assumes you add 'String createdBy' to your Task model
//        return taskDao.findAll().stream()
//                .filter(t -> t.getTitle().contains(username)) // Simplified logic for now
//                .toList();
//    }
    
    @Override 
    public List<Task> getTasksByUsername(String username) {
        return taskDao.findByUsername(username);
    }
}