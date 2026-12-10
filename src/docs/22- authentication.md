
# Finetech — Authentification

## 1. Présentation

Le module Authentication est responsable de l'identification des utilisateurs dans Finetech.

L'authentification repose sur :

- Spring Security.
- JWT (JSON Web Token).
- BCrypt pour le hachage des mots de passe.

Chaque utilisateur appartient à un Tenant.

L'authentification permet de vérifier l'identité de l'utilisateur et de générer un token qui sera utilisé pour accéder aux endpoints protégés.

## 2. Inscription d'un Tenant

L'inscription d'une entreprise crée :

1. Un Tenant.
2. Un premier utilisateur associé au Tenant.
3. Le rôle initial OWNER.

Endpoint :

```http
POST /api/tenants
```

Cet endpoint est public afin de permettre l'inscription initiale.

Le premier utilisateur devient propriétaire du Tenant.

Son mot de passe est haché avec BCrypt avant d'être enregistré.

Le mot de passe original ne doit jamais être stocké en base de données.

## 3. Connexion (Login)

Endpoint :

```http
POST /api/auth/login
```

La connexion utilise les informations suivantes :

- tenantId
- email
- password

Exemple de requête :

```json
{
  "tenantId": "UUID_DU_TENANT",
  "email": "owner@example.com",
  "password": "Password123!"
}
```

Le service d'authentification effectue les vérifications suivantes :

1. Normalisation de l'adresse email.
2. Recherche de l'utilisateur dans le Tenant demandé.
3. Vérification que l'utilisateur existe.
4. Vérification que son statut est ACTIVE.
5. Vérification du mot de passe avec BCrypt.
6. Génération d'un JWT si toutes les vérifications réussissent.

Les erreurs de connexion utilisent un message générique afin de ne pas révéler inutilement si un compte existe ou non.

## 4. JWT

Après une connexion réussie, l'API génère un JWT.

Le token est signé avec l'algorithme HS256.

Sa durée de validité actuelle est de 15 minutes.

Le token contient notamment :

| Claim | Description |
|---|---|
| sub | Identifiant UUID de l'utilisateur |
| tenantId | Identifiant UUID du Tenant |
| email | Adresse email |
| exp | Date d'expiration |

Le JWT est signé à l'aide d'un secret configuré côté serveur.

Ce secret doit être conservé dans une variable d'environnement ou un mécanisme sécurisé de gestion des secrets.

Il ne doit jamais être publié dans GitHub ou dans le code source.

## 5. Réponse du Login

Exemple de réponse :

```json
{
  "accessToken": "JWT_TOKEN",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

`expiresIn` représente la durée de validité du token en secondes.

900 secondes correspondent à 15 minutes.

## 6. Utilisation du JWT

Pour accéder à un endpoint protégé, le client doit envoyer :

```http
Authorization: Bearer JWT_TOKEN
```

Spring Security valide le token avant de laisser la requête atteindre le Controller.

Le token permet à l'application de récupérer l'identité et le Tenant de l'utilisateur authentifié.

## 7. Endpoints d'authentification

| Méthode | Endpoint | Accès |
|---|---|---|
| POST | `/api/tenants` | Public |
| POST | `/api/auth/login` | Public |

Les autres endpoints sont protégés par authentification, sauf configuration spécifique.

## 8. Gestion des erreurs

Les situations suivantes doivent être traitées :

- Identifiants incorrects.
- Utilisateur inexistant.
- Utilisateur inactif.
- Token invalide.
- Token expiré.
- Requête sans authentification.

Les erreurs d'authentification ne doivent pas exposer d'informations sensibles.

## 9. Sécurité des mots de passe

Les mots de passe sont traités avec BCrypt.

Principes :

- Ne jamais stocker un mot de passe en clair.
- Ne jamais retourner le hash BCrypt dans une réponse API.
- Ne jamais enregistrer les mots de passe dans les logs.
- Vérifier les mots de passe avec le mécanisme BCrypt.
- Ne pas utiliser le hash comme token d'authentification.

## 10. État actuel

Fonctionnalités implémentées :

- Inscription d'un Tenant.
- Création du premier utilisateur OWNER.
- Hachage BCrypt.
- Connexion par Tenant, email et mot de passe.
- Génération de JWT.
- Validation du JWT par Spring Security.
- Protection des endpoints.
- Vérification du statut ACTIVE.
- Tests du service et du Controller.

Tests manuels :

- Login réussi : HTTP 200.
- Accès sans authentification : HTTP 401 sur un endpoint protégé.

## 11. Évolutions futures

Les éléments suivants restent à concevoir ou à implémenter :

- Refresh Token.
- Déconnexion avec révocation des tokens si nécessaire.
- Réinitialisation du mot de passe.
- Modification du mot de passe.
- Vérification de l'adresse email.
- Authentification à deux facteurs (2FA).
- Gestion avancée des sessions.
- Gestion des tentatives de connexion.

Ces fonctionnalités ne sont pas considérées comme terminées.
