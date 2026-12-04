package com.example.selling_jewelry.repository;

import com.example.selling_jewelry.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    // Hàm này giúp Spring Boot tự động tìm tài khoản dựa theo tên đăng nhập
    Account findByUsername(String username);
}