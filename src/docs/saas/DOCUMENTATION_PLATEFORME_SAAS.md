# DOCUMENTATION GÉNÉRALE — PLATEFORME SAAS CENTRALISÉE

**Nom du projet :** App SaaS Platform  
**Nom technique :** `app-saas-platform`  
**Package racine :** `com.appsaaas.platform`  
**Langage :** Java 25  
**Framework :** Spring Boot 3.5.7  
**Base de données :** MySQL 8  
**Build :** Maven  
**Architecture :** Monolithe modulaire évolutif

---

# 1. Vision générale du projet

L'objectif est de construire une plateforme SaaS centrale capable de supporter plusieurs produits SaaS indépendants, notamment :

- FINTECH
- ERP
- CRM
- D'autres applications SaaS à venir.

Nous avons choisi l'architecture A : une plateforme centrale partagée.

Cela signifie que les différents produits utiliseront les mêmes services fondamentaux :

- Gestion des utilisateurs.
- Authentification.
- Gestion des entreprises.
- Gestion des appartenances aux entreprises.
- Gestion des rôles et permissions.
- Catalogue des produits.
- Gestion des abonnements.
- Administration centrale.
- Audit et traçabilité.
- Facturation et paiements.

Chaque produit conservera ses propres fonctionnalités métier.

Exemple :

Une entreprise peut utiliser simultanément FINTECH, ERP et CRM avec un seul compte utilisateur.

Un utilisateur peut également appartenir à plusieurs entreprises avec des rôles différents.

# 2. Architecture technique

Nous commençons avec un monolithe modulaire.

Ce choix permet de :
- Développer plus rapidement.
- Conserver une architecture organisée.
- Éviter la complexité prématurée des microservices.
- Partager les fonctionnalités communes.
- Séparer progressivement les modules.
- Faire évoluer certains modules vers des microservices si nécessaire.

## Technologies

| Technologie | Utilisation |
|---|---|
| Java 25 | Langage |
| Spring Boot 3.5.7 | Framework backend |
| Spring Data JPA | Persistance |
| Spring Security | Sécurité |
| Spring Validation | Validation |
| MySQL 8 | Base de données |
| Maven | Gestion des dépendances |
| JWT | Authentification par token |
| BCrypt | Hachage des mots de passe |
| Postman | Vérification des API |

# 3. Architecture fonctionnelle

La plateforme est organisée autour de trois niveaux.

## Niveau 1 — Plateforme centrale

Elle gère les éléments partagés :

- Users
- Identity
- Tenants
- Memberships
- Authorization
- Products
- Subscriptions
- Audit
- Admin

## Niveau 2 — Produits SaaS

Les produits consomment les services de la plateforme centrale :

- FINTECH
- ERP
- CRM

## Niveau 3 — Fonctionnalités métier

Chaque produit possède ses propres domaines fonctionnels.

Exemples :

**FINTECH**
- Comptes financiers.
- Transactions.
- Transferts.
- Paiements.
- Réconciliation.

**ERP**
- Comptabilité.
- Stocks.
- Achats.
- Ventes.
- Ressources humaines.

**CRM**
- Clients.
- Prospects.
- Opportunités.
- Commercial.
- Suivi client.

# 4. État d'avancement global

À la date du 23 novembre 2026, neuf modules ont été commencés.

| Module | État actuel |
|---|---|
| Users | Fonctionnalités de base implémentées et API vérifiées |
| Identity / Auth | Authentification et JWT implémentés |
| Tenants | Gestion de base implémentée |
| Memberships | Modèle et services de base implémentés |
| Authorization | Permissions par entreprise implémentées |
| Products | Catalogue central implémenté |
| Subscriptions | Gestion de base implémentée |
| Audit | Structure et consultation implémentées |
| Admin | Gestion des administrateurs en cours |
| Billing | Non commencé |
| Payments | Non commencé |
| Notifications | Non commencé |
| Configuration / Supervision | Non commencé |

**Important :** les compilations réussies confirment que le code compile à chaque étape. Elles ne signifient pas que tous les scénarios fonctionnels, de sécurité ou de production ont été validés.

Les tests automatisés ont volontairement été reportés conformément à notre décision.

# 5. Description des modules

## 5.1 Users

Package :

`com.appsaaas.platform.users`

Responsabilité : gérer les identités utilisateur globales.

Fonctionnalités :
- Créer un utilisateur.
- Rechercher un utilisateur par identifiant.
- Lister les utilisateurs.
- Pagination.
- Vérifier l'unicité de l'email.
- Gérer le statut utilisateur.

Statuts :
- PENDING
- ACTIVE
- BLOCKED

API :
- POST `/api/v1/users`
- GET `/api/v1/users`
- GET `/api/v1/users/{id}`

Entités et composants principaux :
- User
- UserStatus
- UserRepository
- UserService
- UserController
- CreateUserRequest
- UserResponse

Les scénarios de création, consultation, doublon et validation ont été vérifiés avec Postman.

## 5.2 Identity / Auth

Package :

`com.appsaaas.platform.identity`

Responsabilité : gérer les identifiants et l'authentification.

Fonctionnalités :
- Création des identifiants.
- Hachage BCrypt.
- Vérification du mot de passe.
- Connexion par email et mot de passe.
- Génération de JWT.
- Validation des tokens.
- Filtre d'authentification JWT.

Composants :
- UserCredential
- UserCredentialRepository
- CredentialService
- AuthenticationService
- JwtService
- JwtAuthenticationFilter
- SecurityConfig
- LoginRequest
- LoginResponse

API :
- POST `/api/v1/credentials/{userId}`
- POST `/api/v1/auth/login`

Le JWT utilise une durée de validité de 15 minutes.

Le secret est fourni par la variable d'environnement `JWT_SECRET`.

Améliorations nécessaires :
- Vérifier le statut de l'utilisateur à chaque requête authentifiée.
- Ajouter les autorités et rôles dans le contexte de sécurité.
- Prévoir éventuellement des refresh tokens.
- Renforcer les règles de création des comptes.
- Vérifier la longueur réelle des mots de passe en octets pour BCrypt.

## 5.3 Tenants

Package :

`com.appsaaas.platform.tenants`

Responsabilité : gérer les entreprises clientes.

Une entreprise correspond à un tenant.

Fonctionnalités :
- Créer une entreprise.
- Consulter une entreprise.
- Gérer le statut.
- Identifier une entreprise par son code.

Statuts :
- PENDING
- ACTIVE
- SUSPENDED
- CLOSED

Composants :
- Tenant
- TenantStatus
- TenantRepository
- TenantService
- TenantController
- CreateTenantRequest
- TenantResponse

API :
- POST `/api/v1/tenants`
- GET `/api/v1/tenants/{id}`

## 5.4 Memberships

Package :

`com.appsaaas.platform.memberships`

Responsabilité : gérer les relations entre utilisateurs et entreprises.

Un utilisateur peut appartenir à plusieurs entreprises.

Une entreprise peut posséder plusieurs utilisateurs.

Rôles :
- OWNER
- ADMIN
- MANAGER
- MEMBER
- VIEWER

Statuts :
- PENDING
- ACTIVE
- SUSPENDED
- REVOKED

Composants :
- Membership
- MembershipRole
- MembershipStatus
- MembershipRepository
- MembershipService
- MembershipController
- CreateMembershipRequest
- MembershipResponse

La contrainte unique `(user_id, tenant_id)` empêche de créer plusieurs appartenances identiques.

Les routes restent bloquées en attendant la sécurisation complète des opérations.

## 5.5 Authorization

Package :

`com.appsaaas.platform.authorization`

Responsabilité : contrôler les permissions des utilisateurs au sein d'une entreprise.

Permissions principales :
- TENANT_READ
- TENANT_UPDATE
- TENANT_DELETE
- MEMBERSHIP_READ
- MEMBERSHIP_INVITE
- MEMBERSHIP_UPDATE_ROLE
- MEMBERSHIP_REMOVE
- USER_READ
- USER_UPDATE
- PRODUCT_READ
- PRODUCT_MANAGE
- SUBSCRIPTION_READ
- SUBSCRIPTION_MANAGE

Composants :
- Permission
- RolePermissions
- AuthorizationService
- AccessDeniedException

Le service vérifie que l'appartenance existe et qu'elle est ACTIVE avant d'accorder une permission.

Attention : les permissions d'entreprise sont différentes des rôles administratifs globaux de la plateforme.

## 5.6 Products

Package :

`com.appsaaas.platform.products`

Responsabilité : gérer le catalogue central des produits SaaS.

Exemples :
- FINTECH
- ERP
- CRM

Statuts :
- ACTIVE
- INACTIVE
- DEPRECATED

Composants :
- Product
- ProductStatus
- ProductRepository
- ProductService
- ProductController
- CreateProductRequest
- ProductResponse

API :
- POST `/api/v1/products`
- GET `/api/v1/products`
- GET `/api/v1/products/{id}`

Le catalogue est central et ne doit pas être administrable par un simple administrateur d'entreprise.

## 5.7 Subscriptions

Package :

`com.appsaaas.platform.subscriptions`

Responsabilité : gérer les abonnements des entreprises aux produits SaaS.

Une entreprise peut souscrire à FINTECH, ERP ou CRM.

Statuts :
- PENDING
- ACTIVE
- SUSPENDED
- CANCELLED
- EXPIRED

Composants :
- Subscription
- SubscriptionStatus
- SubscriptionRepository
- SubscriptionService
- SubscriptionController
- CreateSubscriptionRequest
- SubscriptionResponse

API :
- POST `/api/v1/subscriptions`
- GET `/api/v1/subscriptions/{id}`
- GET `/api/v1/subscriptions/tenant/{tenantId}`

La combinaison `(tenant_id, product_id)` est unique.

Amélioration nécessaire : vérifier le statut ACTIVE du tenant et du produit avant de créer un abonnement.

## 5.8 Audit

Package :

`com.appsaaas.platform.audit`

Responsabilité : assurer la traçabilité des événements importants.

Informations conservées :
- Utilisateur concerné.
- Entreprise concernée.
- Action.
- Type d'entité.
- Identifiant de l'entité.
- Détails.
- Adresse IP.
- Date de création.

Composants :
- AuditAction
- AuditLog
- AuditLogRepository
- AuditLogService
- AuditLogController
- AuditLogResponse

Des index sont prévus pour accélérer les recherches.

API :
- GET `/api/v1/audit-logs/user/{userId}`
- GET `/api/v1/audit-logs/tenant/{tenantId}`
- GET `/api/v1/audit-logs/action/{action}`
- GET `/api/v1/audit-logs/tenant/{tenantId}/period`

Améliorations :
- Corriger l'affectation de `ipAddress` dans le constructeur de `AuditLog`.
- Enregistrer automatiquement les événements métier.
- Renforcer l'immutabilité des journaux.
- Sécuriser leur consultation.
- Éviter toute suppression non autorisée.

## 5.9 Admin

Package :

`com.appsaaas.platform.admin`

Responsabilité : gérer les administrateurs globaux de la plateforme.

Rôles :
- SUPER_ADMIN
- PLATFORM_ADMIN
- SUPPORT_ADMIN
- SECURITY_ADMIN
- BILLING_ADMIN

Statuts :
- PENDING
- ACTIVE
- SUSPENDED
- REVOKED

Composants :
- PlatformAdmin
- AdminRole
- AdminStatus
- PlatformAdminRepository
- PlatformAdminService
- PlatformAdminController
- PlatformAdminNotFoundException
- PlatformAdminAlreadyExistsException
- CreatePlatformAdminRequest
- PlatformAdminResponse

Fonctionnalités implémentées :
- Créer un administrateur.
- Consulter les administrateurs.
- Rechercher par identifiant.
- Rechercher par utilisateur.
- Rechercher par email.
- Rechercher par rôle.
- Rechercher par statut.
- Pagination.
- Activer.
- Suspendre.
- Révoquer.
- Modifier le rôle.
- Vérifier que l'utilisateur associé est actif.
- Empêcher la révocation du dernier SUPER_ADMIN actif.
- Empêcher la suspension du dernier SUPER_ADMIN actif.
- Empêcher la rétrogradation du dernier SUPER_ADMIN actif.

Les routes `/api/v1/admin/**` restent volontairement bloquées.

**Point essentiel à terminer :** intégrer l'autorisation des administrateurs dans Spring Security et JWT, afin que seul un SUPER_ADMIN actif puisse gérer les autres administrateurs.

Il faut aussi protéger le bootstrap du premier SUPER_ADMIN.

# 6. Arborescence du projet

L'arborescence ci-dessous représente l'organisation logique connue à partir du développement réalisé. Elle est indicative : les fichiers réels du dépôt n'ont pas été inspectés directement.

```text
app-saas-platform/
│
├── pom.xml
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── appsaaas/
        │           └── platform/
        │               │
        │               ├── PlatformApplication.java
        │               │
        │               ├── users/
        │               │   ├── api/
        │               │   │   └── UserController.java
        │               │   ├── application/
        │               │   │   └── UserService.java
        │               │   ├── domain/
        │               │   │   ├── User.java
        │               │   │   └── UserStatus.java
        │               │   ├── infrastructure/
        │               │   │   └── UserRepository.java
        │               │   └── dto/
        │               │       ├── CreateUserRequest.java
        │               │       └── UserResponse.java
        │               │
        │               ├── identity/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── tenants/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── memberships/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── authorization/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   └── exception/
        │               │
        │               ├── products/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── subscriptions/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── audit/
        │               │   ├── api/
        │               │   ├── application/
        │               │   ├── domain/
        │               │   ├── infrastructure/
        │               │   └── dto/
        │               │
        │               ├── admin/
        │               │   ├── api/
        │               │   │   └── PlatformAdminController.java
        │               │   ├── application/
        │               │   │   ├── PlatformAdminService.java
        │               │   │   ├── PlatformAdminNotFoundException.java
        │               │   │   └── PlatformAdminAlreadyExistsException.java
        │               │   ├── domain/
        │               │   │   ├── PlatformAdmin.java
        │               │   │   ├── AdminRole.java
        │               │   │   └── AdminStatus.java
        │               │   ├── infrastructure/
        │               │   │   └── PlatformAdminRepository.java
        │               │   └── dto/
        │               │       ├── CreatePlatformAdminRequest.java
        │               │       └── PlatformAdminResponse.java
        │               │
        │               ├── billing/          [À DÉVELOPPER]
        │               ├── payments/         [À DÉVELOPPER]
        │               ├── notifications/    [À DÉVELOPPER]
        │               └── configuration/   [À DÉVELOPPER]
        │
        └── resources/
            └── application.properties
```

# 7. Points de sécurité et améliorations prioritaires

Les points suivants doivent être traités avant toute mise en production.

## Priorité critique

1. Intégrer les rôles administratifs dans l'authentification et l'autorisation.
2. Protéger toutes les opérations administratives par rôle.
3. Créer une procédure contrôlée pour initialiser le premier SUPER_ADMIN.
4. Sécuriser les memberships contre l'élévation de privilèges.
5. Vérifier systématiquement le tenant et les permissions sur chaque opération métier.
6. Empêcher l'accès aux données d'une autre entreprise.
7. Protéger les données sensibles des utilisateurs.

## Priorité élevée

1. Vérifier le statut du compte à chaque authentification JWT.
2. Restreindre la lecture globale des utilisateurs.
3. Sécuriser la création publique des utilisateurs.
4. Valider les statuts des tenants et produits lors de la souscription.
5. Corriger le constructeur de AuditLog concernant ipAddress.
6. Connecter les événements métier au système d'audit.
7. Renforcer l'immutabilité des journaux.
8. Ajouter une gestion cohérente des erreurs HTTP.

## Priorité technique

- Vérifier la compatibilité Java 25 et la configuration Maven : le projet utilise actuellement une propriété `java.version` à 21.
- Prévoir des migrations de base de données avec Flyway ou Liquibase.
- Vérifier les contraintes SQL et les index.
- Prévoir la journalisation structurée.
- Prévoir la configuration des environnements DEV, TEST et PROD.
- Préparer les sauvegardes et la restauration MySQL.

# 8. Feuille de route globale

## Phase 1 — Socle de la plateforme

- Users
- Identity
- Tenants
- Memberships
- Authorization

État : base développée, sécurisation à approfondir.

## Phase 2 — Catalogue et administration

- Products
- Subscriptions
- Audit
- Admin

État : modules de base développés, Admin en cours.

## Phase 3 — Sécurité centrale

- JWT et autorités.
- Rôles administratifs.
- Autorisation par tenant.
- Bootstrap SUPER_ADMIN.
- Isolation multi-tenant.
- Sécurisation des endpoints.
- Gestion des accès.

État : à finaliser.

## Phase 4 — Facturation

- Plans tarifaires.
- Factures.
- Paiements.
- Historique de facturation.
- Renouvellement.
- Suspension pour impayés.

État : non commencé.

## Phase 5 — Notifications

- Email.
- Notifications internes.
- Notifications de sécurité.
- Alertes d'abonnement.

État : non commencé.

## Phase 6 — Supervision et configuration

- Paramètres globaux.
- Configuration par tenant.
- Journalisation.
- Monitoring.
- Gestion des erreurs.
- Indicateurs de santé.

État : non commencé.

## Phase 7 — Intégration des produits

- FINTECH.
- ERP.
- CRM.

Chaque produit utilisera le socle commun, avec ses propres entités, services et règles métier.

## Phase 8 — Validation avant production

Même si les tests automatisés sont reportés pendant le développement actuel, il faudra les introduire avant la mise en production.

Ils devront couvrir :
- Les règles métier.
- Les permissions.
- L'isolation multi-tenant.
- L'authentification.
- Les opérations sensibles.
- Les paiements et abonnements.

Il faudra également réaliser des tests de sécurité, de charge, de sauvegarde et de restauration.

# 9. PROMPT COMPLET POUR CONTINUER LE PROJET

Copier le texte ci-dessous dans un nouveau projet ChatGPT pour poursuivre le développement.

---

Tu es mon architecte logiciel senior et mon formateur technique.

Nous construisons ensemble une plateforme SaaS centralisée appelée `app-saas-platform`.

## Vision

Cette plateforme doit permettre de construire plusieurs produits SaaS indépendants :

- FINTECH
- ERP
- CRM
- D'autres produits futurs.

Nous avons choisi une plateforme centrale partagée, et non plusieurs plateformes indépendantes.

Un utilisateur possède une identité globale et peut appartenir à plusieurs entreprises (tenants).

Chaque entreprise peut souscrire à plusieurs produits SaaS.

Chaque produit conserve ses fonctionnalités métier, mais utilise les services communs de la plateforme.

## Environnement technique

- Java 25
- Spring Boot 3.5.7
- MySQL 8
- Spring Security
- Spring Data JPA
- Maven
- JWT
- BCrypt
- Postman
- IntelliJ IDEA

Package racine :

`com.appsaaas.platform`

Nom du projet :

`app-saas-platform`

Architecture :

Monolithe modulaire évolutif.

## Modules déjà commencés

1. Users
2. Identity / Auth
3. Tenants
4. Memberships
5. Authorization
6. Products
7. Subscriptions
8. Audit
9. Admin

Les modules Billing, Payments, Notifications et Configuration/Supervision restent à développer.

## Règles architecturales obligatoires

1. Conserver une plateforme centrale partagée.
2. Respecter la séparation des modules.
3. Utiliser les packages api, application, domain, infrastructure et dto lorsque cela est pertinent.
4. Utiliser des UUID pour les identifiants.
5. Utiliser des DTO pour les requêtes et réponses API.
6. Ne jamais exposer les entités JPA directement dans les contrôleurs.
7. Ne jamais exposer les mots de passe ou leurs hashes.
8. Appliquer l'isolation multi-tenant.
9. Distinguer les rôles d'entreprise des rôles administratifs globaux.
10. Sécuriser chaque endpoint.
11. Ne jamais permettre une élévation de privilèges.
12. Ne jamais considérer une compilation réussie comme une validation complète de sécurité.

## Règles de travail

Je suis étudiant et je veux apprendre progressivement.

Tu dois :

- Me guider étape par étape.
- Donner une seule tâche à la fois.
- Expliquer brièvement l'objectif de chaque étape.
- Donner le nom exact du fichier à ouvrir.
- Fournir le code complet lorsque nécessaire.
- Indiquer les imports.
- Éviter de modifier plusieurs modules simultanément sans nécessité.
- Attendre ma confirmation avant de passer à l'étape suivante.

Après chaque changement significatif, utiliser :

`mvn clean compile`

Je répondrai généralement :

- Ok
- Build success

Ne développe pas de tests unitaires ou d'intégration pour le moment. Je souhaite les reporter à une phase ultérieure, avant la mise en production.

Tu dois néanmoins concevoir un code propre, testable et sécurisé.

## Priorités actuelles

Nous sommes dans le module Admin.

Les fonctionnalités déjà développées comprennent :

- PlatformAdmin.
- AdminRole.
- AdminStatus.
- PlatformAdminRepository.
- PlatformAdminService.
- PlatformAdminController.
- Création d'administrateurs.
- Activation.
- Suspension.
- Révocation.
- Modification des rôles.
- Recherche par identifiant.
- Recherche par utilisateur.
- Recherche par email.
- Pagination.
- Protection contre la révocation du dernier SUPER_ADMIN actif.
- Protection contre sa suspension.
- Protection contre sa rétrogradation.

Les routes `/api/v1/admin/**` restent volontairement bloquées dans SecurityConfig.

La prochaine priorité est de finaliser la sécurité du module Admin :

1. Identifier l'utilisateur qui effectue chaque opération administrative.
2. Vérifier qu'il possède un rôle SUPER_ADMIN actif.
3. Protéger la création et la modification des administrateurs.
4. Mettre en place le bootstrap contrôlé du premier SUPER_ADMIN.
5. Éviter de perdre le dernier SUPER_ADMIN actif.
6. Intégrer correctement les rôles administratifs dans Spring Security et JWT.
7. Garder les routes bloquées tant que cette sécurité n'est pas terminée.

## Objectif final

Construire une plateforme SaaS solide, modulaire, sécurisée et évolutive qui pourra supporter plusieurs produits commerciaux : FINTECH, ERP et CRM.

Ne recommence pas le projet depuis zéro.

Commence par établir un bilan de l'état actuel, puis reprends exactement à la prochaine étape du module Admin.

---

# 10. Conclusion générale

Notre projet a dépassé le stade d'une simple API CRUD.

Nous avons commencé à construire un véritable socle de plateforme SaaS multi-tenant avec :

- Une identité utilisateur globale.
- Une gestion des entreprises.
- Des appartenances et des rôles.
- Un système de permissions.
- Un catalogue de produits.
- Des abonnements.
- Une traçabilité.
- Une administration centrale.

La prochaine grande étape n'est pas de multiplier les fonctionnalités : c'est de consolider la sécurité et les règles métier du socle central.

Une fois cette fondation suffisamment sécurisée, nous pourrons développer FINTECH, ERP et CRM sans reconstruire à chaque fois l'authentification, les entreprises, les utilisateurs et les abonnements.

**Notre objectif reste une seule plateforme centrale capable de faire fonctionner plusieurs SaaS.**