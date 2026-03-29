package com.example.secure.security.config;

import jakarta.servlet.Filter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.RequestMapping;

@Configuration
@EnableWebSecurity
@EnableAsync
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF since we're using JWTs
                .csrf(csrf -> csrf.disable())

                // Set session management to stateless
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Handle unauthorized attempts


                // Define URL authorization rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()  // Allow public access to authentication endpoints
                        .requestMatchers("/roles/**").permitAll()
                        .requestMatchers("/api/screens/**").permitAll()
                        .requestMatchers("/api/users/**").permitAll()
                        .requestMatchers("/api/csv/**").permitAll()
                        .requestMatchers("/api/schedule/**").permitAll()
                        .requestMatchers("/validate-token").permitAll()
                        .requestMatchers("/api/employees/**").permitAll()
                        .requestMatchers("/WEB-INF/views/**").permitAll()
                         .requestMatchers("/workers/**").permitAll()
                        .requestMatchers("/register").permitAll()
                        .requestMatchers("/login","/token").permitAll()
                        .requestMatchers("/api/demo/all").hasRole("ADMIN")
                        .requestMatchers("/home").permitAll()
                        .requestMatchers("/expenses/**").permitAll()
                        .requestMatchers("/inventory/**").permitAll()
                        .requestMatchers("/ledger/**").permitAll()
                        .anyRequest().authenticated()  // All other requests require authentication
                )

                // Set the custom authentication provider
                .authenticationProvider(authenticationProvider)

                // Add the JWT authentication filter before the UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
