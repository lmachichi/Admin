
package com.appsaaas.fintech.common.config;

// Configuration Spring.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configuration HTTP.
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

// Méthodes HTTP.
import org.springframework.http.HttpMethod;

// Gestion des sessions.
import org.springframework.security.config.http.SessionCreationPolicy;

// Chaîne de filtres.
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        // Règles d'accès aux endpoints.
        http.authorizeHttpRequests(authorize -> authorize

                // Connexion publique.
                .requestMatchers("/api/auth/login").permitAll()

                // Création d'un tenant publique.
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/tenants"
                ).permitAll()

                // Toutes les autres routes nécessitent
                // une authentification valide.
                .requestMatchers("/error").permitAll()

                .anyRequest().authenticated()
        );

        // Application sans session HTTP.
        http.sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

        // Désactivation CSRF pour notre API Bearer JWT.
        http.csrf(csrf -> csrf.disable());

        // Configuration de l'authentification JWT.
        http.oauth2ResourceServer(oauth2 -> oauth2

                .jwt(jwt -> jwt

                        // Utilise notre convertisseur personnalisé.
                        .jwtAuthenticationConverter(
                                new com.appsaaas.fintech.common.config.JwtAuthenticationConverter()
                        )
                )
        );

        return http.build();
    }
}
