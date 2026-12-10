je dois suprimer tous les conte


Parfait. On commence par le test de 

création d'un utilisateur dans son propre Tenant.
Étape 1 — Connexion
- Method : POST
- URL : http://localhost:8080/api/auth/login
- Body → raw → JSON :
[
  {
  "tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
  "email": "Souhaile@fintech.com",
  "password": "Password123!"
  }
]
Résultat attendu : HTTP 200 OK
La réponse doit contenir un accessToken.

{
"accessToken": "eyJhbGciOiJIUzI1NiJ9.eyJ0ZW5hbnRJZCI6IjAyZjhhNmJjLTcwMjYtNDkxYS04MDM2LWVhMWU0ODlmMDBkZiIsInN1YiI6ImU3M2JlNzIwLTJjMDQtNDMxNC1hMzg5LWY1MDM5NjFlNjRjMiIsImV4cCI6MTc5NTAyMzQ4NywiaWF0IjoxNzk1MDIyNTg3LCJlbWFpbCI6IlNvdWhhaWxlQGZpbnRlY2suY29tIn0.El6b-ubqWAyDnqsAv59MrObJSUlSqkruF-ExqnmSxQU",
"tokenType": "Bearer",
"expiresIn": 900
}

///////////////////////////////////////////////////////

Étape 2 — Créer un utilisateur dans son propre Tenant
- Method : POST
- URL :
  http://localhost:8080/api/tenants/02f8a6bc-7026-491a-8036-ea1e489f00df/users
  Authorization :
- Type : Bearer Token
- Token : ton accessToken obtenu à la connexion.
  Body → raw → JSON :
[
  {
  "name": "user1",
  "email": "user1@fintech.com",
  "password": "Bonjour123!"
  }
]
Résultat attendu :  🎉 HTTP 201 Created
[
{
"id": "cc4b04b9-e13b-4944-bb0c-6671cb8ebfd7",
"tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
"tenantName": "fintech",
"name": "user2",
"email": "user1@fintech.com",
"status": "ACTIVE",
"createdAt": "2026-11-18T14:32:44.0707705"
}
]

La réponse doit contenir notamment id, tenantId, name, email et status.

//////////////////////////////////////////
A TESTER
Étape 3 — Tester l'accès à un autre Tenant
tester la sécurité multi-tenant : empêcher un utilisateur de créer des comptes dans le Tenant d'une autre entreprise.
Dans Postman, conserve exactement le même Bearer Token.

Modifie uniquement l'URL :

http://localhost:8080/api/tenants/AUTRE_TENANT_ID/users

Remplace AUTRE_TENANT_ID par l'identifiant UUID d'un autre Tenant existant.

Garde le même Body :
[
{
"name": "Unauthorized User",
"email": "unauthorized@example.com",
"password": "Password123!"
}
]

Résultat attendu : HTTP 403 Forbidden
Pourquoi ? Ton JWT contient le tenantId de ton entreprise. Le contrôleur doit refuser toute tentative d'accès à un autre Tenant.

La protection fonctionne : ton utilisateur ne peut pas créer un compte dans un autre Tenant.

//////////////////////////////////////
Étape 4 — Tester la récupération des utilisateurs
Nous allons maintenant vérifier le GET.

Test A : consulter les utilisateurs de son propre Tenant

Dans Postman :
- Method : GET
- URL : http://localhost:8080/api/tenants/TON_TENANT_ID/users
- Authorization : Bearer Token
- Token : conserve le même token.
  Pas besoin de Body.
  Résultat attendu : 🎉 HTTP 200 OK

- [
  {
  "id": "0c4c2939-8afb-4543-861b-b9975d68975e",
  "tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
  "tenantName": "fintech",
  "name": "bia",
  "email": "bia@fintech.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-15T21:28:42.522947"
  },
  {
  "id": "e1623f85-4ec6-4ff5-8fff-055f6104a773",
  "tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
  "tenantName": "fintech",
  "name": "Leo",
  "email": "leo@fintech.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-18T03:10:12.152873"
  },
  {
  "id": "e73be720-2c04-4314-a389-f503961e64c2",
  "tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
  "tenantName": "fintech",
  "name": "Souhaile",
  "email": "Souhaile@fintech.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-17T23:07:48.508094"
  },
  {
  "id": "cc4b04b9-e13b-4944-bb0c-6671cb8ebfd7",
  "tenantId": "02f8a6bc-7026-491a-8036-ea1e489f00df",
  "tenantName": "fintech",
  "name": "user2",
  "email": "user1@fintech.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-18T14:32:44.070771"
  }
  ]

  La réponse doit être une liste JSON contenant les utilisateurs de ton Tenant, notamment John Doe.

////////////////////////////////////


Étape 5 — Tester le GET sur un autre Tenant
Conserve le même Bearer Token.

Modifie uniquement l'URL :
GET http://localhost:8080/api/tenants/AUTRE_TENANT_ID/users

Remplace AUTRE_TENANT_ID par l'identifiant d'un autre Tenant existant.
Résultat attendu : HTTP 403 Forbidden
Objectif : vérifier qu'un utilisateur ne peut pas consulter les utilisateurs d'une autre entreprise.

//////////////////////////////////////////////////////////
///////////////////////////////////////////////////////////
///////////////////////////////////////////////////////////

Vérification de cohérence
Les six fichiers sont maintenant rédigés. Voici les points importants que j'ai volontairement distingués :
Élément	État documenté
Inscription Tenant + OWNER	Terminé
Login + JWT	Terminé
Gestion Users	Terminée
Isolation Tenant pour POST et GET Users	Testée
25 tests Maven	BUILD SUCCESS
Rôles OWNER / ADMIN / USER	Présents
Permissions RBAC complètes	À développer
MySQL HeatWave	Base cible choisie, configuration à confirmer
Modules financiers	À développer

Une précision importante : les fichiers décrivent l'état connu du projet. Les noms exacts des propriétés de configuration, les champs complets des entités et le schéma SQL devront être comparés au code réel avant de considérer la documentation comme une spécification technique définitive.

Tu peux maintenant copier chaque bloc dans son fichier Markdown correspondant.

