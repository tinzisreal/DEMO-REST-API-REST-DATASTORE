// src/main/java/com/company/students/security/ApiSecurityConfig.java
package com.company.students.security;

import io.jmix.core.JmixSecurityFilterChainOrder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ApiSecurityConfig {

    @Bean
    @Order(JmixSecurityFilterChainOrder.CUSTOM)
    public SecurityFilterChain apiChain(HttpSecurity http) throws Exception {
        http.securityMatcher("/api/**")
                .csrf(csrf -> csrf.disable())              // REST nên tắt CSRF
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/api/**").authenticated()
                )
                .httpBasic(Customizer.withDefaults())      // dùng Basic Auth
                .cors(Customizer.withDefaults());
        return http.build();
    }
}
