
package com.example.demo.pro.Config;

import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Admin URLs
                .requestMatchers("/hi/dashboard/**")
                .hasRole("ADMIN")
//                .requestMatchers("/hi/dashboard/add")
//                .permitAll()

                // User URL
                .requestMatchers("/user/dashboard")
                .hasRole("USER")
                
                .requestMatchers("/hi/dashboard/delete/**")
                .hasRole("ADMIN")
                // Other URLs
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .successHandler((request, response, authentication) -> {

                    boolean isAdmin = authentication.getAuthorities()
                        .stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

                    if (isAdmin) {
                        response.sendRedirect("/hi/dashboard");
                    } else {
                        response.sendRedirect("/user/dashboard");
                    }
                })
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


