package com.procurement.procurement_system_new;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PurchaseOrderController {

    // 1. Supplier Purchase Orders
    @GetMapping("/supplier/orders")
    public String orders(Model model) {

        model.addAttribute("orders", List.of(
            Map.of(
                "id", "PO-1001",
                "product", "Laptop",
                "quantity", 20,
                "status", "Pending"
            ),
            Map.of(
                "id", "PO-1002",
                "product", "Office Chairs",
                "quantity", 50,
                "status", "Approved"
            ),
            Map.of(
                "id", "PO-1003",
                "product", "Printers",
                "quantity", 10,
                "status", "Completed"
            )
        ));

        return "supplier-orders";
    }

    // 2. Supplier Quotations
    @GetMapping("/supplier/quotations")
    public String quotations(Model model) {

        model.addAttribute("quotations", List.of(
            Map.of(
                "id", "QT-501",
                "product", "Laptop",
                "price", 45000,
                "status", "Submitted"
            ),
            Map.of(
                "id", "QT-502",
                "product", "Office Chairs",
                "price", 3500,
                "status", "Under Review"
            ),
            Map.of(
                "id", "QT-503",
                "product", "Printers",
                "price", 18000,
                "status", "Accepted"
            )
        ));

        return "supplier-quotations";
    }

    // 3. Supplier Deliveries
    @GetMapping("/supplier/deliveries")
    public String deliveries(Model model) {

        List<Map<String, Object>> deliveries = List.of(
            Map.of(
                "id", "DL-201",
                "orderId", "PO-1001",
                "date", "15-Dec-2026",
                "status", "Processing",
                "remarks", "Order is being prepared"
            ),
            Map.of(
                "id", "DL-202",
                "orderId", "PO-1002",
                "date", "18-Dec-2026",
                "status", "In Transit",
                "remarks", "Shipment is on the way"
            ),
            Map.of(
                "id", "DL-203",
                "orderId", "PO-1003",
                "date", "10-Dec-2026",
                "status", "Delivered",
                "remarks", "Successfully delivered"
            )
        );

        model.addAttribute("deliveries", deliveries);

        model.addAttribute("totalDeliveries", deliveries.size());

        long deliveredCount = deliveries.stream()
            .filter(d -> "Delivered".equals(d.get("status")))
            .count();

        long inTransitCount = deliveries.stream()
            .filter(d -> "In Transit".equals(d.get("status")))
            .count();

        long pendingCount = deliveries.stream()
            .filter(d -> "Processing".equals(d.get("status")))
            .count();

        model.addAttribute("deliveredCount", deliveredCount);
        model.addAttribute("inTransitCount", inTransitCount);
        model.addAttribute("pendingCount", pendingCount);

        return "supplier-deliveries";
    }

    // 4. Supplier Order History
    @GetMapping("/supplier/order-history")
    public String history(Model model) {

        model.addAttribute("history", List.of(
            Map.of(
                "id", "PO-0901",
                "product", "Keyboard",
                "quantity", 30,
                "amount", 45000,
                "date", "01-Nov-2026"
            ),
            Map.of(
                "id", "PO-0902",
                "product", "Mouse",
                "quantity", 40,
                "amount", 20000,
                "date", "12-Nov-2026"
            ),
            Map.of(
                "id", "PO-0903",
                "product", "Monitor",
                "quantity", 15,
                "amount", 150000,
                "date", "25-Nov-2026"
            )
        ));

        return "supplier-order-history";
    }

    // 5. Supplier Profile
    @GetMapping("/supplier/profile")
    public String profile(Model model) {

        model.addAttribute("profile", Map.of(
            "company", "ABC Technologies Pvt. Ltd.",
            "contact", "Rahul Kumar",
            "email", "abc@example.com",
            "phone", "9876543210",
            "address", "Bengaluru, Karnataka",
            "category", "IT Equipment",
            "status", "Active"
        ));

        return "supplier-profile";
    }

    // 6. Supplier Notifications
    @GetMapping("/supplier/notifications")
    public String notifications(Model model) {

        model.addAttribute("notifications", List.of(
            Map.of(
                "message", "New purchase order PO-1001 received",
                "date", "08-Dec-2026",
                "status", "New"
            ),
            Map.of(
                "message", "Quotation QT-503 accepted",
                "date", "07-Dec-2026",
                "status", "Read"
            ),
            Map.of(
                "message", "Delivery DL-203 completed",
                "date", "06-Dec-2026",
                "status", "Read"
            )
        ));

        return "supplier-notifications";
    }
}