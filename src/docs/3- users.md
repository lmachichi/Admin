# FINTECH SaaS — Users Management

## 1. Présentation

Le module Users est responsable de la gestion des utilisateurs de FINTECH SaaS.

Il permet de créer, consulter, modifier et gérer les comptes utilisateurs.

Chaque utilisateur appartient à un tenant.

## 2. Objectifs

- Créer des utilisateurs.
- Consulter les utilisateurs.
- Modifier les informations d'un utilisateur.
- Gérer le statut d'un utilisateur.
- Associer chaque utilisateur à un tenant.
- Protéger les informations personnelles.
- Empêcher l'accès aux utilisateurs d'autres tenants.

## 3. Organisation du module

Le module Users est organisé en plusieurs couches.

### Domain

Contient les objets métier :

- User
- UserStatus

### Application

Contient :

- UserService
- Logique de gestion des utilisateurs.
- Règles métier.

### Infrastructure

Contient :

- UserRepository
- Accès à la base de données.
- Persistance des utilisateurs.

### API

Contient :

- UserController
- DTO
- Validation des requêtes.
- Réponses HTTP.

## 4. Entité User

L'entité User représente un utilisateur de la plateforme.

Elle utilise un identifiant UUID.

Les informations principales comprennent :

| Champ | Description |
|---|---|
| id | Identifiant unique |
| tenantId | Identifiant du tenant |
| email | Adresse email |
| password | Mot de passe haché |
| status | État du compte |
| createdAt | Date de création |
| updatedAt | Date de modification |

Les champs exacts doivent correspondre à l'entité réellement implémentée.

## 5. UserStatus

UserStatus représente l'état du compte utilisateur.

Exemples d'états possibles :

- ACTIVE : compte actif.
- INACTIVE : compte désactivé.
- PENDING : compte en attente d'activation.
- BLOCKED : compte bloqué.

Les valeurs définitives doivent correspondre à l'énumération du projet.

## 6. DTO

Les DTO (Data Transfer Objects) permettent de contrôler les informations échangées entre le client et l'API.

Ils évitent d'exposer directement l'entité User.

Les DTO de réponse ne doivent jamais contenir :

- Le mot de passe.
- Le hash BCrypt.
- Les informations internes de sécurité.

## 7. Repository

UserRepository est responsable de la communication avec la base de données.

Il permet notamment de :

- Rechercher un utilisateur par identifiant.
- Rechercher un utilisateur par email et tenant.
- Enregistrer un utilisateur.
- Vérifier l'existence d'un utilisateur.

La recherche par email doit tenir compte du tenant.

Un même email peut donc exister dans plusieurs tenants différents.

## 8. Service

UserService contient la logique métier du module.

Responsabilités :

- Créer un utilisateur.
- Vérifier les règles métier.
- Vérifier les doublons dans un tenant.
- Modifier les informations.
- Gérer le statut.
- Garantir l'isolation des tenants.

Le Service ne doit pas dépendre directement du protocole HTTP.

## 9. Controller

UserController expose les endpoints REST.

Exemples d'endpoints :

| Méthode | Endpoint | Objectif |
|---|---|---|
| POST | /api/users | Créer un utilisateur |
| GET | /api/users | Lister les utilisateurs |
| GET | /api/users/{id} | Consulter un utilisateur |
| PUT | /api/users/{id} | Modifier un utilisateur |
| PATCH | /api/users/{id}/status | Modifier le statut |
| DELETE | /api/users/{id} | Supprimer un utilisateur |

Ces endpoints représentent la cible fonctionnelle ; ils doivent être comparés au Controller réellement disponible.

## 10. Règles métier

- Chaque utilisateur appartient à un tenant.
- Un utilisateur ne peut pas consulter les utilisateurs d'un autre tenant.
- L'email doit respecter le format attendu.
- Le mot de passe doit être stocké sous forme hachée.
- Les informations sensibles ne doivent pas être retournées.
- Les modifications doivent respecter les règles de statut.
- Les identifiants utilisateurs sont uniques.

## 11. Tests

Les tests doivent couvrir :

- Création d'un utilisateur.
- Consultation d'un utilisateur.
- Modification d'un utilisateur.
- Modification du statut.
- Recherche d'un utilisateur inexistant.
- Email déjà utilisé dans le même tenant.
- Même email dans deux tenants différents.
- Tentative d'accès à un utilisateur d'un autre tenant.
- Vérification de l'absence du mot de passe dans les DTO.

## 12. État du module

Le module Users a été développé avec ses premières couches métier et API.

Les tests de compilation et les tests HTTP ont été effectués.

Les fonctionnalités complémentaires doivent être validées selon les endpoints réellement implémentés.