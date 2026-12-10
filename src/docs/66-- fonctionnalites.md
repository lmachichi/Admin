
# Finetech — Suivi des fonctionnalités

## 1. Présentation

Ce document centralise les fonctionnalités de Finetech et leur état d'avancement.

Finetech est un SaaS de gestion financière multi-tenant.

Le développement se fait progressivement, avec une validation technique avant de passer à la fonctionnalité suivante.

## 2. Statuts utilisés

| Statut | Signification |
|---|---|
| TERMINÉ | Fonctionnalité développée et validée |
| EN COURS | Fonctionnalité actuellement développée |
| PLANIFIÉ | Fonctionnalité prévue |
| À DÉFINIR | Besoin ou conception à préciser |

## 3. Architecture et fondations

| Fonctionnalité | Statut |
|---|---|
| Projet Java 25 | TERMINÉ |
| Spring Boot | TERMINÉ |
| Architecture modulaire | TERMINÉ |
| Organisation API / Application / Domain | TERMINÉ |
| Maven Wrapper | TERMINÉ |
| Configuration Spring Security | TERMINÉ |
| Configuration des environnements | EN COURS |
| Configuration cloud définitive | PLANIFIÉ |
| Pipeline CI/CD | PLANIFIÉ |

## 4. Module Tenants

### Inscription d'une entreprise

Endpoint :

```http
POST /api/tenants
```

Fonctionnalités :

| Fonctionnalité | Statut |
|---|---|
| Création d'un Tenant | TERMINÉ |
| Génération UUID du Tenant | TERMINÉ |
| Création du premier utilisateur | TERMINÉ |
| Attribution du rôle OWNER | TERMINÉ |
| Hachage BCrypt du mot de passe | TERMINÉ |
| Validation des données | TERMINÉ |
| Tests automatisés | TERMINÉ |

L'inscription crée une entreprise et son premier utilisateur propriétaire.

## 5. Module Authentication

### Login

Endpoint :

```http
POST /api/auth/login
```

Fonctionnalités :

| Fonctionnalité | Statut |
|---|---|
| Authentification par Tenant | TERMINÉ |
| Authentification par email | TERMINÉ |
| Vérification du mot de passe | TERMINÉ |
| Vérification du statut ACTIVE | TERMINÉ |
| Génération JWT | TERMINÉ |
| Signature HS256 | TERMINÉ |
| Expiration de 15 minutes | TERMINÉ |
| Validation JWT par Spring Security | TERMINÉ |
| Gestion des identifiants invalides | TERMINÉ |
| Tests automatisés | TERMINÉ |

### Évolutions

| Fonctionnalité | Statut |
|---|---|
| Refresh Token | PLANIFIÉ |
| Réinitialisation du mot de passe | PLANIFIÉ |
| Vérification email | PLANIFIÉ |
| Authentification 2FA | PLANIFIÉ |
| Gestion avancée des sessions | À DÉFINIR |

## 6. Module Users

Endpoints :

```http
POST /api/tenants/{tenantId}/users
GET  /api/tenants/{tenantId}/users
```

Fonctionnalités :

| Fonctionnalité | Statut |
|---|---|
| Entité User | TERMINÉ |
| UserRepository | TERMINÉ |
| UserService | TERMINÉ |
| UserController | TERMINÉ |
| CreateUserRequest | TERMINÉ |
| UserResponse | TERMINÉ |
| Création d'un utilisateur | TERMINÉ |
| Récupération des utilisateurs | TERMINÉ |
| Validation email | TERMINÉ |
| Validation du nom | TERMINÉ |
| Hachage du mot de passe | TERMINÉ |
| Vérification du Tenant dans le JWT | TERMINÉ |
| Protection POST multi-tenant | TERMINÉ |
| Protection GET multi-tenant | TERMINÉ |
| Tests du Controller | TERMINÉ |
| Tests du Service | TERMINÉ |
| Tests Postman | TERMINÉ |

### Tests Postman validés

| Scénario | Résultat |
|---|---|
| Login | HTTP 200 |
| Création dans son Tenant | HTTP 201 |
| Création dans un autre Tenant | HTTP 403 |
| Consultation de son Tenant | HTTP 200 |
| Consultation d'un autre Tenant | HTTP 403 |

### Évolutions Users

| Fonctionnalité | Statut |
|---|---|
| Modification d'un utilisateur | PLANIFIÉ |
| Consultation par ID | PLANIFIÉ |
| Désactivation d'un utilisateur | PLANIFIÉ |
| Suppression d'un utilisateur | À DÉFINIR |
| Modification du rôle | PLANIFIÉ |
| Modification du statut | PLANIFIÉ |
| Pagination | PLANIFIÉ |
| Recherche et filtres | PLANIFIÉ |

## 7. Module Security

| Fonctionnalité | Statut |
|---|---|
| Spring Security | TERMINÉ |
| Configuration stateless | TERMINÉ |
| Protection des endpoints | TERMINÉ |
| Authentification JWT | TERMINÉ |
| BCrypt | TERMINÉ |
| Vérification du Tenant dans UserController | TERMINÉ |
| Gestion des accès 401 | TERMINÉ |
| Gestion des accès 403 | TERMINÉ |
| Rôles OWNER / ADMIN / USER | TERMINÉ |
| Permissions RBAC complètes | PLANIFIÉ |
| Permissions par endpoint | PLANIFIÉ |
| Journal d'audit | PLANIFIÉ |

Important :

Les rôles sont présents dans le modèle métier, mais les permissions complètes basées sur les rôles ne sont pas encore considérées comme terminées.

## 8. Module Database

| Fonctionnalité | Statut |
|---|---|
| Entité Tenant | TERMINÉ |
| Entité User | TERMINÉ |
| Relation Tenant / User | TERMINÉ |
| Identifiants UUID | TERMINÉ |
| Persistance JPA | TERMINÉ |
| BCrypt avant persistance | TERMINÉ |
| MySQL HeatWave comme base cible | PLANIFIÉ |
| Migrations versionnées | PLANIFIÉ |
| Sauvegardes automatisées | PLANIFIÉ |
| Optimisation des index | PLANIFIÉ |

Les statuts concernant la base doivent être actualisés selon la configuration réellement utilisée dans chaque environnement.

## 9. Prochaine fonctionnalité : RBAC

### Objectif

Mettre en place un système complet de gestion des rôles et permissions.

RBAC signifie :

**Role-Based Access Control.**

L'autorisation dépend du rôle de l'utilisateur.

### Rôles

| Rôle | Responsabilité prévue |
|---|---|
| OWNER | Contrôle complet du Tenant |
| ADMIN | Administration du Tenant |
| USER | Utilisation des fonctionnalités autorisées |

### Travaux à réaliser

1. Définir les permissions disponibles.
2. Définir les permissions de chaque rôle.
3. Définir les règles de modification des rôles.
4. Protéger les endpoints avec les autorisations.
5. Vérifier l'isolation entre les Tenants.
6. Ajouter les tests unitaires.
7. Ajouter les tests de sécurité.
8. Vérifier le comportement avec Postman.

Statut : PLANIFIÉ.

## 10. Modules financiers futurs

Les fonctionnalités métier financières seront développées après la consolidation des fondations.

### Gestion des comptes

- Création de comptes financiers.
- Modification des comptes.
- Consultation des soldes.
- Gestion des types de comptes.
- Gestion des devises.

Statut : PLANIFIÉ.

### Gestion des catégories

- Création de catégories.
- Modification de catégories.
- Catégories de revenus.
- Catégories de dépenses.

Statut : PLANIFIÉ.

### Gestion des transactions

- Enregistrement des revenus.
- Enregistrement des dépenses.
- Modification des transactions.
- Suppression ou annulation.
- Historique des transactions.
- Filtres par période.
- Association aux comptes et catégories.

Statut : PLANIFIÉ.

### Dashboard

- Solde total.
- Total des revenus.
- Total des dépenses.
- Bilan financier.
- Graphiques.
- Historique récent.
- Statistiques par période.

Statut : PLANIFIÉ.

## 11. Abonnements SaaS

Finetech doit évoluer vers un modèle commercial par abonnement.

Concept prévu :

- Offre gratuite.
- Offres payantes.
- Limites selon l'abonnement.
- Fonctionnalités supplémentaires.
- Gestion des abonnements.
- Gestion des paiements.
- Suivi des renouvellements.

Statut : PLANIFIÉ.

## 12. Interfaces futures

### Interface Web

Technologies envisagées :

- HTML.
- CSS.
- JavaScript Vanilla.
- Bootstrap.

React pourra être envisagé ultérieurement si les besoins le justifient.

Statut : PLANIFIÉ.

### Application Android

Technologies prévues :

- Java.
- XML.
- API REST Finetech.

Statut : PLANIFIÉ.

## 13. Tests et qualité

Objectif : chaque fonctionnalité doit être validée avant de passer à la suivante.

Definition of Done :

1. Repository développé si nécessaire.
2. Service développé.
3. Controller développé.
4. Validation des données.
5. Gestion des erreurs.
6. Tests automatisés.
7. Tests Postman.
8. Vérification de la sécurité.
9. Documentation actualisée.

Commande de validation :

```bash
./mvnw clean verify
```

Résultat attendu :

```text
BUILD SUCCESS
```

## 14. Progression actuelle

Les fondations principales du projet sont en place :

- Inscription Tenant.
- Authentification.
- JWT.
- Gestion des utilisateurs.
- Sécurité de base.
- Isolation multi-tenant pour les endpoints Users.
- Tests automatisés.
- Tests Postman.

La prochaine étape de développement est la fonctionnalité complète de gestion des rôles et permissions (RBAC).

## 15. Règle de développement

Finetech doit avancer fonctionnalité par fonctionnalité.

Une fonctionnalité ne doit pas être considérée comme terminée uniquement parce que son code compile.

Elle doit être :

- Compréhensible.
- Fonctionnelle.
- Testée.
- Sécurisée.
- Documentée.

L'objectif est de construire progressivement un véritable SaaS financier tout en maîtrisant les concepts Java et Spring Boot.
