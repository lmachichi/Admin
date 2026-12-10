
package com.appsaaas.fintech.admin.api;

// ==========================================================
// 1. IMPORTATIONS
// ==========================================================

import com.appsaaas.fintech.admin.application.AdminTenantService;

import com.appsaaas.fintech.admin.api.dto.AdminTenantResponse;
import com.appsaaas.fintech.admin.api.dto.AdminUserResponse;
import com.appsaaas.fintech.admin.api.dto.UpdateTenantStatusRequest;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


// ==========================================================
// 2. CONTRÔLEUR D'ADMINISTRATION
// ==========================================================

@RestController
@RequestMapping("/api/admin")
public class AdminTenantController {

    // ======================================================
    // 3. DÉPENDANCE SERVICE
    // ======================================================

    private final AdminTenantService adminTenantService;


    // ======================================================
    // 4. CONSTRUCTEUR
    // ======================================================

    public AdminTenantController(AdminTenantService adminTenantService) {
        this.adminTenantService = adminTenantService;
    }


    // ======================================================
    // 5. RÉCUPÉRER TOUS LES TENANTS
    // ======================================================

    /**
     * GET /api/admin/tenants
     * Récupère toutes les entreprises de la plateforme.
     */
    @GetMapping("/tenants")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<AdminTenantResponse> getAllTenants() {

        return adminTenantService.getAllTenants();
    }


    // ======================================================
    // 6. RÉCUPÉRER UN TENANT PAR SON ID
    // ======================================================

    /**
     * GET /api/admin/tenants/{tenantId}
     * Récupère les informations d'une entreprise précise.
     */
    @GetMapping("/tenants/{tenantId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public AdminTenantResponse getTenantById(
            @PathVariable UUID tenantId
    ) {

        return adminTenantService.getTenantById(tenantId);
    }


    // ======================================================
    // 7. MODIFIER LE STATUT D'UN TENANT
    // ======================================================

    /**
     * PATCH /api/admin/tenants/{tenantId}/status
     * Modifie le statut d'une entreprise.
     */
    @PatchMapping("/tenants/{tenantId}/status")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public AdminTenantResponse updateTenantStatus(
            @PathVariable UUID tenantId,
            @Valid @RequestBody UpdateTenantStatusRequest request
    ) {

        return adminTenantService.updateTenantStatus(
                tenantId,
                request.getStatus()
        );
    }


    // ======================================================
    // 8. RÉCUPÉRER LES UTILISATEURS D'UN TENANT
    // ======================================================

    @GetMapping("/tenants/{tenantId}/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<AdminUserResponse> getUsersByTenantId(
            @PathVariable UUID tenantId
    ) {

        return adminTenantService.getUsersByTenantId(tenantId);
    }


    // ======================================================
    // 9. RÉCUPÉRER UN UTILISATEUR PAR SON IDENTIFIANT
    // ======================================================

    @GetMapping("/users/{userId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public AdminUserResponse getUserById(
            @PathVariable UUID userId
    ) {

        return adminTenantService.getUserById(userId);
    }
}
