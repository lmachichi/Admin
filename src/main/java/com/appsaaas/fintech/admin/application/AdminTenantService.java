
package com.appsaaas.fintech.admin.application;

// ==========================================================
// 1. IMPORTATIONS
// ==========================================================

import com.appsaaas.fintech.admin.api.dto.AdminTenantResponse;

import com.appsaaas.fintech.tenants.domain.Tenant;
import com.appsaaas.fintech.tenants.infrastructure.TenantRepository;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;

import com.appsaaas.fintech.admin.api.dto.AdminUserResponse;
import com.appsaaas.fintech.users.domain.User;

import com.appsaaas.fintech.users.infrastructure.UserRepository;
import com.appsaaas.fintech.tenants.domain.TenantStatus;


// ==========================================================
// 2. SERVICE D'ADMINISTRATION GLOBALE
// ==========================================================

@Service
public class AdminTenantService {

    // ======================================================
    // 3. DÉPENDANCE
    // ======================================================

    private final TenantRepository tenantRepository;

    private final UserRepository userRepository;


    // ======================================================
    // 4. CONSTRUCTEUR
    // ======================================================

    public AdminTenantService(
            TenantRepository tenantRepository,
            UserRepository userRepository
    ) {
        this.tenantRepository = tenantRepository;
        this.userRepository = userRepository;
    }


    // ======================================================
    // 5. RÉCUPÉRER TOUS LES TENANTS
    // ======================================================

    public List<AdminTenantResponse> getAllTenants() {

        List<Tenant> tenants = tenantRepository.findAll();

        return tenants.stream()
                .map(this::toResponse)
                .toList();
    }


    // ======================================================
    // 6. RÉCUPÉRER UN TENANT PAR SON ID
    // ======================================================

    public AdminTenantResponse getTenantById(UUID tenantId) {

        // Étape 1 : rechercher le Tenant dans MySQL.
        Tenant tenant = tenantRepository.findById(tenantId)

                // Étape 2 : si le Tenant n'existe pas,
                // déclencher une exception correspondant au 404.
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tenant introuvable : " + tenantId
                ));

        // Étape 3 : transformer l'entité en DTO.
        return toResponse(tenant);
    }


    public AdminTenantResponse updateTenantStatus(UUID tenantId, TenantStatus status) {

        // 1. Rechercher l'entreprise dans la base de données.
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tenant introuvable : " + tenantId
                ));

        // 2. Modifier le statut de l'entreprise.
        tenant.changeStatus(status);

        // 3. Enregistrer la modification.
        Tenant updatedTenant = tenantRepository.save(tenant);

        // 4. Convertir l'entité en DTO et retourner le résultat.
        return toResponse(updatedTenant);
    }


    // ======================================================
    // 7. TRANSFORMATION TENANT VERS DTO
    // ======================================================

    private AdminTenantResponse toResponse(Tenant tenant) {

        return new AdminTenantResponse(
                tenant.getId(),
                tenant.getName(),
                tenant.getCreatedAt(),
                tenant.getStatus()
        );
    }


    // ======================================================
    // 3. RÉCUPÉRER LES UTILISATEURS D'UN TENANT
    // ======================================================

    public List<AdminUserResponse> getUsersByTenantId(UUID tenantId) {

        // 1. Récupérer les utilisateurs associés au Tenant.
        List<User> users =
                userRepository.findAllByTenant_Id(tenantId);

        // 2. Transformer chaque entité User en DTO.
        return users.stream()
                .map(user -> new AdminUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole(),
                        user.getStatus()
                ))
                .toList();
    }



    // ======================================================
    // 4. RÉCUPÉRER UN UTILISATEUR PAR SON IDENTIFIANT
    // ======================================================

    public AdminUserResponse getUserById(UUID userId) {

        // 1. Rechercher l'utilisateur dans la base de données.
        User user = userRepository.findById(userId)

                // 2. Si l'utilisateur n'existe pas,
                // déclencher une exception qui donnera HTTP 404.
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Utilisateur introuvable."
                        )
                );

        // 3. Transformer l'entité User en DTO.
        return new AdminUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getStatus()
        );
    }


}
