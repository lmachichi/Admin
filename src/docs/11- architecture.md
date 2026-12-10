
# Finetech — Architecture du projet

## 1. Présentation

Finetech est une application SaaS de gestion financière développée avec Java et Spring Boot.

Le projet a pour objectif de proposer une plateforme financière multi-tenant permettant à plusieurs entreprises (Tenants) d'utiliser la même application tout en conservant l'isolation de leurs données.

Le développement suit une approche progressive : chaque fonctionnalité est développée, testée et validée avant de passer à la suivante.

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 25 | Langage principal |
| Spring Boot 4.1.2 | Framework backend |
| Spring Web | API REST |
| Spring Security | Sécurité et authentification |
| Spring Data JPA | Persistance des données |
| Hibernate | ORM |
| Jakarta Validation | Validation des données |
| JWT | Authentification par token |
| BCrypt | Hachage des mots de passe |
| Maven | Gestion des dépendances et build |
| JUnit 5 | Tests |
| Mockito | Simulation des dépendances |
| MockMvc | Tests des contrôleurs REST |
| Postman | Tests manuels de l'API |
| MySQL HeatWave | Base de données cible |

## 3. Style architectural

Finetech utilise une architecture de type :

**Modular Monolith (monolithe modulaire).**

L'application est déployée comme une seule application Spring Boot, mais son code est organisé en modules métier indépendants.

Cette approche permet :

- De garder une architecture simple au début du projet.
- De séparer les responsabilités métier.
- De limiter les dépendances entre modules.
- De faciliter les tests.
- De permettre une évolution future vers des services indépendants si cela devient nécessaire.

Les microservices ne sont pas nécessaires à ce stade.

## 4. Organisation des modules

Les principaux modules métier sont :

- `tenants` : gestion des entreprises clientes.
- `users` : gestion des utilisateurs.
- `auth` : authentification.
- `common` : éléments techniques partagés.

## 5. Organisation des couches

Chaque module métier suit une séparation des responsabilités.

### API

Contient les éléments liés à l'exposition HTTP :

- Controllers.
- Request DTOs.
- Response DTOs.
- Validation des requêtes.

Le Controller reçoit les requêtes HTTP, valide les entrées et délègue le traitement au Service.

### Application

Contient la logique applicative :

- Services.
- Cas d'utilisation.
- Orchestration des opérations métier.

Le Service applique les règles métier et utilise les repositories pour accéder aux données.

### Domain

Contient les éléments métier :

- Entités.
- Énumérations.
- Règles métier propres au domaine.

### Infrastructure

Cette couche peut accueillir les implémentations techniques nécessaires :

- Accès aux données.
- Intégrations externes.
- Services techniques.

Son utilisation doit évoluer selon les besoins réels du projet.

## 6. Structure des packages

Structure logique actuelle :

```text
com.appsaaas.fintech
│
├── tenants
│   ├── api
│   ├── application
│   ├── domain
│   └── infrastructure
│
├── users
│   ├── api
│   ├── application
│   ├── domain
│   └── infrastructure
│
├── auth
│   ├── api
│   ├── application
│   └── infrastructure
│
└── common
    ├── api
    └── config
```

Les packages peuvent évoluer au fur et à mesure du développement.

## 7. Responsabilités des principaux composants

### Controller

Responsable de la communication HTTP.

Exemple :

`UserController`

Il expose les endpoints de création et de récupération des utilisateurs.

### Service

Responsable de la logique métier.

Exemple :

`UserService`

Il effectue les opérations nécessaires à la création et à la récupération des utilisateurs.

### Repository

Responsable de l'accès aux données.

Il permet de rechercher, enregistrer et récupérer les entités sans placer les requêtes de persistance dans les Controllers.

### DTO

Un DTO (Data Transfer Object) permet de contrôler les données échangées entre l'API et ses clients.

Exemples :

- `CreateUserRequest`
- `UserResponse`

L'entité User ne doit pas être directement exposée par l'API.

## 8. Architecture multi-tenant

Finetech est conçu pour fonctionner en mode SaaS multi-tenant.

Un Tenant représente une entreprise cliente.

Chaque utilisateur appartient à un Tenant.

Relation logique :

```text
Tenant
  |
  | 1
  |
  | N
  |
User
```

Un utilisateur ne doit accéder qu'aux données autorisées pour son Tenant.

Le JWT contient notamment :

- L'identifiant de l'utilisateur (`sub`).
- L'identifiant du Tenant (`tenantId`).
- L'adresse email (`email`).
- La date d'expiration (`exp`).

Les Controllers concernés vérifient que le Tenant demandé correspond au Tenant contenu dans le JWT.

## 9. Principes de développement

Le projet suit les principes suivants :

1. Séparation des responsabilités.
2. Injection des dépendances par constructeur.
3. Utilisation de DTO pour les échanges HTTP.
4. Validation des données reçues.
5. Hachage des mots de passe avec BCrypt.
6. Authentification JWT.
7. Isolation des données entre Tenants.
8. Tests des couches importantes.
9. Pas de retour direct des mots de passe ou de leurs hashes.
10. Développement progressif, fonctionnalité par fonctionnalité.

## 10. Stratégie de tests

Le projet utilise :

- JUnit pour les tests.
- Mockito pour simuler les dépendances.
- MockMvc pour tester les endpoints.
- Postman pour les tests manuels.

Les tests doivent vérifier :

- Les cas de réussite.
- Les données invalides.
- Les erreurs d'authentification.
- Les erreurs d'autorisation.
- L'isolation entre les Tenants.

## 11. Évolution future

L'architecture pourra accueillir progressivement :

- Un système complet de permissions RBAC.
- La gestion des abonnements SaaS.
- Les fonctionnalités financières.
- Les tableaux de bord.
- Les rapports.
- Les notifications.
- Une interface Web.
- Une application Android.

Ces évolutions ne doivent pas être considérées comme déjà implémentées.
