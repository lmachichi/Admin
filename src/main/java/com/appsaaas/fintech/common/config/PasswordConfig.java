
package com.appsaaas.fintech.common.config;

// Permet de déclarer un bean Spring.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Interface utilisée pour encoder et vérifier les mots de passe.
import org.springframework.security.crypto.password.PasswordEncoder;

// Algorithme BCrypt pour sécuriser les mots de passe.
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class PasswordConfig {

    // Spring crée cet objet une seule fois
    // et le met à disposition des autres composants.
    @Bean
    public PasswordEncoder passwordEncoder() {

        // BCrypt transforme le mot de passe en hash sécurisé.
        return new BCryptPasswordEncoder();
    }
}
