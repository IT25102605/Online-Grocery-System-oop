package com.grocery.oopproject.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Blocks non-admin users from accessing admin-only routes.
 * Redirects to /login if not logged in, or to / if logged in but not admin.
 */
@Component
public class AdminInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        String userType = session != null ? (String) session.getAttribute("userType") : null;
        String userId = session != null ? (String) session.getAttribute("userId") : null;

        if ("ADMIN".equals(userType)) {
            return true; // Admin can access everything
        }

        // Not admin — block
        if (userId != null) {
            response.sendRedirect("/"); // logged-in customer → back to store
        } else {
            response.sendRedirect("/login"); // not logged in → login
        }
        return false;
    }
}
