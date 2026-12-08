
package com.procurement.procurement_system_new;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    private final PurchaseRequestRepository requestRepository;

    public AdminController(PurchaseRequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    // Admin Employees
    @GetMapping("/admin/employees")
    public String employees() {
        return "admin-employees";
    }

    // Admin Purchases
    @GetMapping("/admin/purchases")
    public String purchases() {
        return "admin-purchases";
    }

    // View Employee Purchase Requests
    @GetMapping("/admin/requests")
    public String requests(Model model) {

        model.addAttribute("requests",
                requestRepository.findAllByOrderByRequestedAtDesc());

        return "admin-requests";
    }

    // Approve Purchase Request
    @PostMapping("/admin/requests/approve/{id}")
    public String approveRequest(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        PurchaseRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Request not found"));

        if ("PENDING".equals(request.getStatus())) {
            request.setStatus("APPROVED");
            requestRepository.save(request);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Purchase request approved successfully!");
        }

        return "redirect:/admin/requests";
    }

    // Reject Purchase Request
    @PostMapping("/admin/requests/reject/{id}")
    public String rejectRequest(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        PurchaseRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Request not found"));

        if ("PENDING".equals(request.getStatus())) {
            request.setStatus("REJECTED");
            requestRepository.save(request);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Purchase request rejected!");
        }

        return "redirect:/admin/requests";
    }

    // Admin Reports
    @GetMapping("/admin/reports")
    public String reports() {
        return "admin-reports";
    }

    // Admin Settings
    @GetMapping("/admin/settings")
    public String settings() {
        return "admin-settings";
    }
}
