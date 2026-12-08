package com.procurement.procurement_system_new;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class EmployeeController {

    private final PurchaseRequestRepository requestRepository;

    public EmployeeController(PurchaseRequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    // Purchase Requests
    @GetMapping("/employee/requests")
    public String requests(Model model) {
        model.addAttribute("purchaseRequest", new PurchaseRequest());
        model.addAttribute(
            "requests",
            requestRepository.findAllByOrderByRequestedAtDesc()
        );
        return "employee-requests";
    }

    // Submit Purchase Request
    @PostMapping("/employee/requests/add")
    public String addRequest(
            @ModelAttribute("purchaseRequest") PurchaseRequest purchaseRequest,
            RedirectAttributes redirectAttributes) {

        purchaseRequest.setStatus("PENDING");
        purchaseRequest.setRequestedAt(LocalDateTime.now());

        requestRepository.save(purchaseRequest);

        redirectAttributes.addFlashAttribute(
            "successMessage",
            "Purchase request submitted successfully!"
        );

        return "redirect:/employee/requests";
    }

    // Purchase Orders
    @GetMapping("/employee/orders")
    public String orders() {
        return "employee-orders";
    }

    // Available Suppliers
    @GetMapping("/employee/suppliers")
    public String suppliers() {
        return "employee-suppliers";
    }

    // Employee Reports
    @GetMapping("/employee/reports")
    public String reports(Model model) {
        model.addAttribute(
            "requests",
            requestRepository.findAllByOrderByRequestedAtDesc()
        );
        return "employee-reports";
    }

    // Employee Profile
    @GetMapping("/employee/profile")
    public String profile() {
        return "employee-profile";
    }

    // Notifications
    @GetMapping("/employee/notifications")
    public String notifications() {
        return "employee-notifications";
    }
}
