[🇬🇧 English](README.md) |
[🇫🇷 Français](README_FR.md) |
[🇧🇷 Português](README/README_PT.md) |
[🇪🇸 Español](README/README_ES.md) |
[🇨🇳 中文](README/README_ZH.md) |
[🇷🇺 Русский](README/README_RU.md) |
[🇸🇦 العربية](README/README_AR.md)

# FINTECH SaaS

**Une plateforme SaaS de gestion financière**

FINTECH SaaS est une plateforme de gestion financière multi-tenant conçue pour aider les particuliers et les entreprises à gérer leurs opérations financières grâce à une application sécurisée et évolutive.

Le projet est développé avec Java et Spring Boot, en suivant une architecture modulaire axée sur la sécurité, la maintenabilité et l'évolutivité.

---

## 1. Présentation du projet

FINTECH SaaS a pour objectif de fournir une plateforme centralisée permettant de gérer les activités financières.

La plateforme est conçue pour prendre en charge plusieurs entreprises (tenants), avec une isolation des données et des comptes utilisateurs indépendants.

### Objectifs principaux

- Gérer les utilisateurs et l'authentification.
- Gérer les comptes financiers.
- Suivre les revenus et les dépenses.
- Organiser les transactions financières.
- Suivre les performances financières.
- Fournir des tableaux de bord et des rapports financiers.
- Prendre en charge un modèle économique SaaS par abonnement.

---

## 2. Technologies

| Technologie | Utilisation |
|---|---|
| Java 25 | Langage de programmation backend |
| Spring Boot 4.1.1 | Framework backend |
| Spring Data JPA | Persistance des données |
| Hibernate | Mapping objet-relationnel (ORM) |
| MySQL | Base de données relationnelle |
| Maven | Gestion des dépendances |
| Spring Security | Sécurité de l'application |
| JWT | Authentification |
| BCrypt | Hachage des mots de passe |
| JUnit 5 | Tests unitaires |
| Mockito | Tests avec objets simulés |
| Postman | Tests de l'API |
| Git | Gestion du code source |

### Frontend (Prévu)

- HTML5
- CSS3
- JavaScript Vanilla
- Bootstrap

### Application mobile (Prévue)

- Java
- Android XML

---

## 3. Architecture

L'application suit une architecture monolithique modulaire avec une séparation des responsabilités.

### Couches principales

```text
FINTECH
│
├── API
│   └── Contrôleurs, DTO et endpoints REST
│
├── Application
│   └── Services et logique applicative
│
├── Domain
│   └── Entités et règles métier
│
└── Infrastructure
    └── Repositories et accès à la base de données
```

### Modules principaux

| Module | Responsabilité |
|---|---|
| Auth | Authentification des utilisateurs |
| Users | Gestion des utilisateurs |
| Tenants | Gestion des entreprises |
| Security | Authentification et autorisations |
| Accounts | Gestion des comptes financiers |
| Transactions | Transactions financières |
| Categories | Catégories de revenus et de dépenses |
| Budgets | Gestion des budgets |
| Dashboard | Vue d'ensemble financière |

---

## 4. Structure du projet

```text
FINTECH/
│
├── docs/
│   ├── architecture.md
│   ├── authentication.md
│   ├── users.md
│   ├── security.md
│   └── database.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/appsaaas/fintech/
│   │   │       ├── auth/
│   │   │       ├── users/
│   │   │       ├── tenants/
│   │   │       └── security/
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
└── README_FR.md
```

---

## 5. Fonctionnalités

### Fonctionnalités développées

- [x] Première structure de gestion des utilisateurs.
- [x] Authentification des utilisateurs (Login).
- [x] Génération de tokens JWT.
- [x] DTO utilisateur.
- [x] User Service.
- [x] User Repository.
- [x] User Controller.
- [x] Premiers tests automatisés.
- [x] Tests de l'API avec Postman.

### En développement / prévues

- [ ] Configuration complète de la sécurité.
- [ ] Isolation complète des tenants.
- [ ] Gestion des rôles et permissions.
- [ ] Récupération du mot de passe.
- [ ] Vérification des adresses email.
- [ ] Comptes financiers.
- [ ] Gestion des revenus.
- [ ] Gestion des dépenses.
- [ ] Transactions financières.
- [ ] Catégories.
- [ ] Budgets.
- [ ] Tableau de bord.
- [ ] Rapports financiers.
- [ ] Gestion des abonnements SaaS.
- [ ] Application Web.
- [ ] Application Android.

---

## 6. Architecture Multi-Tenancy

FINTECH SaaS utilise une architecture avec une base de données partagée.

Chaque entreprise possède un identifiant unique appelé `tenant_id`.

Les données métier sont associées à leur tenant respectif.

Cette architecture permet à plusieurs entreprises d'utiliser la même application tout en maintenant une isolation logique de leurs données.

### Principes principaux

- Chaque tenant possède ses propres utilisateurs.
- Chaque tenant accède uniquement aux données auxquelles il est autorisé.
- Les requêtes vers la base de données doivent respecter les limites des tenants.
- L'isolation des tenants est appliquée dans le backend.

---

## 7. Authentification et sécurité

Le système d'authentification utilise les JSON Web Tokens (JWT).

### Flux d'authentification

```text
Client
  |
  v
POST /api/auth/login
  |
  v
Vérification des identifiants
  |
  v
Génération du JWT
  |
  v
Retour du token d'accès
  |
  v
Accès aux ressources protégées
```

### Principes de sécurité

- Hachage des mots de passe avec BCrypt.
- Authentification basée sur JWT.
- Endpoints REST protégés.
- Isolation des données par tenant.
- Variables d'environnement pour les configurations sensibles.
- HTTPS en production.

---

## 8. Base de données

Le projet utilise MySQL comme système de gestion de base de données relationnelle.

MySQL HeatWave est l'environnement cloud envisagé pour l'hébergement de la base de données.

### Entités principales

- Tenant
- User
- Account
- Category
- Transaction

L'architecture de la base de données évoluera au fur et à mesure de l'implémentation des nouveaux modules financiers.

---

## 9. Installation et démarrage

### Prérequis

- Java JDK 25.
- Maven Wrapper.
- MySQL.
- IntelliJ IDEA (recommandé).
- Postman (pour tester l'API).

### Cloner le dépôt

```bash
git clone YOUR_REPOSITORY_URL
```

```bash
cd FINTECH
```

### Configurer les variables d'environnement

Configurer la connexion à la base de données :

```properties
DB_URL=jdbc:mysql://localhost:3306/fintech
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

Ces valeurs doivent être configurées dans l'environnement et ne doivent pas être publiées comme secrets dans Git.

### Compiler et exécuter les tests

Sous Windows :

```powershell
.\mvnw.cmd clean verify
```

### Démarrer l'application

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

Il est également possible de démarrer le fichier JAR généré :

```powershell
java -jar target/fintech.jar --spring.profiles.active=local
```

Le nom réel du fichier JAR doit correspondre à la configuration définie dans `../../pom.xml`.

---

## 10. Tests de l'API

Postman est utilisé pour tester les endpoints REST.

Exemple d'endpoint d'authentification :

```http
POST /api/auth/login
```

Exemple d'endpoint utilisateur :

```http
GET /api/users
```

Les endpoints protégés nécessitent l'en-tête suivant :

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

Pour connaître les endpoints actuellement disponibles, consultez les contrôleurs de l'API.

---

## 11. Documentation technique

La documentation technique est disponible dans le dossier `docs/`.

| Fichier | Description |
|---|---|
| architecture.md | Architecture de l'application |
| authentication.md | Authentification et JWT |
| users.md | Gestion des utilisateurs |
| security.md | Principes de sécurité |
| database.md | Architecture de la base de données |

---

## 12. Feuille de route du projet

### Phase 1 — Fondations

- Configuration du projet.
- Architecture modulaire.
- Fondations du système multi-tenant.
- Gestion des utilisateurs.
- Authentification.
- Sécurité.

### Phase 2 — Gestion financière

- Comptes financiers.
- Gestion des revenus.
- Gestion des dépenses.
- Transactions.
- Catégories.

### Phase 3 — Analyse financière

- Tableau de bord.
- Statistiques financières.
- Graphiques.
- Rapports.
- Gestion des budgets.

### Phase 4 — Plateforme SaaS

- Gestion des abonnements.
- Formules gratuites et premium.
- Intégration des paiements.
- Administration des tenants.

### Phase 5 — Applications

- Application Web.
- Application Android.
- Déploiement cloud.
- Pipeline CI/CD.

---

## 13. Philosophie de développement

Le projet est développé progressivement, en privilégiant des fonctionnalités complètes et testées.

Chaque fonctionnalité doit inclure, lorsque cela est nécessaire :

1. Domain
2. Repository
3. Service
4. Controller
5. DTO et validation
6. Tests unitaires et tests d'intégration
7. Tests API
8. Documentation

L'objectif est de maintenir un code propre, compréhensible, maintenable et sécurisé.

---

## 14. État du projet

**Statut :** Développement actif

**Version :** 0.1.0

**Backend :** Java 25 + Spring Boot

**Base de données :** MySQL

**Architecture :** Monolithe modulaire

---

## 15. Licence

Ce projet est actuellement en développement privé.

Les conditions de licence et de distribution seront définies ultérieurement.