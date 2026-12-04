package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.entity.Category;
import com.example.selling_jewelry.repository.CategoryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    // Kết nối với repository để lấy dữ liệu
    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // 1. Hiển thị trang danh sách loại trang sức
    @GetMapping
    public String showCategoryPage(Model model) {
        List<Category> list = categoryRepository.findAll(); // Lấy hết dữ liệu từ SQL Server lên
        model.addAttribute("categories", list); // Gửi danh sách sang giao diện HTML
        model.addAttribute("category", new Category()); // Tạo ô trống để người dùng nhập mới
        return "category"; // Sẽ mở file tên là category.html
    }

    // 2. Xử lý khi người dùng bấm nút "Thêm mới"
    @PostMapping("/add")
    public String addCategory(@ModelAttribute("category") Category category) {
        categoryRepository.save(category); // Lưu trực tiếp xuống SQL Server
        return "redirect:/categories"; // Lưu xong thì tải lại trang để thấy kết quả
    }
}