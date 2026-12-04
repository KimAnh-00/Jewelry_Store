package com.example.selling_jewelry.controller;

import com.example.selling_jewelry.entity.CartItem;
import com.example.selling_jewelry.entity.Orders;
import com.example.selling_jewelry.entity.Product;
import com.example.selling_jewelry.entity.Account;
import com.example.selling_jewelry.repository.OrderRepository;
import com.example.selling_jewelry.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CartController(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String showCart(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();
        double total = cart.stream().mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity()).sum();
        model.addAttribute("cart", cart);
        model.addAttribute("total", total);
        return "cart";
    }

    @GetMapping("/add/{id}")
    public String addToCart(@PathVariable("id") Integer id, HttpSession session) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
            if (cart == null) cart = new ArrayList<>();
            boolean isExist = false;
            for (CartItem item : cart) {
                if (item.getProduct().getId().equals(id)) {
                    item.setQuantity(item.getQuantity() + 1);
                    isExist = true;
                    break;
                }
            }
            if (!isExist) cart.add(new CartItem(product, 1));
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable("id") Integer id, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null) {
            cart.removeIf(item -> item.getProduct().getId().equals(id));
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart";
    }

    // KHÁCH HÀNG ẤN XÁC NHẬN ĐẶT HÀNG
    @PostMapping("/checkout")
    public String checkout(HttpSession session, @RequestParam String address, @RequestParam String phone) {
        Account user = (Account) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login"; // Chưa đăng nhập thì bắt quay lại đăng nhập
        }

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null && !cart.isEmpty()) {
            double total = cart.stream().mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity()).sum();

            Orders order = new Orders();
            order.setAccount(user); // Gắn tài khoản người mua
            order.setPhone(phone);
            order.setAddress(address);
            order.setOrderDate(LocalDateTime.now());
            order.setTotalAmount(total);
            order.setStatus("Mới"); // Trạng thái mặc định ban đầu

            orderRepository.save(order); // Lưu vào SQL Server
            session.removeAttribute("cart"); // Đặt hàng xong thì làm trống giỏ hàng
        }
        return "redirect:/"; // Quay về trang chủ
    }
}