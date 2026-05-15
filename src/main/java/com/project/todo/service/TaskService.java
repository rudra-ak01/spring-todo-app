package com.project.todo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.todo.model.Task;
import com.project.todo.model.User;
import com.project.todo.repository.TaskRepository;
import com.project.todo.repository.UserRepository;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repo;

    @Autowired
    private UserRepository userrepo;

    public Task createTask(Long userId, Task task) {
        @SuppressWarnings("null")
        User user = userrepo.findById(userId).orElseThrow();
        task.setUser(user);
        return repo.save(task);
    }

    @SuppressWarnings("null")
    public Task createTask(Task task) {
        return repo.save(task);
    }

    public List<Task> getAllTask() {
        return repo.findAll();
    }

    public List<Task> getTaskByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    @SuppressWarnings("null")
    public Task getTaskById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task updateTask(Long id, Task updatedTask) {
        @SuppressWarnings("null")
        Task task = repo.findById(id).orElseThrow();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.isCompleted());
        return repo.save(task);
    }

    @SuppressWarnings("null")
    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

}
