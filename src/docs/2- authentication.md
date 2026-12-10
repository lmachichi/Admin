# FINTECH SaaS — Authentication

## 1. Présentation

Le module Authentication est responsable de l'authentification des utilisateurs de FINTECH SaaS.

Il permet à un utilisateur de se connecter à son compte et d'obtenir un token JWT pour accéder aux ressources protégées de l'application.

## 2. Objectifs

- Authentifier les utilisateurs.
- Vérifier les identifiants.
- Vérifier l'appartenance au tenant.
- Générer un JWT.
- Protéger les endpoints.
- Empêcher les accès non autorisés.

## 3. Technologies

- Java 25
- Spring Boot
- Spring Security (intégration de la sécurité à compléter selon la configuration actuelle)
- BCrypt
- JWT
- Jakarta Validation

## 4. Endpoint Login

### POST /api/auth/login

Permet à un utilisateur de se connecter.

### Request

```json
{
  "tenantId": "UUID_DU_TENANT",
  "email": "user@example.com",
  "password": "password123"
}
```

### Traitement

1. Recevoir les informations de connexion.
2. Valider les données.
3. Rechercher l'utilisateur dans le tenant concerné.
4. Vérifier que l'utilisateur existe.
5. Vérifier son statut.
6. Comparer le mot de passe avec BCrypt.
7. Générer un JWT.
8. Retourner le token au client.

### Response

```json
{
  "accessToken": "JWT_TOKEN"
}
```

## 5. JWT

Le JWT représente l'identité authentifiée de l'utilisateur.

Il contient notamment les informations nécessaires pour identifier :

- L'utilisateur.
- Le tenant auquel il appartient.
- La date d'expiration du token.

Les données sensibles, notamment le mot de passe, ne doivent jamais être placées dans le token.

## 6. Utilisation du JWT

Après connexion, le client doit envoyer le token dans l'en-tête HTTP :

```http
Authorization: Bearer JWT_TOKEN
```

Le serveur vérifie le token avant d'autoriser l'accès aux endpoints protégés.

## 7. Codes HTTP

| Code | Signification |
|---|---|
| 200 | Authentification réussie |
| 400 | Requête invalide |
| 401 | Authentification incorrecte ou token absent/invalide |
| 403 | Utilisateur authentifié mais accès interdit |
| 500 | Erreur serveur |

## 8. Sécurité

- Les mots de passe sont hachés avec BCrypt.
- Les mots de passe ne sont jamais retournés par l'API.
- Le JWT possède une durée de validité limitée.
- La clé secrète JWT est configurée dans les variables d'environnement.
- Les endpoints protégés doivent vérifier l'identité et le tenant.

## 9. Tests

Les scénarios à tester sont :

- Connexion avec des identifiants valides.
- Connexion avec un mot de passe incorrect.
- Connexion avec un email inexistant.
- Connexion avec un tenant incorrect.
- Accès sans JWT.
- Accès avec un JWT invalide.
- Accès avec un JWT expiré.
- Accès à une ressource appartenant à un autre tenant.

## 10. État du module

Le flux de connexion et la génération du JWT ont été développés et testés.

Les contrôles de sécurité complémentaires et la protection complète de toutes les ressources doivent être vérifiés au fur et à mesure de l'évolution du projet.