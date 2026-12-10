
package com.appsaaas.fintech.users.api;

// DTO et entités
import com.appsaaas.fintech.users.domain.User;
import com.appsaaas.fintech.users.domain.UserRole;

// Service
import com.appsaaas.fintech.users.application.UserService;

// Validation et HTTP
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// Sécurité
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;

// Java
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tenants/{tenantId}/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Créer un utilisateur dans le Tenant.
     *
     * OWNER : peut créer USER et ADMIN.
     * ADMIN : peut créer uniquement USER.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public UserResponse createUser(
            @PathVariable UUID tenantId,
            @Valid @RequestBody CreateUserRequest request,
            Authentication authentication
    ) {

        // Récupérer le JWT authentifié.
        Jwt jwt = (Jwt) authentication.getPrincipal();

        // Vérifier que le Tenant demandé correspond au JWT.
        verifyTenantAccess(tenantId, jwt);

        // Extraire le rôle du créateur depuis le JWT.
        UserRole creatorRole = extractUserRole(jwt);

        // Créer l'utilisateur en appliquant les règles RBAC.
        User user = userService.createUser(
                tenantId,
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getRole(),
                creatorRole
        );

        // Construire la réponse publique.
        return toUserResponse(user);
    }

    /**
     * Consulter les utilisateurs du Tenant.
     *
     * OWNER et ADMIN uniquement.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public List<UserResponse> getUsers(
            @PathVariable UUID tenantId,
            Authentication authentication
    ) {

        // Récupérer le JWT authentifié.
        Jwt jwt = (Jwt) authentication.getPrincipal();

        // Vérifier l'isolation entre les Tenants.
        verifyTenantAccess(tenantId, jwt);

        // Récupérer et transformer les utilisateurs.
        return userService.getUsersByTenant(tenantId)
                .stream()
                .map(this::toUserResponse)
                .toList();
    }

    /**
     * Vérifie que l'utilisateur appartient au Tenant demandé.
     */
    private void verifyTenantAccess(UUID tenantId, Jwt jwt) {

        String tenantIdClaim = jwt.getClaimAsString("tenantId");

        if (tenantIdClaim == null
                || !tenantId.toString().equals(tenantIdClaim)) {

            throw new AccessDeniedException(
                    "Accès interdit à ce Tenant"
            );
        }
    }

    /**
     * Récupère le rôle du créateur depuis le JWT.
     */
    private UserRole extractUserRole(Jwt jwt) {

        String roleClaim = jwt.getClaimAsString("role");

        try {
            if (roleClaim == null || roleClaim.isBlank()) {
                throw new IllegalArgumentException("Rôle absent");
            }

            return UserRole.valueOf(roleClaim);

        } catch (IllegalArgumentException exception) {

            throw new AccessDeniedException(
                    "Rôle utilisateur invalide ou absent"
            );
        }
    }

    /**
     * Transforme une entité User en UserResponse.
     *
     * Le mot de passe et son hash ne sont jamais exposés.
     */
    private UserResponse toUserResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getTenant().getId(),
                user.getTenant().getName(),
                user.getName(),
                user.getEmail(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}
