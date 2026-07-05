package com.grocery.oopproject.web;

import com.grocery.oopproject.domain.Admin;
import com.grocery.oopproject.domain.Customer;
import com.grocery.oopproject.service.AdminService;
import com.grocery.oopproject.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Unified login / logout controller.
 * Tries customer credentials first, then admin.
 */
@Controller
public class LoginController {

    private final CustomerService customerService;
    private final AdminService adminService;

    public LoginController(CustomerService customerService, AdminService adminService) {
        this.customerService = customerService;
        this.adminService = adminService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpServletRequest request,
                        Model model) {
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }

        // Try customer first
        try {
            Customer c = customerService.login(email, password);
            HttpSession session = request.getSession(true);
            session.setAttribute("sessionUser", c);
            session.setAttribute("userId", c.getUserId());
            session.setAttribute("userName", c.getName());
            session.setAttribute("userType", "CUSTOMER");
            return "redirect:/";
        } catch (RuntimeException ignored) {}

        // Try admin
        try {
            Admin a = adminService.login(email, password);
            HttpSession session = request.getSession(true);
            session.setAttribute("sessionUser", a);
            session.setAttribute("userId", a.getUserId());
            session.setAttribute("userName", a.getName());
            session.setAttribute("userType", "ADMIN");
            return "redirect:/";
        } catch (RuntimeException ignored) {}

        model.addAttribute("error", "Invalid email or password");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
