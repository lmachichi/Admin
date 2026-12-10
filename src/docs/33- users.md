
# Finetech — Gestion des utilisateurs

## 1. Présentation

Le module Users est responsable de la gestion des utilisateurs appartenant aux entreprises enregistrées dans Finetech.

Chaque utilisateur est associé à un Tenant.

Le module permet actuellement :

- De créer un utilisateur.
- De récupérer la liste des utilisateurs d'un Tenant.
- De vérifier l'isolation entre les Tenants.
- De protéger les opérations avec Spring Security et JWT.

## 2. Structure du module

Package principal :

```text
com.appsaaas.fintech.users
│
├── api
│   ├── UserController
│   ├── CreateUserRequest
│   └── UserResponse
│
├── application
│   └── UserService
│
├── domain
│   ├── User
│   ├── UserRole
│   └── UserStatus
│
└── infrastructure
    └── UserRepository
```

Les fichiers exacts peuvent évoluer selon l'organisation du projet.

## 3. Modèle User

Un utilisateur possède les informations métier suivantes :

- Identifiant UUID.
- Tenant associé.
- Nom.
- Adresse email.
- Mot de passe haché.
- Rôle.
- Statut.
- Date de création.

Le mot de passe n'est jamais exposé dans `UserResponse`.

## 4. Rôles disponibles

L'application possède actuellement les rôles suivants :

| Rôle | Description |
|---|---|
| OWNER | Propriétaire du Tenant |
| ADMIN | Administrateur du Tenant |
| USER | Utilisateur standard |

Le premier utilisateur créé lors de l'inscription d'un Tenant reçoit automatiquement le rôle OWNER.

La présence de ces rôles dans le modèle ne signifie pas que toutes les permissions RBAC sont déjà implémentées.

## 5. Statuts disponibles

L'énumération `UserStatus` représente l'état du compte.

| Statut | Description |
|---|---|
| ACTIVE | Compte actif |
| INACTIVE | Compte désactivé |
| BLOCKED | Compte bloqué |

Un utilisateur doit être ACTIVE pour réussir son authentification.

## 6. Création d'un utilisateur

Endpoint :

```http
POST /api/tenants/{tenantId}/users
```

Cet endpoint permet de créer un nouvel utilisateur dans le Tenant correspondant.

Exemple :

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "Password123!"
}
```

L'endpoint nécessite une authentification JWT.

Le Controller :

1. Récupère le JWT de l'utilisateur authentifié.
2. Récupère le `tenantId` contenu dans le JWT.
3. Compare ce Tenant avec celui de l'URL.
4. Refuse l'accès si les identifiants ne correspondent pas.
5. Délègue la création au UserService.
6. Retourne un `UserResponse`.

Réponses attendues :

| Situation | HTTP |
|---|---|
| Utilisateur créé | 201 Created |
| Données invalides | 400 Bad Request |
| Sans authentification | 401 Unauthorized |
| Tenant différent | 403 Forbidden |

## 7. Récupération des utilisateurs

Endpoint :

```http
GET /api/tenants/{tenantId}/users
```

Cet endpoint retourne la liste des utilisateurs du Tenant demandé.

Le Controller vérifie que le Tenant de l'URL correspond au `tenantId` contenu dans le JWT.

Si les deux identifiants correspondent :

1. Le UserService récupère les utilisateurs.
2. Les entités User sont transformées en UserResponse.
3. L'API retourne une liste JSON.

Réponses attendues :

| Situation | HTTP |
|---|---|
| Liste récupérée | 200 OK |
| Sans authentification | 401 Unauthorized |
| Tenant différent | 403 Forbidden |

## 8. UserResponse

`UserResponse` est un DTO utilisé pour retourner les informations publiques d'un utilisateur.

Il contient actuellement :

| Champ | Type |
|---|---|
| id | UUID |
| tenantId | UUID |
| tenantName | String |
| name | String |
| email | String |
| status | UserStatus |
| createdAt | LocalDateTime |

Le rôle n'est pas actuellement inclus dans ce DTO.

Le mot de passe et son hash BCrypt ne doivent jamais être retournés.

## 9. Validation

`CreateUserRequest` utilise Jakarta Validation pour contrôler les données reçues.

Les validations doivent notamment empêcher :

- Un nom vide.
- Une adresse email invalide.
- Un mot de passe vide.

Les règles exactes de longueur et de complexité doivent être documentées à partir des annotations réellement présentes dans le fichier.

## 10. Isolation multi-tenant

Chaque utilisateur appartient à un Tenant.

Un utilisateur du Tenant A ne doit pas pouvoir consulter ou créer des utilisateurs dans le Tenant B.

Le JWT contient le Tenant de l'utilisateur authentifié.

Le Controller compare ce Tenant avec le Tenant demandé dans l'URL.

Cette vérification est actuellement implémentée dans les endpoints POST et GET de UserController.

Les futurs endpoints du module Users devront respecter le même principe.

## 11. Tests automatisés

`UserControllerTest` vérifie notamment :

1. La création réussie d'un utilisateur.
2. Le rejet d'une adresse email invalide.
3. Le rejet d'un nom vide.
4. L'accès aux utilisateurs du même Tenant.
5. Le refus d'accès à un autre Tenant.
6. Le rejet d'une requête sans authentification.

`UserServiceTest` vérifie la logique applicative du service.

Les tests utilisent JUnit, Mockito et MockMvc.

## 12. Tests Postman réalisés

Les scénarios suivants ont été validés :

| Scénario | Résultat |
|---|---|
| Création dans son propre Tenant | 201 Created |
| Création dans un autre Tenant | 403 Forbidden |
| GET de son propre Tenant | 200 OK |
| GET d'un autre Tenant | 403 Forbidden |

Les tests Maven ont également été exécutés avec succès :

```text
Tests run: 25
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

## 13. Fonctionnalités futures

Les fonctionnalités suivantes restent à développer :

- Modification d'un utilisateur.
- Suppression ou désactivation d'un utilisateur.
- Modification du statut.
- Modification du rôle.
- Consultation d'un utilisateur par ID.
- Gestion complète des permissions RBAC.
- Pagination.
- Recherche et filtres.
- Réinitialisation du mot de passe.
- Historique des actions administratives.
