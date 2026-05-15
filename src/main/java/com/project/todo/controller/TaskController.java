package com.project.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.todo.model.Task;
import com.project.todo.model.User;
import com.project.todo.repository.UserRepository;
import com.project.todo.service.TaskService;

@RestController
@RequestMapping("/tasks")
@CrossOrigin("*")
public class TaskController {

    @Autowired
    private TaskService service;

    @Autowired
    private UserRepository userRepo;

    // Create task for logged-in user
    @PostMapping
    public Task createTask(@RequestBody Task task) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return service.createTask(user.getId(), task);
    }

    // Get tasks for logged-in user
    @GetMapping
    public List<Task> getTasks() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return service.getTaskByUser(user.getId());
    }

    // Update task
    @PutMapping("/{id}")
    public Task update(
            @PathVariable Long id,
            @RequestBody Task task) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task existingTask = service.getTaskById(id);

        if (!existingTask.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        return service.updateTask(id, task);
    }

    // Delete task
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task existingTask = service.getTaskById(id);

        if (!existingTask.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        service.deleteTask(id);

        return "Task deleted successfully";
    }
}