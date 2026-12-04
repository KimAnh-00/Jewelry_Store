package com.example.selling_jewelry.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "nvarchar(255)", nullable = false)
    private String name; // Tên loại: Nhẫn kim cương, Dây chuyền vàng 18k...
}