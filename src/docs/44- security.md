
# Finetech — Sécurité

## 1. Présentation

La sécurité de Finetech repose sur plusieurs mécanismes complémentaires :

- Spring Security.
- Authentification JWT.
- BCrypt.
- Autorisation des requêtes.
- Isolation multi-tenant.
- Validation des données.
- Protection des informations sensibles.

L'objectif est de protéger les comptes utilisateurs et les données de chaque entreprise cliente.

## 2. Spring Security

Spring Security est utilisé pour protéger les endpoints de l'API.

La configuration actuelle prévoit :

- Authentification obligatoire pour les endpoints protégés.
- Autorisation publique de l'inscription d'un Tenant.
- Autorisation publique du Login.
- Validation des JWT.
- Gestion des requêtes sans authentification.
- Désactivation de CSRF pour l'API stateless utilisant le Bearer Token.

Les endpoints publics sont :

```text
POST /api/tenants
POST /api/auth/login
```

Les autres endpoints nécessitent une authentification, sauf exception explicitement configurée.

## 3. Authentification JWT

Après une connexion réussie, le serveur génère un JWT signé avec HS256.

Le JWT contient notamment :

```text
sub       : identifiant utilisateur
tenantId  : identifiant Tenant
email     : adresse email
exp       : expiration
```

Le token est envoyé par le client dans l'en-tête :

```http
Authorization: Bearer JWT_TOKEN
```

Spring Security valide le token avant l'accès au Controller.

La durée de validité actuelle est de 15 minutes.

## 4. Gestion des mots de passe

Les mots de passe sont hachés avec BCrypt.

Règles :

- Ne jamais enregistrer un mot de passe en clair.
- Ne jamais retourner un hash BCrypt dans une réponse API.
- Ne jamais écrire un mot de passe dans les logs.
- Utiliser BCrypt pour vérifier un mot de passe lors du Login.
- Ne jamais utiliser le mot de passe comme identifiant de session.

## 5. Isolation multi-tenant

L'isolation des données est une règle fondamentale de Finetech.

Chaque utilisateur appartient à un Tenant.

Le JWT contient le `tenantId` de l'utilisateur authentifié.

Lorsqu'une requête contient un `tenantId` dans l'URL, le Controller doit vérifier que cet identifiant correspond au Tenant du JWT.

Exemple :

```text
JWT :
tenantId = A

Requête :
/api/tenants/A/users

Résultat :
Accès autorisé
```

Autre exemple :

```text
JWT :
tenantId = A

Requête :
/api/tenants/B/users

Résultat :
403 Forbidden
```

Cette vérification est actuellement implémentée dans les opérations de création et de récupération des utilisateurs.

Elle devra également être appliquée à toutes les futures fonctionnalités contenant des données propres à un Tenant.

Une vérification au niveau du Controller ne remplace pas les contrôles nécessaires dans les services et les requêtes de persistance.

## 6. Authentification et autorisation

Ces deux notions sont différentes.

### Authentification

Répond à la question :

Qui est l'utilisateur ?

Exemple :

Un utilisateur se connecte avec son email et son mot de passe.

Le serveur vérifie ses informations et génère un JWT.

### Autorisation

Répond à la question :

Que peut faire cet utilisateur ?

Exemple :

Un utilisateur peut consulter ses données, mais ne doit pas nécessairement pouvoir administrer les comptes de son entreprise.

L'autorisation dépendra notamment du rôle et des permissions.

## 7. Rôles

Les rôles disponibles sont :

- OWNER
- ADMIN
- USER

Ils permettent de distinguer les types d'utilisateurs.

Cependant, la gestion complète des permissions RBAC n'est pas encore terminée.

La présence d'un rôle dans le modèle ne suffit pas à garantir qu'un endpoint est correctement protégé selon ce rôle.

## 8. Gestion des erreurs de sécurité

Les principaux codes HTTP utilisés sont :

| Code | Signification |
|---|---|
| 401 | Unauthorized : authentification absente ou invalide |
| 403 | Forbidden : accès refusé |
| 400 | Bad Request : données invalides |

Les messages d'erreur ne doivent pas révéler d'informations internes sensibles.

## 9. Secrets et configuration

Les secrets ne doivent pas être enregistrés directement dans le code source.

Les éléments sensibles comprennent notamment :

- Le secret JWT.
- Les mots de passe de la base de données.
- Les clés d'intégrations externes.

Ils doivent être fournis à l'application par des variables d'environnement ou un gestionnaire de secrets.

Les fichiers de configuration ne doivent pas contenir de vrais secrets publiés dans Git.

## 10. Protection des données

Les principes suivants doivent être respectés :

- Ne pas exposer les mots de passe.
- Ne pas exposer les hashes BCrypt.
- Ne pas enregistrer les JWT dans les logs.
- Vérifier l'appartenance au Tenant.
- Valider les entrées utilisateur.
- Limiter les données retournées par les DTO.
- Ne pas faire confiance au Tenant transmis uniquement par le client.

## 11. Évolutions de sécurité

Les éléments suivants restent à concevoir ou à implémenter :

- RBAC complet.
- Permissions granulaires.
- Refresh Token sécurisé.
- Révocation des sessions ou tokens.
- Limitation des tentatives de connexion.
- Vérification des emails.
- Réinitialisation sécurisée des mots de passe.
- Authentification à deux facteurs.
- Journal d'audit.
- Politique de conservation des données.
- Protection contre les attaques automatisées.

## 12. Tests de sécurité réalisés

Les scénarios suivants ont été testés :

| Scénario | Résultat |
|---|---|
| Accès à un endpoint sans authentification | 401 |
| Création dans son propre Tenant | 201 |
| Création dans un autre Tenant | 403 |
| Consultation de son propre Tenant | 200 |
| Consultation d'un autre Tenant | 403 |

Les tests automatisés et les tests Postman doivent continuer à couvrir les règles de sécurité lors de chaque évolution.
