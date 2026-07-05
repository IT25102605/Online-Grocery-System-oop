package com.grocery.oopproject.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Exposes session-based user info to every Thymeleaf template
 * so they can conditionally show/hide UI elements by role.
 */
@ControllerAdvice
public class SessionAdvice {

    @ModelAttribute
    public void addSessionAttributes(HttpSession session, Model model) {
        String userType = (String) session.getAttribute("userType");
        String userId = (String) session.getAttribute("userId");
        String userName = (String) session.getAttribute("userName");

        boolean loggedIn = userId != null && userType != null && !userType.isEmpty();

        model.addAttribute("userType", userType != null ? userType : "");
        model.addAttribute("userId", userId != null ? userId : "");
        model.addAttribute("userName", userName != null ? userName : "");
        model.addAttribute("isLoggedIn", loggedIn);
        model.addAttribute("isAdmin", loggedIn && "ADMIN".equals(userType));
        model.addAttribute("isCustomer", loggedIn && "CUSTOMER".equals(userType));
    }
}
