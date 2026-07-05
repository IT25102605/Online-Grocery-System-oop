package com.grocery.oopproject.web;

import com.grocery.oopproject.domain.Customer;
import com.grocery.oopproject.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customers/list";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "customers/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam(required = false) String address,
                           @RequestParam(required = false) String phone,
                           Model model) {
        try {
            customerService.register(name, email, password, address, phone);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "customers/register";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "redirect:/login";
    }

    @PostMapping("/login")
    public String login() {
        return "redirect:/login";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userId");
        String userType = (String) session.getAttribute("userType");
        if (userId == null || !"CUSTOMER".equals(userType)) {
            return "redirect:/login";
        }
        model.addAttribute("customer", customerService.find(userId));
        return "customers/profile";
    }

    @GetMapping("/profile/edit")
    public String profileEditForm(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userId");
        String userType = (String) session.getAttribute("userType");
        if (userId == null || !"CUSTOMER".equals(userType)) {
            return "redirect:/login";
        }
        model.addAttribute("customer", customerService.find(userId));
        return "customers/profile-edit";
    }

    @PostMapping("/profile/edit")
    public String updateProfile(@RequestParam String name,
                                @RequestParam(required = false) String password,
                                HttpSession session,
                                Model model) {
        String userId = (String) session.getAttribute("userId");
        String userType = (String) session.getAttribute("userType");
        if (userId == null || !"CUSTOMER".equals(userType)) {
            return "redirect:/login";
        }
        try {
            Customer c = customerService.updateProfile(userId, name, password);
            session.setAttribute("sessionUser", c);
            session.setAttribute("userName", c.getName());
            model.addAttribute("customer", c);
            return "redirect:/customers/profile";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("customer", customerService.find(userId));
            return "customers/profile-edit";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable String id, Model model) {
        model.addAttribute("customer", customerService.find(id));
        return "customers/edit";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable String id,
                         @RequestParam String name,
                         @RequestParam String email,
                         @RequestParam(required = false) String address,
                         @RequestParam(required = false) String phone,
                         Model model) {
        try {
            customerService.update(id, name, email, address, phone);
            return "redirect:/customers";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("customer", customerService.find(id));
            return "customers/edit";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id) {
        customerService.delete(id);
        return "redirect:/customers";
    }
}
