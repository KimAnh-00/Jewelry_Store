package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.entity.Orders;
import com.example.selling_jewelry.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // 1. Hiển thị trang danh sách tất cả các đơn hàng
    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "admin_orders"; // Sẽ gọi file admin_orders.html
    }

    // 2. Thay đổi trạng thái đơn hàng (Mới -> Đã vận chuyển -> Đã thanh toán)
    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable("id") Integer id, @RequestParam("status") String status) {
        Orders order = orderRepository.findById(id).orElse(null);
        if (order != null) {
            order.setStatus(status);
            orderRepository.save(order); // Lưu cập nhật vào DB
        }
        return "redirect:/admin/orders";
    }
}