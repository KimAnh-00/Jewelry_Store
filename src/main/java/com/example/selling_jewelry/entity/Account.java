package com.example.selling_jewelry.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String username; // Tên đăng nhập (phải là duy nhất)

    @Column(nullable = false)
    private String password; // Mật khẩu

    @Column(columnDefinition = "nvarchar(255)")
    private String fullName; // Họ và tên hiển thị

    private String role; // Quyền: "ADMIN" hoặc "USER"
}