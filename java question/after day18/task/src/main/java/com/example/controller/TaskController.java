package com.example.controller;

import com.example.model.Task;
import com.example.model.User;
import com.example.service.TaskService;
import com.example.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

   
    @GetMapping
    public String viewAllTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        return "task_list";
    }

   
    @GetMapping("/create")
    public String showCreateTaskForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("users", userService.getAllUsers());  // for assigning
        return "task_form";
    }

   
    @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task, @RequestParam Long userId) {
        User user = userService.getUserById(userId);
        task.setAssignee(user);
        task.setStatus("OPEN");
        taskService.createTask(task);
        return "redirect:/tasks";
    }

   
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

   
    @GetMapping("/edit/{id}")
    public String editTaskForm(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id).orElse(null);

        model.addAttribute("task", task);
        model.addAttribute("users", userService.getAllUsers());
        return "task_edit_form";
    }

   
    @PostMapping("/update")
    public String updateTask(@ModelAttribute Task task, @RequestParam Long userId) {
        User user = userService.getUserById(userId);
        task.setAssignee(user);
        taskService.updateTask(task);
        return "redirect:/tasks";
    }

   
    @GetMapping("/mytasks/{username}")
    public String viewMyTasks(@PathVariable String username, Model model) {
        User user = userService.findByUsername(username);
        List<Task> tasks = taskService.getTasksForUser(user);
        model.addAttribute("tasks", tasks);
        return "my_tasks";
    }

   
    @PostMapping("/status/{taskId}")
    public String updateStatus(@PathVariable Long taskId, @RequestParam String status) {
        taskService.updateTaskStatus(taskId, status);
        return "redirect:/tasks";
    }
}
