



Le SUPER_ADMIN doit administrer la plateforme entière, tandis que les utilisateurs standards administrent leur propre entreprise.
=======================================================================
Nous devons donc séparer ces deux responsabilités.

3. Architecture que je recommande
   À terme, nous aurons deux espaces distincts :
   Administration des entreprises
   OWNER / ADMIN
- Gestion des utilisateurs de leur entreprise.
- Consultation des données de leur entreprise.
- Gestion des paramètres autorisés.

  Administration de la plateforme
  SUPER_ADMIN
- Gestion de tous les Tenants.
- Consultation des utilisateurs de la plateforme.
- Gestion des abonnements.
- Blocage et activation des entreprises.

==================================

module ADMIN avec tous ce foncionalite en details
=================================================

Prochaine fonctionnalité : administration globale
================================================

Flux complet de notre endpoint
==============================