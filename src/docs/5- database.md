# FINTECH SaaS — Database

## 1. Présentation

FINTECH SaaS utilise MySQL comme système de gestion de base de données relationnelle.

La base de données centralise les informations nécessaires au fonctionnement de l'application.

Elle doit garantir :

- La cohérence des données.
- L'intégrité référentielle.
- La sécurité.
- La séparation des données entre tenants.
- La fiabilité des transactions.

## 2. Technologie

| Technologie | Utilisation |
|---|---|
| MySQL | Base de données |
| MySQL HeatWave | Environnement cloud envisagé |
| Spring Data JPA | Accès aux données |
| Hibernate | Mapping objet-relationnel |
| Maven | Dépendances |

## 3. Stratégie Multi-tenancy

FINTECH SaaS utilise une base de données partagée entre plusieurs tenants.

Chaque entreprise possède un identifiant unique :

```text
tenant_id
```

Les tables contenant des données propres aux entreprises doivent inclure cet identifiant.

Exemple :

| id | tenant_id | name |
|---|---|---|
| UUID-001 | TENANT-A | User A |
| UUID-002 | TENANT-B | User B |

Cette stratégie permet de centraliser la gestion de la base de données tout en isolant logiquement les données.

## 4. Tables principales

### tenants

Contient les entreprises clientes de FINTECH SaaS.

Champs envisagés :

- id
- name
- status
- created_at
- updated_at

### users

Contient les utilisateurs.

Champs envisagés :

- id
- tenant_id
- email
- password
- status
- created_at
- updated_at

Une contrainte d'unicité composée sur `tenant_id` et `email` permet d'autoriser le même email dans différents tenants tout en évitant les doublons dans un même tenant.

### accounts

Contiendra les comptes financiers.

Champs envisagés :

- id
- tenant_id
- name
- balance
- currency
- created_at
- updated_at

### categories

Contiendra les catégories financières.

Champs envisagés :

- id
- tenant_id
- name
- type
- created_at
- updated_at

### transactions

Contiendra les opérations financières.

Champs envisagés :

- id
- tenant_id
- account_id
- category_id
- amount
- type
- description
- transaction_date
- created_at

Ces tables métier représentent la structure cible et ne signifient pas qu'elles sont déjà toutes implémentées.

## 5. Relations principales

- Un tenant possède plusieurs utilisateurs.
- Un tenant possède plusieurs comptes financiers.
- Un tenant possède plusieurs catégories.
- Un tenant possède plusieurs transactions.
- Un compte possède plusieurs transactions.
- Une catégorie peut être associée à plusieurs transactions.

## 6. Identifiants

Les entités principales utilisent des UUID.

Exemple :

```java
private UUID id;
```

Les UUID permettent de générer des identifiants uniques sans dépendre d'une séquence numérique globale.

## 7. Accès aux données

L'application utilise Spring Data JPA.

Les repositories sont responsables des opérations de persistance.

Exemple :

```java
public interface UserRepository
        extends JpaRepository<User, UUID> {
}
```

Les recherches sensibles doivent prendre en compte le tenant.

Exemple de recherche :

```java
Optional<User> findByTenantIdAndEmail(
        UUID tenantId,
        String email
);
```

## 8. Intégrité des données

Les règles suivantes doivent être respectées :

- Utiliser des clés primaires.
- Définir les relations entre les tables.
- Utiliser des contraintes d'unicité.
- Valider les données avant leur enregistrement.
- Utiliser des transactions pour les opérations métier.
- Empêcher les références entre tenants différents.
- Éviter les suppressions qui compromettent l'intégrité financière.

## 9. Configuration

Les paramètres de connexion doivent être définis par environnement.

Exemple :

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

Les identifiants de connexion ne doivent jamais être écrits directement dans le code source.

## 10. Environnements

### Local

Base de données utilisée pendant le développement.

### Test

Base de données isolée pour les tests automatisés, notamment H2 lorsque configurée.

### Production

Base de données MySQL hébergée dans un environnement cloud, avec MySQL HeatWave comme cible envisagée.

## 11. Migrations

Les modifications de structure de la base de données doivent être versionnées.

Une solution de migration comme Flyway pourra être utilisée pour :

- Créer les tables.
- Modifier les colonnes.
- Ajouter les contraintes.
- Suivre les versions du schéma.
- Reproduire la structure entre les environnements.

## 12. Sauvegarde

En production, prévoir :

- Des sauvegardes régulières.
- Une politique de rétention.
- Des tests de restauration.
- Une protection des sauvegardes.
- Un contrôle des accès à la base de données.

## 13. Évolutions futures

La base de données devra accompagner les futurs modules :

- Comptes.
- Revenus.
- Dépenses.
- Budgets.
- Transactions.
- Statistiques.
- Abonnements SaaS.
- Gestion des paiements.

## 14. Principe fondamental

Toutes les données métier doivent être isolées par tenant.

Une requête ne doit jamais permettre à une entreprise de consulter ou modifier les données d'une autre entreprise.