package com.HGApp.homeapplication.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // مهم جداً لفتح استقبال الـ POST requests
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // بيفتح كل الأبواب بدون تسجيل دخول
                );
        return http.build();
    }
}