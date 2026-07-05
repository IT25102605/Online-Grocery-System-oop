package com.grocery.oopproject.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Registers the AdminInterceptor on admin-only URL paths.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AdminInterceptor adminInterceptor;

    public WebConfig(AdminInterceptor adminInterceptor) {
        this.adminInterceptor = adminInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminInterceptor)
                .addPathPatterns(
                        "/admin",
                        "/admins/**",
                        "/customers",
                        "/customers/*/edit",
                        "/customers/*/delete",
                        "/products/**",
                        "/reviews/add",
                        "/reviews/*/edit",
                        "/reviews/*/delete"
                )
                .excludePathPatterns(
                        "/css/**",
                        "/js/**",
                        "/customers/profile",
                        "/customers/profile/edit"
                );
    }
}
