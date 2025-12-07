package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/customer/dashboard")
    public String showDashboard() {
        return "customer-dashboard";
    }
}