
package com.appsaaas.fintech.users.api;

import com.appsaaas.fintech.users.domain.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO utilisé pour recevoir les données de création
 * d'un utilisateur.
 *
 * Le rôle demandé est facultatif.
 * Si aucun rôle n'est fourni, USER sera attribué.
 *
 * Le UserService vérifiera ensuite si le rôle demandé
 * est autorisé pour l'utilisateur connecté.
 */
public class CreateUserRequest {

    // ======================================================
    // 1. NOM
    // ======================================================

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 150, message = "Le nom ne peut pas dépasser 150 caractères")
    private String name;

    // ======================================================
    // 2. EMAIL
    // ======================================================

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'adresse email est invalide")
    @Size(max = 180, message = "L'email ne peut pas dépasser 180 caractères")
    private String email;

    // ======================================================
    // 3. MOT DE PASSE
    // ======================================================

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(
            min = 8,
            max = 72,
            message = "Le mot de passe doit contenir entre 8 et 72 caractères"
    )
    private String password;

    // ======================================================
    // 4. RÔLE DEMANDÉ
    // ======================================================

    // Si le client ne fournit aucun rôle,
    // USER sera attribué par défaut.
    private UserRole role = UserRole.USER;

    // ======================================================
    // 5. CONSTRUCTEURS
    // ======================================================

    public CreateUserRequest() {
    }

    // Constructeur conservé pour les tests existants.
    public CreateUserRequest(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Constructeur permettant également de préciser le rôle.
    public CreateUserRequest(
            String name,
            String email,
            String password,
            UserRole role
    ) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // ======================================================
    // 6. GETTERS
    // ======================================================

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public UserRole getRole() {
        return role;
    }
}
