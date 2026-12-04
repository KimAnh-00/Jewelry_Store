package com.example.selling_jewelry.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDateTime orderDate; // Ngày mua
    private Double totalAmount; // Tổng tiền đơn hàng
    private String status; // Trạng thái: Mới, Đã vận chuyển, Đã thanh toán

    private String phone;   // Thêm Số điện thoại nhận hàng
    private String address; // Thêm Địa chỉ giao hàng

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account; // Tài khoản người đặt mua
}