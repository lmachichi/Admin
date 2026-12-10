
# Finetech — Base de données

## 1. Présentation

La base de données de Finetech stocke les informations nécessaires au fonctionnement de la plateforme SaaS.

Le modèle de données doit prendre en charge plusieurs entreprises clientes (Tenants) et leurs utilisateurs.

La base de données cible choisie pour le projet est :

**MySQL HeatWave.**

L'accès aux données est réalisé avec Spring Data JPA et Hibernate.

## 2. Technologies

| Technologie | Utilisation |
|---|---|
| MySQL HeatWave | Base de données cible |
| MySQL | Système de gestion relationnelle |
| Spring Data JPA | Accès aux données |
| Hibernate | ORM |
| Java | Modélisation des entités |

## 3. Architecture multi-tenant

Finetech utilise une approche multi-tenant.

Le principe retenu est de partager la base de données et de rattacher les données métier à un Tenant.

Chaque entreprise possède un identifiant UUID unique.

Les utilisateurs sont associés à leur Tenant.

Relation logique :

```text
TENANT
  |
  | 1
  |
  | N
  |
USER
```

Les données métier qui seront ajoutées dans les futurs modules devront également être associées à un Tenant.

Exemples futurs :

```text
TENANT
  |
  +---- USER
  |
  +---- ACCOUNT
  |
  +---- TRANSACTION
  |
  +---- CATEGORY
```

Ce schéma représente une orientation fonctionnelle future et ne signifie pas que toutes ces tables existent déjà.

## 4. Entité Tenant

L'entité Tenant représente une entreprise cliente de Finetech.

Elle possède un identifiant UUID.

Elle est créée lors de l'inscription d'une entreprise.

Lors de cette inscription, un premier utilisateur est également créé avec le rôle OWNER.

Les champs exacts de l'entité doivent rester alignés sur le code source réel.

## 5. Entité User

L'entité User représente un utilisateur de la plateforme.

Les informations métier connues comprennent :

- Identifiant UUID.
- Tenant associé.
- Nom.
- Email.
- Mot de passe haché.
- Rôle.
- Statut.
- Date de création.

### Rôles

```text
OWNER
ADMIN
USER
```

### Statuts

```text
ACTIVE
INACTIVE
BLOCKED
```

Le mot de passe est haché avec BCrypt avant son enregistrement.

## 6. Relations entre les entités

La relation principale est :

```text
Tenant 1 -------- N User
```

Un Tenant peut posséder plusieurs utilisateurs.

Un utilisateur appartient à un Tenant.

Cette relation doit être représentée dans le modèle JPA et protégée par une contrainte de clé étrangère en base de données.

## 7. Identifiants UUID

Le projet utilise des UUID pour identifier les entités principales.

Avantages :

- Identifiants uniques.
- Adaptés aux applications distribuées.
- Moins prévisibles que des identifiants numériques séquentiels.
- Faciles à générer côté application.

Un UUID ne constitue toutefois pas un mécanisme d'autorisation : chaque accès doit être contrôlé.

## 8. Sécurité des données

Les règles suivantes doivent être respectées :

1. Les mots de passe ne sont jamais stockés en clair.
2. Les hashes BCrypt ne sont jamais retournés par l'API.
3. Les données métier doivent être associées au bon Tenant.
4. Les requêtes doivent être limitées au Tenant autorisé.
5. Les informations sensibles ne doivent pas être écrites dans les logs.
6. Les contraintes relationnelles doivent protéger l'intégrité des données.

## 9. Accès aux données

Les opérations de persistance doivent être réalisées à travers les repositories.

Le Service utilise les repositories pour :

- Rechercher un Tenant.
- Rechercher un utilisateur.
- Enregistrer un utilisateur.
- Récupérer les utilisateurs d'un Tenant.

Les Controllers ne doivent pas contenir directement les requêtes SQL ou la logique de persistance.

## 10. Configuration

La connexion à la base de données doit être configurée avec des variables d'environnement.

Exemples de variables possibles :

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

Les noms exacts doivent correspondre aux placeholders utilisés dans les fichiers de configuration Spring Boot.

Aucun mot de passe réel ne doit être commité dans Git.

## 11. Environnements

Le projet prévoit une séparation entre les environnements :

- Local : développement sur la machine.
- Test : exécution des tests automatisés.
- Production : déploiement dans l'environnement cloud.

Les paramètres de connexion doivent être spécifiques à chaque environnement.

La configuration de production ne doit pas réutiliser automatiquement les identifiants de développement.

## 12. Transactions

Les opérations métier qui modifient plusieurs données liées doivent être exécutées dans une transaction lorsque cela est nécessaire.

Exemple :

Lors de l'inscription d'un Tenant :

1. Création du Tenant.
2. Création de son premier utilisateur OWNER.

Ces opérations doivent être cohérentes : une inscription ne doit pas laisser un Tenant incomplet si la création du propriétaire échoue.

## 13. Évolutions futures

Les éléments suivants restent à définir ou à implémenter selon les besoins :

- Migrations de schéma avec Flyway ou Liquibase.
- Index sur les colonnes fréquemment recherchées.
- Contraintes d'unicité des emails dans le périmètre du Tenant.
- Stratégie de sauvegarde.
- Restauration des données.
- Politique de rétention.
- Audit des modifications.
- Optimisation des requêtes.
- Pagination.
- Stratégie d'archivage.
- Tests d'intégration avec une vraie base de données.

## 14. Règle fondamentale

Toute nouvelle table contenant des données propres à une entreprise doit être conçue avec une stratégie d'isolation par Tenant.

Il ne suffit pas de cacher les données dans l'interface : les requêtes backend doivent elles-mêmes garantir l'isolation.
