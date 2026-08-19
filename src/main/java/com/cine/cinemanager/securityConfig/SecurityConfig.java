package com.cine.cinemanager.securityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable) // Desactiva CSRF (necesario para APIs REST stateless)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public/**", "/error").permitAll() // Habilita acceso público
                .anyRequest().authenticated()              // Bloquea cualquier otra ruta que no sea /public
            );

        return http.build();
    }
}