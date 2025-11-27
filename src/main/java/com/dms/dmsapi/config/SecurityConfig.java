package com.dms.dmsapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**", "/h2-console/**").permitAll()
                        .anyRequest().permitAll() // For MVP, we handle auth in controller or use simple session check.
                                                  // Ideally, we should secure endpoints, but for simplicity in this
                                                  // phase
                                                  // and given the manual session handling in AuthController, we permit
                                                  // all
                                                  // and let the controller logic check session if needed, or refine
                                                  // this later.
                                                  // Actually, let's keep it open for now to avoid 403s during initial
                                                  // dev
                                                  // and rely on our manual session checks or add a filter later.
                )
                .headers(headers -> headers.frameOptions(frame -> frame.disable())); // For H2 console

        return http.build();
    }
}
