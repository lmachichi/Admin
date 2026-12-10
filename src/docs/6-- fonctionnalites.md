# FINTECH SaaS — Documentation des fonctionnalités

## 1. Présentation

Ce document décrit les fonctionnalités de FINTECH SaaS, leur objectif, leur fonctionnement et leur état de développement.

FINTECH SaaS est une plateforme de gestion financière multi-tenant permettant à plusieurs entreprises ou utilisateurs de gérer leurs opérations financières dans un environnement sécurisé.

L'objectif est de développer progressivement une application SaaS complète, évolutive et sécurisée.

---

## 2. Informations du projet

| Élément | Description |
|---|---|
| Nom | FINTECH SaaS |
| Version actuelle | 0.1.0 |
| Backend | Java 25 |
| Framework | Spring Boot 4.1.1 |
| Base de données | MySQL |
| Architecture | Monolithe modulaire |
| Authentification | JWT |
| Gestion des mots de passe | BCrypt |
| Multi-tenancy | Base de données partagée |
| Frontend prévu | JavaScript Vanilla + Bootstrap |
| Application mobile prévue | Java + Android XML |

---

## 3. État des fonctionnalités

Les fonctionnalités sont organisées selon trois états :

- [x] Développée : fonctionnalité implémentée et validée.
- [ ] À développer : fonctionnalité prévue mais non terminée.
- [~] En cours : fonctionnalité actuellement en développement.

Une fonctionnalité ne doit être considérée comme terminée qu'après validation de son fonctionnement et de ses tests.

---

# 4. Module 1 — Gestion des tenants

## 4.1. Présentation

Le module Tenants est responsable de la gestion des entreprises clientes de la plateforme.

Chaque entreprise possède un espace logique indépendant.

## 4.2. Fonctionnalités

- [ ] Création d'une entreprise.
- [ ] Consultation des informations d'une entreprise.
- [ ] Modification des informations.
- [ ] Activation et désactivation d'un tenant.
- [ ] Gestion du statut d'un tenant.
- [ ] Association des utilisateurs à un tenant.

## 4.3. Règles métier

- Chaque tenant possède un UUID unique.
- Un utilisateur appartient à un tenant.
- Les données métier doivent être associées à un tenant.
- Un tenant ne peut pas accéder aux données d'un autre tenant.

## 4.4. Critères de validation

- Création correcte d'un tenant.
- Génération d'un identifiant unique.
- Association correcte des utilisateurs.
- Vérification de l'isolation des données.

---

# 5. Module 2 — Gestion des utilisateurs (Users)

## 5.1. Présentation

Le module Users permet de gérer les comptes utilisateurs de FINTECH SaaS.

Chaque utilisateur appartient à un tenant.

## 5.2. Fonctionnalités

- [x] Structure initiale de gestion des utilisateurs.
- [x] Entité User.
- [x] UserRepository.
- [x] UserService.
- [x] UserController.
- [x] DTO utilisateur.
- [x] Gestion du statut utilisateur.
- [x] Tests initiaux.
- [x] Validation de l'API avec Postman.
- [ ] Création complète d'un utilisateur.
- [ ] Modification d'un utilisateur.
- [ ] Suppression d'un utilisateur.
- [ ] Consultation d'un utilisateur.
- [ ] Liste des utilisateurs.
- [ ] Pagination des utilisateurs.
- [ ] Gestion des rôles.
- [ ] Gestion des permissions.

## 5.3. Informations utilisateur

| Champ | Description |
|---|---|
| id | Identifiant UUID |
| tenantId | Identifiant du tenant |
| email | Adresse email |
| password | Mot de passe haché |
| status | Statut du compte |
| createdAt | Date de création |
| updatedAt | Date de modification |

Les champs définitifs doivent correspondre à l'entité réellement implémentée.

## 5.4. Statuts utilisateur

| Statut | Description |
|---|---|
| ACTIVE | Compte actif |
| INACTIVE | Compte désactivé |
| PENDING | En attente d'activation |
| BLOCKED | Compte bloqué |

Les valeurs définitives doivent respecter l'énumération `UserStatus` du projet.

## 5.5. Règles métier

- Chaque utilisateur appartient à un tenant.
- L'email doit respecter un format valide.
- L'email doit être unique au sein d'un même tenant.
- Le mot de passe doit être haché avant son stockage.
- Les informations sensibles ne doivent jamais être exposées.
- Un utilisateur désactivé ne doit pas pouvoir se connecter.

## 5.6. Critères de validation

- Création correcte d'un utilisateur.
- Vérification des doublons.
- Consultation des informations.
- Modification des données.
- Gestion correcte des statuts.
- Isolation entre tenants.
- Absence du mot de passe dans les réponses API.

---

# 6. Module 3 — Authentification (Auth)

## 6.1. Présentation

Le module Auth permet aux utilisateurs de s'authentifier sur la plateforme.

L'authentification utilise JWT pour sécuriser les communications entre le client et le backend.

## 6.2. Fonctionnalités

- [x] Endpoint Login.
- [x] Validation des identifiants.
- [x] Vérification du mot de passe.
- [x] Génération du JWT.
- [x] Retour du token d'accès.
- [x] Premiers tests d'authentification.
- [ ] Vérification complète des statuts utilisateur.
- [ ] Gestion de l'expiration du token.
- [ ] Rafraîchissement du token (Refresh Token).
- [ ] Déconnexion.
- [ ] Réinitialisation du mot de passe.
- [ ] Vérification de l'adresse email.
- [ ] Authentification à deux facteurs (2FA).

## 6.3. Endpoint principal

### POST /api/auth/login

Exemple de requête :

```json
{
  "tenantId": "UUID_DU_TENANT",
  "email": "user@example.com",
  "password": "password123"
}
```

Exemple de réponse :

```json
{
  "accessToken": "JWT_TOKEN"
}
```

## 6.4. Règles métier

- Les identifiants doivent être valides.
- L'utilisateur doit exister.
- L'utilisateur doit appartenir au tenant indiqué.
- Le compte doit être autorisé à se connecter.
- Le mot de passe doit être vérifié avec BCrypt.
- Le JWT doit avoir une durée de validité définie.

## 6.5. Critères de validation

- Connexion avec des identifiants valides.
- Refus d'un mot de passe incorrect.
- Refus d'un utilisateur inexistant.
- Refus d'un tenant incorrect.
- Refus d'un utilisateur désactivé.
- Vérification du JWT.
- Gestion des tokens expirés.

---

# 7. Module 4 — Sécurité (Security)

## 7.1. Présentation

Le module Security protège les ressources et les données de FINTECH SaaS.

Il garantit que seuls les utilisateurs autorisés peuvent accéder aux fonctionnalités de la plateforme.

## 7.2. Fonctionnalités

- [ ] Configuration complète de Spring Security.
- [ ] Filtrage des requêtes JWT.
- [ ] Protection des endpoints REST.
- [ ] Gestion des rôles.
- [ ] Gestion des permissions.
- [ ] Isolation des tenants.
- [ ] Gestion centralisée des erreurs de sécurité.
- [ ] Limitation des tentatives de connexion.
- [ ] Journalisation des événements de sécurité.
- [ ] Protection contre les accès non autorisés.

## 7.3. Règles métier

- Les endpoints publics doivent être explicitement définis.
- Les endpoints protégés nécessitent un JWT valide.
- Les utilisateurs ne peuvent accéder qu'aux ressources autorisées.
- Le tenant doit être déterminé à partir du contexte authentifié.
- Les contrôles d'autorisation doivent être effectués côté serveur.

## 7.4. Codes HTTP

| Code | Description |
|---|---|
| 200 | Requête réussie |
| 201 | Ressource créée |
| 400 | Requête invalide |
| 401 | Non authentifié |
| 403 | Accès interdit |
| 404 | Ressource introuvable |
| 409 | Conflit |
| 500 | Erreur serveur |

## 7.5. Critères de validation

- Refus des requêtes sans authentification.
- Refus des JWT invalides.
- Refus des JWT expirés.
- Refus des accès non autorisés.
- Vérification de l'isolation des tenants.
- Protection des informations sensibles.

---

# 8. Module 5 — Comptes financiers (Accounts)

## 8.1. Présentation

Le module Accounts permettra aux utilisateurs de gérer leurs comptes financiers.

Un utilisateur pourra organiser ses finances en fonction de ses différents comptes.

## 8.2. Fonctionnalités

- [ ] Création d'un compte financier.
- [ ] Consultation d'un compte.
- [ ] Modification d'un compte.
- [ ] Suppression ou archivage d'un compte.
- [ ] Liste des comptes.
- [ ] Consultation du solde.
- [ ] Gestion des devises.
- [ ] Historique des mouvements.
- [ ] Association des comptes aux transactions.

## 8.3. Informations principales

| Champ | Description |
|---|---|
| id | Identifiant UUID |
| tenantId | Tenant propriétaire |
| name | Nom du compte |
| balance | Solde |
| currency | Devise |
| createdAt | Date de création |
| updatedAt | Date de modification |

## 8.4. Règles métier

- Chaque compte appartient à un tenant.
- Un compte possède une devise.
- Le solde doit être cohérent avec les mouvements financiers.
- Les opérations doivent respecter les règles de précision monétaire.
- Les opérations financières doivent être traçables.

## 8.5. Critères de validation

- Création d'un compte.
- Consultation du solde.
- Modification des informations.
- Isolation entre tenants.
- Cohérence des mouvements financiers.

---

# 9. Module 6 — Revenus (Income)

## 9.1. Présentation

Le module Income permettra d'enregistrer et de suivre les revenus des utilisateurs.

## 9.2. Fonctionnalités

- [ ] Ajouter un revenu.
- [ ] Modifier un revenu.
- [ ] Supprimer ou annuler un revenu.
- [ ] Consulter un revenu.
- [ ] Lister les revenus.
- [ ] Filtrer par date.
- [ ] Filtrer par catégorie.
- [ ] Calculer le total des revenus.
- [ ] Associer un revenu à un compte financier.

## 9.3. Informations principales

- Identifiant.
- Tenant.
- Compte financier.
- Catégorie.
- Montant.
- Description.
- Date de réception.
- Date de création.

## 9.4. Règles métier

- Le montant doit être positif.
- Le revenu doit appartenir au tenant concerné.
- La catégorie doit être de type REVENU.
- Le compte financier doit être accessible à l'utilisateur.
- Les montants doivent utiliser un type numérique adapté à la précision monétaire.

## 9.5. Critères de validation

- Enregistrement correct d'un revenu.
- Vérification du montant.
- Vérification de la catégorie.
- Mise à jour des soldes.
- Vérification de l'isolation des tenants.

---

# 10. Module 7 — Dépenses (Expenses)

## 10.1. Présentation

Le module Expenses permettra de suivre les dépenses et les sorties d'argent.

## 10.2. Fonctionnalités

- [ ] Ajouter une dépense.
- [ ] Modifier une dépense.
- [ ] Supprimer ou annuler une dépense.
- [ ] Consulter une dépense.
- [ ] Lister les dépenses.
- [ ] Filtrer par date.
- [ ] Filtrer par catégorie.
- [ ] Calculer le total des dépenses.
- [ ] Associer une dépense à un compte financier.

## 10.3. Informations principales

- Identifiant.
- Tenant.
- Compte financier.
- Catégorie.
- Montant.
- Description.
- Date de dépense.
- Date de création.

## 10.4. Règles métier

- Le montant doit être positif.
- La dépense doit appartenir au tenant concerné.
- La catégorie doit être de type DEPENSE.
- Le compte financier doit être accessible.
- Les mouvements financiers doivent être cohérents.
- Les opérations doivent être traçables.

## 10.5. Critères de validation

- Enregistrement correct d'une dépense.
- Modification d'une dépense.
- Vérification du montant.
- Vérification de la catégorie.
- Mise à jour des soldes.
- Vérification de l'isolation des tenants.

---

# 11. Module 8 — Transactions (Transactions)

## 11.1. Présentation

Le module Transactions permettra de centraliser les opérations financières.

Il représentera les mouvements d'argent associés aux comptes des utilisateurs.

## 11.2. Fonctionnalités

- [ ] Enregistrer une transaction.
- [ ] Consulter une transaction.
- [ ] Modifier une transaction.
- [ ] Annuler une transaction.
- [ ] Lister les transactions.
- [ ] Filtrer les transactions.
- [ ] Historique financier.
- [ ] Transfert entre comptes.
- [ ] Recherche par période.
- [ ] Pagination.

## 11.3. Types de transactions

- INCOME : revenu.
- EXPENSE : dépense.
- TRANSFER : transfert entre comptes.

## 11.4. Règles métier

- Chaque transaction appartient à un tenant.
- Une transaction doit être associée aux comptes concernés.
- Les transferts doivent débiter un compte et créditer un autre.
- Les montants doivent être cohérents.
- Une transaction ne doit pas être modifiée sans respecter les règles de cohérence financière.

## 11.5. Critères de validation

- Création d'une transaction.
- Mise à jour des soldes.
- Vérification des montants.
- Vérification des comptes.
- Vérification de l'isolation des tenants.
- Cohérence des transferts.

---

# 12. Module 9 — Catégories (Categories)

## 12.1. Présentation

Le module Categories permettra d'organiser les revenus et les dépenses par catégories.

## 12.2. Fonctionnalités

- [ ] Créer une catégorie.
- [ ] Modifier une catégorie.
- [ ] Supprimer ou désactiver une catégorie.
- [ ] Consulter les catégories.
- [ ] Lister les catégories.
- [ ] Filtrer par type.
- [ ] Gérer les catégories personnalisées.
- [ ] Fournir des catégories prédéfinies.

## 12.3. Types de catégories

- REVENU.
- DEPENSE.

## 12.4. Règles métier

- Une catégorie appartient à un tenant ou est explicitement définie comme globale.
- Une catégorie possède un type.
- Une catégorie de revenu ne peut pas être utilisée pour une dépense.
- Une catégorie utilisée dans des transactions doit être protégée contre une suppression qui compromettrait l'historique.

## 12.5. Critères de validation

- Création d'une catégorie.
- Modification d'une catégorie.
- Vérification du type.
- Association correcte aux transactions.
- Isolation entre tenants.

---

# 13. Module 10 — Budgets (Budgets)

## 13.1. Présentation

Le module Budgets permettra aux utilisateurs de définir des limites de dépenses pour une période donnée.

## 13.2. Fonctionnalités

- [ ] Créer un budget.
- [ ] Modifier un budget.
- [ ] Supprimer ou archiver un budget.
- [ ] Définir un montant limite.
- [ ] Associer un budget à une catégorie.
- [ ] Suivre les dépenses.
- [ ] Calculer le montant restant.
- [ ] Détecter les dépassements.
- [ ] Afficher la progression du budget.

## 13.3. Règles métier

- Un budget appartient à un tenant.
- Un budget possède une période.
- Le montant limite doit être positif.
- Les dépenses doivent être correctement associées.
- Le dépassement doit être calculé automatiquement.

## 13.4. Critères de validation

- Création d'un budget.
- Calcul des dépenses.
- Calcul du montant restant.
- Détection des dépassements.
- Vérification de la période.

---

# 14. Module 11 — Tableau de bord (Dashboard)

## 14.1. Présentation

Le module Dashboard fournira une vue générale de la situation financière.

Il permettra aux utilisateurs de visualiser rapidement leurs indicateurs financiers.

## 14.2. Fonctionnalités

- [ ] Afficher le solde total.
- [ ] Afficher le total des revenus.
- [ ] Afficher le total des dépenses.
- [ ] Calculer le solde net.
- [ ] Afficher les dernières transactions.
- [ ] Graphique des revenus.
- [ ] Graphique des dépenses.
- [ ] Comparaison entre périodes.
- [ ] Répartition par catégorie.
- [ ] Filtres par date.

## 14.3. Indicateurs principaux

| Indicateur | Description |
|---|---|
| Total Income | Total des revenus |
| Total Expenses | Total des dépenses |
| Net Balance | Revenus moins dépenses |
| Total Accounts | Nombre de comptes |
| Recent Transactions | Transactions récentes |
| Budget Usage | Utilisation des budgets |

## 14.4. Critères de validation

- Exactitude des calculs.
- Cohérence des données affichées.
- Filtrage par période.
- Isolation des données par tenant.
- Mise à jour des indicateurs après une transaction.

---

# 15. Module 12 — Rapports financiers (Reports)

## 15.1. Présentation

Le module Reports permettra de produire des rapports financiers à partir des transactions enregistrées.

## 15.2. Fonctionnalités

- [ ] Rapport mensuel.
- [ ] Rapport annuel.
- [ ] Rapport des revenus.
- [ ] Rapport des dépenses.
- [ ] Rapport par catégorie.
- [ ] Comparaison entre périodes.
- [ ] Export PDF.
- [ ] Export Excel.
- [ ] Export CSV.

## 15.3. Critères de validation

- Exactitude des données.
- Respect des filtres.
- Cohérence des totaux.
- Respect de l'isolation des tenants.
- Génération correcte des fichiers.

---

# 16. Module 13 — Abonnements SaaS (Subscriptions)

## 16.1. Présentation

Le module Subscriptions permettra de gérer les abonnements des entreprises à FINTECH SaaS.

Le modèle économique reposera sur une offre gratuite et des offres payantes.

## 16.2. Fonctionnalités

- [ ] Création d'un plan gratuit.
- [ ] Création de plans premium.
- [ ] Gestion des abonnements.
- [ ] Changement de formule.
- [ ] Renouvellement.
- [ ] Annulation.
- [ ] Gestion des dates d'expiration.
- [ ] Historique des abonnements.
- [ ] Limitation des fonctionnalités selon le plan.

## 16.3. Exemples de formules

### Free

- Accès aux fonctionnalités de base.
- Nombre limité d'utilisateurs.
- Fonctionnalités financières essentielles.

### Premium

- Fonctionnalités avancées.
- Plus d'utilisateurs.
- Rapports avancés.
- Statistiques supplémentaires.

Les limites et tarifs seront définis ultérieurement.

## 16.4. Critères de validation

- Attribution correcte d'un plan.
- Gestion des dates.
- Vérification des droits associés au plan.
- Gestion des renouvellements.
- Protection des fonctionnalités premium.

---

# 17. Module 14 — Paiements (Payments)

## 17.1. Présentation

Le module Payments permettra de gérer les paiements liés aux abonnements SaaS.

## 17.2. Fonctionnalités

- [ ] Intégration d'un fournisseur de paiement.
- [ ] Création d'un paiement.
- [ ] Confirmation d'un paiement.
- [ ] Gestion des paiements échoués.
- [ ] Historique des paiements.
- [ ] Gestion des remboursements.
- [ ] Webhooks de paiement.
- [ ] Gestion des factures.

## 17.3. Règles métier

- Un paiement doit être associé à un abonnement.
- Les informations sensibles de paiement doivent être protégées.
- Les notifications du fournisseur doivent être vérifiées.
- Les paiements ne doivent pas être validés uniquement à partir du frontend.
- Les opérations doivent être traçables.

---

# 18. Module 15 — Application Web

## 18.1. Présentation

L'application Web permettra aux utilisateurs d'accéder à FINTECH SaaS depuis un navigateur.

## 18.2. Technologies prévues

- HTML5.
- CSS3.
- JavaScript Vanilla.
- Bootstrap.

## 18.3. Fonctionnalités

- [ ] Page de connexion.
- [ ] Gestion des utilisateurs.
- [ ] Dashboard.
- [ ] Gestion des comptes.
- [ ] Gestion des revenus.
- [ ] Gestion des dépenses.
- [ ] Gestion des transactions.
- [ ] Gestion des budgets.
- [ ] Rapports financiers.
- [ ] Gestion du profil.

---

# 19. Module 16 — Application Android

## 19.1. Présentation

L'application Android permettra aux utilisateurs de gérer leurs finances depuis un appareil mobile.

## 19.2. Technologies prévues

- Java.
- XML.
- Android SDK.
- API REST de FINTECH SaaS.

## 19.3. Fonctionnalités

- [ ] Connexion.
- [ ] Dashboard mobile.
- [ ] Consultation des comptes.
- [ ] Ajout de revenus.
- [ ] Ajout de dépenses.
- [ ] Historique des transactions.
- [ ] Gestion des catégories.
- [ ] Consultation des rapports.
- [ ] Gestion du profil.

---

# 20. Exigences transversales

Ces exigences concernent l'ensemble des modules.

## 20.1. Sécurité

- Protection des mots de passe.
- Authentification JWT.
- Autorisation des utilisateurs.
- Isolation des tenants.
- Protection des endpoints.
- HTTPS en production.
- Gestion sécurisée des secrets.

## 20.2. Qualité du code

- Séparation des responsabilités.
- Code lisible et maintenable.
- Validation des données.
- Gestion centralisée des exceptions.
- Tests automatisés.
- Documentation technique.

## 20.3. Performance

- Pagination des listes.
- Optimisation des requêtes SQL.
- Indexation des colonnes pertinentes.
- Réduction des requêtes inutiles.
- Gestion efficace des transactions.

## 20.4. Fiabilité financière

- Utilisation de `BigDecimal` pour les montants.
- Gestion des devises.
- Cohérence des soldes.
- Traçabilité des opérations.
- Protection contre les doubles paiements et doubles traitements.
- Gestion transactionnelle des opérations financières.

---

# 21. Règle de validation d'une fonctionnalité

Une fonctionnalité ne sera considérée comme terminée que lorsqu'elle aura satisfait les critères suivants :

| Étape | Description |
|---|---|
| 1 | Domain : entités et règles métier |
| 2 | Repository : accès aux données |
| 3 | Service : logique applicative |
| 4 | Controller : endpoints REST |
| 5 | DTO : validation des entrées et réponses |
| 6 | Tests : tests unitaires et intégration |
| 7 | Postman : validation HTTP |
| 8 | Sécurité : vérification des autorisations et tenants |
| 9 | Documentation : mise à jour des fichiers Markdown |

L'interface Web ou Android sera ajoutée lorsque le périmètre de la fonctionnalité nécessitera cette interface.

---

# 22. Ordre de développement recommandé

Le développement sera organisé progressivement.

| Ordre | Module | Priorité |
|---|---|---|
| 1 | Tenants | Fondamental |
| 2 | Users | Fondamental |
| 3 | Auth | Fondamental |
| 4 | Security | Critique |
| 5 | Categories | Élevée |
| 6 | Accounts | Élevée |
| 7 | Income | Élevée |
| 8 | Expenses | Élevée |
| 9 | Transactions | Élevée |
| 10 | Dashboard | Moyenne |
| 11 | Budgets | Moyenne |
| 12 | Reports | Moyenne |
| 13 | Subscriptions | Moyenne |
| 14 | Payments | Moyenne |
| 15 | Application Web | Progressive |
| 16 | Application Android | Progressive |

Cet ordre constitue une feuille de route. Les dépendances entre les modules devront être respectées pendant l'implémentation.

---

# 23. Historique des versions

| Version | Description | Statut |
|---|---|---|
| 0.1.0 | Fondations, utilisateurs et authentification | En développement |
| 0.2.0 | Sécurité et isolation des tenants | Prévue |
| 0.3.0 | Comptes et catégories | Prévue |
| 0.4.0 | Revenus et dépenses | Prévue |
| 0.5.0 | Transactions | Prévue |
| 0.6.0 | Dashboard | Prévue |
| 0.7.0 | Budgets et rapports | Prévue |
| 0.8.0 | Abonnements SaaS | Prévue |
| 0.9.0 | Application Web | Prévue |
| 1.0.0 | Première version complète | Prévue |

---

# 24. Principes fondamentaux du projet

FINTECH SaaS sera développé selon les principes suivants :

1. Une fonctionnalité complète à la fois.
2. Comprendre le code avant de passer à la fonctionnalité suivante.
3. Tester chaque fonctionnalité avant de continuer.
4. Garantir l'isolation des données entre tenants.
5. Maintenir une architecture cohérente.
6. Documenter chaque évolution.
7. Ne pas développer de fonctionnalités inutiles avant de stabiliser les fondations.

**Objectif final :** construire une plateforme SaaS financière complète, sécurisée, évolutive et maintenable.