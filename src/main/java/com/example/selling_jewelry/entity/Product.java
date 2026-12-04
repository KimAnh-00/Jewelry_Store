package com.example.selling_jewelry.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Ép kiểu nvarchar(255) để lưu tiếng Việt có dấu
    @Column(columnDefinition = "nvarchar(255)")
    private String name;

    // Ép kiểu nvarchar(MAX) cho mô tả vì đôi khi bạn sẽ nhập đoạn text dài
    @Column(columnDefinition = "nvarchar(MAX)")
    private String description;

    private Double price; // Giá bán
    private Integer quantity; // Số lượng tồn kho
    private String imageUrl; // Ảnh sản phẩm

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category; // Thuộc loại trang sức nào
}