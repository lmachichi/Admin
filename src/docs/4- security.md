# FINTECH SaaS — Security

## 1. Présentation

La sécurité est un élément fondamental de FINTECH SaaS.

L'application manipule des informations financières et personnelles. Elle doit donc garantir la confidentialité, l'intégrité et la disponibilité des données.

## 2. Objectifs de sécurité

- Protéger les comptes utilisateurs.
- Empêcher les accès non autorisés.
- Sécuriser les communications.
- Protéger les données financières.
- Garantir l'isolation entre tenants.
- Prévenir les accès aux données d'autres entreprises.

## 3. Authentification

L'authentification utilise JWT.

Après une connexion réussie :

1. Le serveur vérifie les identifiants.
2. Le serveur génère un token.
3. Le client conserve le token de manière sécurisée.
4. Le client transmet le token à chaque requête protégée.
5. Le serveur vérifie le token.

## 4. Gestion des mots de passe

Les mots de passe doivent être protégés avec BCrypt.

Règles :

- Ne jamais enregistrer un mot de passe en texte clair.
- Ne jamais retourner un mot de passe dans une réponse API.
- Ne jamais enregistrer les mots de passe dans les logs.
- Ne jamais transmettre les mots de passe dans une URL.
- Utiliser une politique de mot de passe robuste.

## 5. Autorisation

L'autorisation détermine les actions qu'un utilisateur peut effectuer.

Elle doit vérifier :

- L'identité de l'utilisateur.
- Son tenant.
- Son statut.
- Ses permissions.
- Son rôle lorsque le système de rôles sera disponible.

L'authentification répond à la question :

« Qui êtes-vous ? »

L'autorisation répond à la question :

« Avez-vous le droit d'effectuer cette action ? »

## 6. Multi-tenancy et isolation

FINTECH SaaS utilise une base de données partagée.

Chaque entreprise possède son propre tenant.

L'identifiant `tenant_id` permet d'associer les données à leur propriétaire.

Règles obligatoires :

- Un utilisateur ne peut accéder qu'aux données autorisées de son tenant.
- Le tenant doit être déterminé à partir du contexte authentifié.
- Les requêtes doivent filtrer les données par tenant.
- Les identifiants reçus du client ne doivent jamais suffire à autoriser un accès.
- Les opérations de modification et suppression doivent également vérifier le tenant.

## 7. Protection des API

Les endpoints doivent être classés en deux catégories.

### Endpoints publics

Exemple :

```http
POST /api/auth/login
```

Ces endpoints sont accessibles sans JWT.

### Endpoints protégés

Exemples :

```http
GET /api/users
GET /api/users/{id}
POST /api/users
```

Ces endpoints nécessitent une authentification et une autorisation appropriées.

## 8. Gestion des erreurs HTTP

| Code | Signification |
|---|---|
| 400 | Requête incorrecte |
| 401 | Non authentifié |
| 403 | Accès interdit |
| 404 | Ressource inexistante ou non accessible |
| 409 | Conflit de données |
| 500 | Erreur interne |

Les réponses d'erreur ne doivent pas révéler d'informations sensibles.

## 9. Variables d'environnement

Les informations sensibles doivent être conservées dans des variables d'environnement.

Exemples :

```properties
DB_URL=${DB_URL}
DB_USERNAME=${DB_USERNAME}
DB_PASSWORD=${DB_PASSWORD}
JWT_SECRET=${JWT_SECRET}
```

Ne jamais enregistrer les secrets dans GitHub ou dans le dépôt public.

## 10. Communications

En production :

- Utiliser HTTPS.
- Protéger les endpoints.
- Configurer correctement CORS.
- Éviter l'exposition des informations internes.
- Utiliser des logs sécurisés.

## 11. Tests de sécurité

Les scénarios suivants doivent être testés :

- Accès sans authentification.
- Token invalide.
- Token expiré.
- Accès avec un utilisateur désactivé.
- Accès à un autre tenant.
- Tentative de modification non autorisée.
- Vérification de la protection des mots de passe.
- Vérification des permissions.

## 12. Évolutions futures

- Gestion des rôles et permissions.
- Limitation des tentatives de connexion.
- Réinitialisation sécurisée des mots de passe.
- Vérification des emails.
- Authentification à deux facteurs (2FA).
- Journalisation des événements de sécurité.
- Politique de rotation des secrets JWT.

## 13. Principe fondamental

La sécurité doit être appliquée côté serveur.

Une interface Web ou Android ne doit jamais être considérée comme une protection suffisante.