package com.medifind.medicine.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    // Demo accounts for a college prototype. Replace with database-backed users before deployment.
    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
            User.withUsername("patient").password(encoder.encode("Patient@123")).roles("PATIENT").build(),
            User.withUsername("pharmacy").password(encoder.encode("Pharmacy@123")).roles("PHARMACY").build(),
            User.withUsername("admin").password(encoder.encode("Admin@123")).roles("ADMIN").build()
        );
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/css/**", "/js/**", "/images/**", "/login", "/error").permitAll()
                .requestMatchers("/patient/**").hasRole("PATIENT")
                .requestMatchers("/pharmacy/**").hasRole("PHARMACY")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .formLogin(form -> form
                .loginPage("/login").permitAll()
                .successHandler((request, response, authentication) -> {
                    var roles = authentication.getAuthorities().toString();
                    if (roles.contains("ROLE_ADMIN")) response.sendRedirect("/admin/dashboard");
                    else if (roles.contains("ROLE_PHARMACY")) response.sendRedirect("/pharmacy/dashboard");
                    else response.sendRedirect("/patient/dashboard");
                }))
            .logout(logout -> logout.logoutSuccessUrl("/").permitAll());
        return http.build();
    }
}
