package com.habsida.moragoproject.webConfing;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MVCConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {

        registry.addViewController("/api/user").setViewName("user");
        registry.addViewController("/api/admin").setViewName("admin");
        registry.addViewController("/api/register").setViewName("register");
        registry.addViewController("/api/login").setViewName("login");
    }
}
