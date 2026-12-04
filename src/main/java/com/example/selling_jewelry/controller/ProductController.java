package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.entity.Product;
import com.example.selling_jewelry.repository.CategoryRepository;
import com.example.selling_jewelry.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductController(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // 1. Hiển thị trang quản lý sản phẩm
    @GetMapping
    public String showProductPage(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("product", new Product());
        return "product";
    }

    // 2. Xử lý thêm hoặc cập nhật sản phẩm
    @PostMapping("/add")
    public String addProduct(@ModelAttribute("product") Product product,
                             @RequestParam("imageFile") MultipartFile imageFile) {

        if (!imageFile.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path uploadPath = Paths.get("src/main/resources/static/images/");

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path filePath = uploadPath.resolve(fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                product.setImageUrl(fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            if (product.getId() != null) {
                Product existingProduct = productRepository.findById(product.getId()).orElse(null);
                if (existingProduct != null) {
                    product.setImageUrl(existingProduct.getImageUrl());
                }
            }
        }

        productRepository.save(product);
        return "redirect:/products";
    }

    // 3. Xử lý xóa sản phẩm (Đã đổi sang kiểu Integer)
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            if (product.getImageUrl() != null) {
                try {
                    Path imagePath = Paths.get("src/main/resources/static/images/").resolve(product.getImageUrl());
                    Files.deleteIfExists(imagePath);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            productRepository.delete(product);
        }
        return "redirect:/products";
    }

    // 4. Xử lý sửa sản phẩm (Đã đổi sang kiểu Integer)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            model.addAttribute("product", product);
            model.addAttribute("products", productRepository.findAll());
            model.addAttribute("categories", categoryRepository.findAll());
            return "product";
        }
        return "redirect:/products";
    }
}