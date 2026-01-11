package org.main.handlingsecurity.security;


import lombok.RequiredArgsConstructor;
import org.main.handlingsecurity.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.Header;


@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    // inject the customUserDetailsService
    private final CustomUserDetailsService customUserDetailsService;

    // Create and return a BCryptPasswordEncoder bean for securely hashing passwords
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                // Disable CSRF protection (not recommended for production; enables cross-site request forgery attacks)
                .csrf(AbstractHttpConfigurer::disable)
                // Disable frame options in headers to allow embedding in frames (e.g., for H2 console)
                .headers(headerConfigurer -> headerConfigurer
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::disable)
                )
                // Configure authorization rules for HTTP requests
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        // Allow unrestricted access to H2 database console paths
                        .requestMatchers("/h2-console/**").permitAll()
                        // Allow unrestricted access to login and registration pages
                        .requestMatchers("/login-page").permitAll()
                        .requestMatchers("/registration-page").permitAll()
                        // Require ADMIN authority for admin-related paths
                        .requestMatchers("/admin/**").hasAnyAuthority("ADMIN")
                        // Require USER or ADMIN authority for user-related paths
                        .requestMatchers("/user/**").hasAnyAuthority("USER","ADMIN")
                        // Require full authentication for any other request
                        .anyRequest().fullyAuthenticated()
                )
                // Configure form-based login
                .formLogin(formLoginConfigurer -> formLoginConfigurer
                        // Specify the custom login page URL
                        .loginPage("/login-page")
                        // Redirect to login page with error parameter on failure
                        .failureUrl("/login-page?error=true")
                        // Redirect to dashboard on successful login, always use this URL
                        .defaultSuccessUrl("/dashboard",true)
                )
                // Set the custom UserDetailsService for loading user details during authentication
                .userDetailsService(customUserDetailsService)
                // Build the SecurityFilterChain
                .build();
    }
}
