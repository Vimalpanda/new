package com.example.controller;

import com.example.service.UserService;
import com.example.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";  
    }

    
    
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {

        User user = userService.checkLogin(username, password);

        if (user != null) {
            model.addAttribute("username", user.getUsername());
            model.addAttribute("role", user.getRole().getName());
            return "login_success";
        }

        
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }
}
