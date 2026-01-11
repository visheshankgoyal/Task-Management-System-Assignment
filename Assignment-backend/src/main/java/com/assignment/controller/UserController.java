package com.assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.entity.Task;
import com.assignment.service.TaskService;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired private TaskService taskService;

    @GetMapping("/my-tasks/{username}")
    public ResponseEntity<?> getMyTasks(@PathVariable String username) {
        return ResponseEntity.ok(taskService.getTasksByUsername(username));
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<?> updateMyTask(@PathVariable Long id, @RequestBody Task t) {
        return ResponseEntity.ok(taskService.updateTask(id, t));
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> deleteMyTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted");
    }
}