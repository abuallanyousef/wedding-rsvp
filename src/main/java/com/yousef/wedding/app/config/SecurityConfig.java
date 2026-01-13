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
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(frame -> frame.disable()))
            .authorizeHttpRequests(auth -> auth

                // allow the static RSVP page + static assets
                .requestMatchers("/", "/rsvp.html", "/css/**", "/js/**", "/images/**", "/favicon.ico").permitAll()

                // allow your public GET endpoints
                .requestMatchers("/public/**").permitAll()

                // IMPORTANT: allow POST submit (this is what is currently giving 401)
                .requestMatchers(HttpMethod.POST, "/public/rsvp").permitAll()
                .requestMatchers(HttpMethod.POST, "/public/rsvp/**").permitAll()

                // allow H2 console
                .requestMatchers("/h2-console/**").permitAll()

                // everything else requires login
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
