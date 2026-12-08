package com.procurement.procurement_system_new;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SupplierController {

    private final SupplierRepository supplierRepository;

    // Constructor injection
    public SupplierController(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    // Display supplier management page
    @GetMapping("/admin/suppliers")
    public String showAdminSuppliers(Model model) {

        model.addAttribute("supplier", new Supplier());

        model.addAttribute("suppliers",
                supplierRepository.findAll());

        return "admin-suppliers";
    }

    // Add a new supplier
    @PostMapping("/admin/suppliers/add")
    public String addSupplier(
            @ModelAttribute("supplier") Supplier supplier,
            RedirectAttributes redirectAttributes) {

        supplierRepository.save(supplier);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Supplier added successfully!"
        );

        return "redirect:/admin/suppliers";
    }
}