package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.entity.Account;
import com.example.selling_jewelry.repository.AccountRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccountController {

    private final AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Mở trang đăng nhập
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // Xử lí người dùng bấm nút đăng nhập
    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               Model model,
                               HttpSession session) {

        Account account = accountRepository.findByUsername(username);

        if (account != null && account.getPassword().equals(password)) {
            // lưu thông tin người dùng vào Session
            session.setAttribute("loggedInUser", account);

            // Phan quyen: Admin vao trang quan ly, User ve trang chu
            if ("ADMIN".equals(account.getRole())) {
                return "redirect:/products";
            } else {
                return "redirect:/";
            }
        }

        model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
        return "login";
    }

    // xử lý khi người dùng bấm nút đăng xuất
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("loggedInUser"); // Xoa session
        return "redirect:/login"; // Quay ve trang dang nhap
    }

    // mở trang đăng kí
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("account", new Account());
        return "register";
    }

    // xử lí đăng ký tài khoản mới
    @PostMapping("/register")
    public String processRegister(@ModelAttribute("account") Account account) {
        account.setRole("USER"); // Mac dinh khi ky la tai khoan USER
        accountRepository.save(account);
        return "redirect:/login";
    }
}