package com.example.service;

import com.example.model.Task;
import com.example.model.User;
import com.example.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    public Task createTask(Task task) {
        return taskRepository.save(task);
    }


    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    
    public Task updateTask(Task task) {
        return taskRepository.save(task);
    }

    
    public List<Task> getTasksForUser(User user) {
        return taskRepository.findByAssignee(user);
    }

    
    public Task updateTaskStatus(Long taskId, String status) {
        Optional<Task> optionalTask = taskRepository.findById(taskId);

        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            task.setStatus(status);
            return taskRepository.save(task);
        }

        return null;
    }
}
