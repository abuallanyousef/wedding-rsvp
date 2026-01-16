package com.yousef.wedding.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Public RSVP is token-based and called from browser JS => easiest is CSRF disabled.
            // Later (Phase 2/3), we can enable CSRF for admin HTML forms only.
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                // Allow common static + RSVP page
                .requestMatchers(
                    "/", "/index.html", "/rsvp.html", "/favicon.ico",
                    "/error"
                ).permitAll()

                // Allow static folders (Spring Boot static resources)
                .requestMatchers(
                    "/static/**", "/css/**", "/js/**", "/images/**", "/webjars/**"
                ).permitAll()

                // Allow all PUBLIC APIs
                .requestMatchers("/public/**").permitAll()

                // Allow CORS preflight (if browser sends OPTIONS)
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // Protect ADMIN endpoints
                .requestMatchers("/admin/**").authenticated()

                // Default deny (safer for PROD)
                .anyRequest().denyAll()
            )

            // Keep Basic Auth for admin (since your admin already uses it)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
