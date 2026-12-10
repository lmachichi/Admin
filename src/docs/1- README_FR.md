
# Finetech

**Plateforme SaaS de gestion financière multi-tenant**

Finetech est un projet personnel de développement d'une plateforme SaaS financière avec Java et Spring Boot.

L'objectif est de construire progressivement une application permettant à plusieurs entreprises de gérer leurs activités financières dans un environnement sécurisé, avec isolation des données entre les entreprises.

Le projet suit une architecture modulaire et évolutive, avec une approche pédagogique permettant de maîtriser les technologies utilisées pendant le développement.

---

## 1. Objectifs du projet

Finetech a pour objectifs de :

- Proposer une plateforme SaaS financière.
- Permettre à plusieurs entreprises d'utiliser la même application.
- Garantir l'isolation des données entre les entreprises.
- Gérer les utilisateurs et leurs rôles.
- Sécuriser l'authentification.
- Gérer les revenus et les dépenses.
- Fournir des tableaux de bord financiers.
- Proposer ultérieurement des abonnements gratuits et payants.

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 25 | Langage principal |
| Spring Boot 4.1.2 | Backend |
| Spring Web | API REST |
| Spring Security | Sécurité |
| Spring Data JPA | Accès aux données |
| Hibernate | ORM |
| Jakarta Validation | Validation |
| JWT | Authentification |
| BCrypt | Hachage des mots de passe |
| Maven | Build et dépendances |
| JUnit 5 | Tests |
| Mockito | Tests et simulation |
| MockMvc | Tests API |
| Postman | Tests manuels |
| MySQL HeatWave | Base de données cible |

### Interfaces prévues

**Web :**
- HTML
- CSS
- JavaScript Vanilla
- Bootstrap

**Android :**
- Java
- XML

React pourra être envisagé ultérieurement si les besoins du projet le justifient.

## 3. Architecture

Finetech utilise une architecture de type **Modular Monolith**.

L'application est construite comme un seul backend Spring Boot, organisé en modules métier indépendants.

Principaux modules :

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

### Séparation des responsabilités

| Couche | Responsabilité |
|---|---|
| API | Controllers et DTO |
| Application | Logique applicative et Services |
| Domain | Entités et règles métier |
| Infrastructure | Persistance et intégrations techniques |

Cette organisation permet de garder un code structuré, maintenable et évolutif.

## 4. Architecture multi-tenant

Finetech est conçu comme une application SaaS multi-tenant.

Un Tenant représente une entreprise cliente.

Chaque utilisateur appartient à un Tenant.

Relation principale :

```text
Tenant
  |
  | 1
  |
  | N
  |
User
```

Le JWT contient l'identifiant du Tenant authentifié.

Les opérations de gestion des utilisateurs vérifient que le Tenant demandé correspond au Tenant du JWT.

L'objectif est d'empêcher une entreprise d'accéder aux données d'une autre entreprise.

## 5. Fonctionnalités développées

### 5.1 Inscription d'un Tenant

Endpoint :

```http
POST /api/tenants
```

Fonctionnalités :

- Création d'une entreprise.
- Génération d'un UUID.
- Création du premier utilisateur.
- Attribution automatique du rôle OWNER.
- Hachage du mot de passe avec BCrypt.

**Statut : TERMINÉ**

### 5.2 Authentification

Endpoint :

```http
POST /api/auth/login
```

Fonctionnalités :

- Connexion avec Tenant ID, email et mot de passe.
- Vérification des identifiants.
- Vérification du statut ACTIVE.
- Génération d'un JWT.
- Signature HS256.
- Expiration après 15 minutes.
- Protection des endpoints avec Spring Security.

**Statut : TERMINÉ**

### 5.3 Gestion des utilisateurs

Endpoints :

```http
POST /api/tenants/{tenantId}/users

GET /api/tenants/{tenantId}/users
```

Fonctionnalités :

- Création d'utilisateurs.
- Récupération des utilisateurs d'un Tenant.
- Validation des données.
- Hachage BCrypt.
- Vérification du Tenant contenu dans le JWT.
- Protection contre les accès à un autre Tenant.

**Statut : TERMINÉ**

### 5.4 Rôles disponibles

Les rôles actuellement définis sont :

| Rôle | Description |
|---|---|
| OWNER | Propriétaire du Tenant |
| ADMIN | Administrateur |
| USER | Utilisateur standard |

Les statuts des comptes sont :

- ACTIVE
- INACTIVE
- BLOCKED

Le système complet de permissions RBAC reste à développer.

## 6. Sécurité

Les mécanismes de sécurité actuellement utilisés :

- Spring Security.
- JWT.
- BCrypt.
- Validation des données.
- Autorisation des endpoints.
- Isolation multi-tenant.
- DTO pour contrôler les données retournées.

### Codes HTTP importants

| Code | Signification |
|---|---|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |

Les secrets JWT et les mots de passe de la base de données doivent être fournis par des variables d'environnement.

Ne jamais publier de token, de mot de passe ou de secret dans GitHub.

## 7. Tests

Le projet utilise :

- JUnit 5.
- Mockito.
- MockMvc.
- Postman.

### Tests automatisés

Dernière validation connue :

```text
Tests run: 25
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

### Tests Postman réalisés

| Scénario | Résultat |
|---|---|
| Login | HTTP 200 |
| Création utilisateur dans son Tenant | HTTP 201 |
| Création dans un autre Tenant | HTTP 403 |
| Consultation de son Tenant | HTTP 200 |
| Consultation d'un autre Tenant | HTTP 403 |

Ces tests confirment le fonctionnement des endpoints Users et de leur contrôle d'isolation multi-tenant.

## 8. Installation et exécution

### Prérequis

- Windows 11 ou environnement compatible.
- JDK 25.
- IntelliJ IDEA.
- Git.
- Maven Wrapper.
- Une base de données compatible avec la configuration du projet.

### Cloner le projet

```bash
git clone URL_DU_REPOSITORY
```

Entrer dans le répertoire :

```bash
cd fintech
```

### Vérifier Java

```bash
java --version
```

### Vérifier Maven

```bash
./mvnw --version
```

### Compiler et tester

```bash
./mvnw clean verify
```

### Démarrer l'application

Exemple avec le profil local :

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

L'application utilise le port configuré dans Spring Boot, actuellement prévu par défaut sur :

```text
http://localhost:8080
```

La base de données et les variables d'environnement doivent être correctement configurées avant le démarrage.

## 9. Configuration

La configuration dépend de l'environnement.

Variables d'environnement possibles :

```text
DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET
```

Les noms exacts doivent correspondre aux placeholders présents dans les fichiers de configuration.

Ne pas enregistrer les véritables valeurs des secrets dans le dépôt Git.

## 10. Structure de la documentation

La documentation technique est organisée dans les fichiers suivants :

| Fichier | Description |
|---|---|
| README_FR.md | Présentation générale du projet |
| architecture.md | Architecture et organisation du code |
| authentication.md | Inscription et authentification |
| users.md | Gestion des utilisateurs |
| security.md | Sécurité et isolation multi-tenant |
| database.md | Modèle de données et persistance |
| fonctionnalites.md | Suivi des fonctionnalités |

## 11. Roadmap

### Phase 1 — Fondations

- [x] Configuration du projet Spring Boot.
- [x] Architecture modulaire.
- [x] Module Tenants.
- [x] Inscription d'une entreprise.
- [x] Création du premier OWNER.
- [x] Hachage BCrypt.

### Phase 2 — Authentification

- [x] Login.
- [x] Génération JWT.
- [x] Validation JWT.
- [x] Spring Security.
- [x] Protection des endpoints.

### Phase 3 — Gestion des utilisateurs

- [x] Création d'utilisateurs.
- [x] Récupération des utilisateurs.
- [x] Validation des données.
- [x] Isolation multi-tenant.
- [x] Tests automatisés.
- [x] Tests Postman.

### Phase 4 — Autorisations RBAC

- [ ] Définition des permissions.
- [ ] Association des permissions aux rôles.
- [ ] Protection des endpoints par rôle.
- [ ] Gestion des autorisations OWNER.
- [ ] Gestion des autorisations ADMIN.
- [ ] Gestion des autorisations USER.
- [ ] Tests de sécurité.

### Phase 5 — Gestion financière

- [ ] Gestion des comptes.
- [ ] Gestion des catégories.
- [ ] Gestion des revenus.
- [ ] Gestion des dépenses.
- [ ] Gestion des transactions.
- [ ] Historique financier.
- [ ] Dashboard.
- [ ] Graphiques et statistiques.

### Phase 6 — SaaS et abonnements

- [ ] Gestion des plans.
- [ ] Offre gratuite.
- [ ] Offres payantes.
- [ ] Limites selon l'abonnement.
- [ ] Gestion des paiements.
- [ ] Renouvellements.

### Phase 7 — Interfaces

- [ ] Interface Web.
- [ ] Dashboard Web.
- [ ] Application Android Java + XML.
- [ ] Connexion des interfaces à l'API.

### Phase 8 — Production

- [ ] Configuration cloud.
- [ ] Déploiement.
- [ ] CI/CD.
- [ ] Sauvegardes.
- [ ] Monitoring.
- [ ] Journalisation.
- [ ] Tests de performance.

## 12. Méthode de développement

Chaque fonctionnalité doit être développée et validée avant de passer à la suivante.

### Definition of Done

Une fonctionnalité est considérée comme terminée lorsque :

1. Le Repository est développé si nécessaire.
2. Le Service est fonctionnel.
3. Le Controller est opérationnel.
4. Les données sont validées.
5. Les erreurs sont correctement gérées.
6. Les tests automatisés passent.
7. Les tests Postman sont validés.
8. La sécurité est vérifiée.
9. La documentation est actualisée.

Commande de validation :

```bash
./mvnw clean verify
```

Résultat attendu :

```text
BUILD SUCCESS
```

## 13. Philosophie du projet

Finetech est développé progressivement avec une priorité donnée à :

- La compréhension du code.
- La qualité de l'architecture.
- La sécurité.
- La maintenabilité.
- Les tests.
- L'autonomie technique.

Le projet privilégie une architecture simple et solide avant d'introduire des technologies ou des abstractions supplémentaires.

---

**Finetech — Construire progressivement une plateforme SaaS financière sécurisée, modulaire et évolutive.**
