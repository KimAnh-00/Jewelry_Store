package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Khi khách hàng vào địa chỉ gốc "localhost:8080/", hàm này sẽ chạy (vd:http://localhost:8080/products)
    @GetMapping("/")
    public String showHomePage(Model model) {
        // Lấy tất cả sản phẩm gửi ra giao diện
        model.addAttribute("products", productRepository.findAll());
        return "index"; // Gọi file index.html
    }
}