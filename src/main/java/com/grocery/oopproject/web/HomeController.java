package com.grocery.oopproject.web;

import com.grocery.oopproject.service.CartService;
import com.grocery.oopproject.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductService productService;
    private final CartService cartService;

    public HomeController(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        model.addAttribute("products", productService.findAll());
        String userId = (String) session.getAttribute("userId");
        String userType = (String) session.getAttribute("userType");
        if ("CUSTOMER".equals(userType) && userId != null) {
            try {
                var cart = cartService.find(userId);
                model.addAttribute("cart", cart);
                model.addAttribute("cartTotal", cart.calculateTotal());
            } catch (Exception ignored) {}
        }
        return "index";
    }

    @GetMapping("/admin")
    public String adminDashboard() {
        return "admin/dashboard";
    }
}
