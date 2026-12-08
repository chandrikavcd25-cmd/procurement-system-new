package com.procurement.procurement_system_new;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Home Page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Admin Login
    @GetMapping("/admin-login")
    public String adminLogin() {
        return "admin-login";
    }

    // Employee Login
    @GetMapping("/employee-login")
    public String employeeLogin() {
        return "employee-login";
    }

    // Supplier Login
    @GetMapping("/supplier-login")
    public String supplierLogin() {
        return "supplier-login";
    }

    // Admin Dashboard
    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    // Employee Dashboard
    @GetMapping("/employee")
    public String employeeDashboard() {
        return "employee-dashboard";
    }

    // Supplier Dashboard
    @GetMapping("/supplier-dashboard")
    public String supplierDashboard() {
        return "supplier-dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}