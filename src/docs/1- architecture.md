# FINTECH SaaS — Architecture

## 1. Présentation

FINTECH SaaS est une application de gestion financière développée avec Java et Spring Boot.

L'objectif est de construire une plateforme SaaS permettant à plusieurs entreprises ou utilisateurs de gérer leurs opérations financières dans un environnement sécurisé.

L'application utilise une architecture monolithique modulaire afin de faciliter le développement, la maintenance et l'évolution du système.

## 2. Technologies

| Technologie | Utilisation |
|---|---|
| Java 25 | Langage backend |
| Spring Boot 4.1.1 | Framework backend |
| Spring Data JPA | Persistance des données |
| Hibernate | ORM |
| MySQL | Base de données |
| Maven | Gestion des dépendances |
| JWT | Authentification |
| BCrypt | Hachage des mots de passe |
| JUnit 5 | Tests |
| Mockito | Tests unitaires |
| Postman | Tests API |
| Git | Gestion du code source |

## 3. Architecture générale

L'application suit une architecture en couches organisée en modules fonctionnels.

Les principales couches sont :

- API
- Application
- Domain
- Infrastructure

### API

Responsabilités :
- Recevoir les requêtes HTTP.
- Exposer les endpoints REST.
- Valider les données entrantes.
- Transformer les réponses en DTO.
- Retourner les codes HTTP appropriés.

### Application

Responsabilités :
- Contenir la logique applicative.
- Orchestrer les opérations métier.
- Utiliser les repositories.
- Appliquer les règles de gestion.

### Domain

Responsabilités :
- Contenir les entités métier.
- Définir les énumérations.
- Représenter les règles fondamentales du domaine.
- Éviter les dépendances vers les contrôleurs.

### Infrastructure

Responsabilités :
- Accéder à la base de données.
- Implémenter la persistance.
- Configurer les composants techniques.
- Gérer les intégrations externes.

## 4. Organisation des modules

Les principaux modules fonctionnels sont :

- auth : authentification.
- users : gestion des utilisateurs.
- tenants : gestion des entreprises clientes.
- security : sécurité et autorisations.

Les futurs modules pourront inclure :

- accounts : comptes financiers.
- transactions : transactions financières.
- categories : catégories.
- budgets : budgets.
- reports : rapports financiers.
- dashboard : tableau de bord.

## 5. Flux d'une requête

Exemple : récupération d'un utilisateur.

1. Le client envoie une requête HTTP.
2. Le Controller reçoit la requête.
3. Le Controller appelle le Service.
4. Le Service applique les règles métier.
5. Le Service appelle le Repository.
6. Le Repository communique avec MySQL.
7. Le résultat revient au Service.
8. Le Controller retourne un DTO au client.

## 6. Principes architecturaux

- Séparation des responsabilités.
- Faible couplage entre les modules.
- Réutilisation des composants.
- DTO pour les échanges API.
- Repository Pattern pour la persistance.
- Tests unitaires et tests d'intégration.
- Séparation entre logique métier et infrastructure.
- Isolation des données entre tenants.

## 7. Multi-tenancy

FINTECH SaaS utilise une base de données partagée.

Chaque entreprise possède un identifiant unique appelé `tenant_id`.

Les données métier doivent être associées à un tenant.

Toutes les opérations de lecture, modification et suppression doivent respecter l'isolation des tenants.

## 8. Évolutivité

L'architecture doit permettre :

- L'ajout de nouveaux modules.
- L'intégration d'une interface Web.
- L'intégration d'une application Android.
- L'évolution vers des fonctionnalités SaaS payantes.
- L'intégration de services externes.
- Le déploiement dans un environnement cloud.

## 9. État du projet

Les modules Auth et Users constituent les premières fonctionnalités du système.

Les autres modules seront ajoutés progressivement, fonctionnalité complète par fonctionnalité complète.