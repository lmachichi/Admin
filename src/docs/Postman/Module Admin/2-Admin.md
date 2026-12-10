tester le login ADMIN
=====================
POST http://localhost:8080/api/auth/login
{
"email": "admin.test@example.com",
"password": "AdminTest123!"
}
Résultat attendu : 200 OK avec un nouveau JWT
[
{
"accessToken": "eyJhbGciOiJIUzI1NiJ9.eyJ0ZW5hbnRJZCI6IjlhN2VhN2JlLTg1YWEtNGYwYi1iNDI3LTg1NWRhYzlkMTk4YSIsInN1YiI6IjI0Y2M0Yzk0LTVkMzctNDdlZi1hODdiLTY4OGUzMTQ1ZjIwNyIsInJvbGUiOiJBRE1JTiIsImV4cCI6MTc5NTEzMjQwNiwiaWF0IjoxNzk1MTMxNTA2LCJlbWFpbCI6ImFkbWluLnRlc3RAZXhhbXBsZS5jb20ifQ.js-c61utVQoZHfUVW2loAW3M1ZiwvDOhjFyS89OGL24",
"tokenType": "Bearer",
"expiresIn": 900
}
]

Le login ADMIN fonctionne maintenant correctement.

Nous avons validé toute cette chaîne :
1. OWNER créé avec le tenant : 201.
2. Login OWNER : 200.
3. OWNER crée ADMIN : 201.
4. Login ADMIN : 200.

tester les permissions ADMIN
============================
Nous allons vérifier qu'un ADMIN peut créer un utilisateur USER, mais pas un autre ADMIN ni un OWNER.

Test 1 — ADMIN crée un USER

- POST : http://localhost:8080/api/tenants/{tenantId}/users
- 9a7ea7be-85aa-4f0b-b427-855dac9d198a
- Authorization : Bearer Token → JWT ADMIN
-
- Body → raw → JSON :
- {
  "name": "User Test",
  "email": "user.test@example.com",
  "password": "UserTest123!",
  "role": "USER"
  }
- Résultat attendu : 201 Created
- [
  {
  "id": "358e7fb6-e8d6-45df-8569-649799159148",
  "tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
  "tenantName": "Fintech Test",
  "name": "User Test",
  "email": "user.test@example.com",
  "status": "ACTIVE",
  "createdAt": "2026-11-19T20:45:42.5121055"
  }
  ]
  Le rôle ADMIN peut bien créer un utilisateur USER.

ADMIN tente de créer un autre ADMIN
===================================
Garde le même JWT ADMIN et la même URL.
{
"name": "Admin Test 2",
"email": "admin.test2@example.com",
"password": "AdminTest123!",
"role": "ADMIN"
}
Résultat attendu : 403 Forbidden.

Pourquoi ? Parce que notre règle RBAC autorise un ADMIN à créer uniquement des utilisateurs USER.

...........................................
ADMIN tente de créer un OWNER
Garde le même JWT ADMIN et la même URL
{
"name": "Owner Test 2",
"email": "owner.test2@example.com",
"password": "OwnerTest123!",
"role": "OWNER"
}
Résultat attendu : 403 Forbidden
..............................................
La protection fonctionne : un ADMIN ne peut pas créer un compte OWNER.
Bilan des tests effectués
Action	Résultat	Attendu	Statut
OWNER crée ADMIN	201	201	OK
ADMIN crée USER	201	201	OK
ADMIN crée ADMIN	403	403	OK
ADMIN crée OWNER	403	403	OK

Test 4 — ADMIN consulte la liste des utilisateurs
=================================================
GET http://localhost:8080/api/tenants/{tenantId}/users
9a7ea7be-85aa-4f0b-b427-855dac9d198a
Résultat attendu : 200 OK avec la liste des utilisateurs du tenant
[
{
"id": "24cc4c94-5d37-47ef-a87b-688e3145f207",
"tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
"tenantName": "Fintech Test",
"name": "Admin Test",
"email": "admin.test@example.com",
"status": "ACTIVE",
"createdAt": "2026-11-19T20:35:14"
},
{
"id": "358e7fb6-e8d6-45df-8569-649799159148",
"tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
"tenantName": "Fintech Test",
"name": "User Test",
"email": "user.test@example.com",
"status": "ACTIVE",
"createdAt": "2026-11-19T20:45:42"
},
{
"id": "4c7568cf-6c17-4adf-8eb7-bf6bbb68c5bb",
"tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
"tenantName": "Fintech Test",
"name": "Admin Test 2",
"email": "admin.test2@example.com",
"status": "ACTIVE",
"createdAt": "2026-11-19T23:58:46"
},
{
"id": "d7ffa31f-0770-4c1d-a7a6-2e90e08bfde4",
"tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
"tenantName": "Fintech Test",
"name": "Owner Dev",
"email": "owner.dev@example.com",
"status": "ACTIVE",
"createdAt": "2026-11-19T20:24:39"
}
]

Vérifier l'isolation entre tenants: vérifier qu'un utilisateur ne peut pas accéder aux données d'une autre entreprise
=====================================================================================================================
Garde le JWT ADMIN et modifie uniquement l'URL :
GET http://localhost:8080/api/tenants/00000000-0000-0000-0000-000000000001/users
Authorization : Bearer Token 

Résultat attendu : 403 Forbidden.

Pourquoi ? Notre Controller compare le tenantId de l'URL avec celui du JWT. Si les deux sont différents, l'accès est refusé.

.......................................................................
L'isolation entre tenants fonctionne : un ADMIN ne peut pas accéder aux utilisateurs d'une autre entreprise.
Bilan final — Tests RBAC
Tous les tests réussis
Test	Résultat	Attendu
Création tenant + OWNER	201	201
Login OWNER	200	200
OWNER crée ADMIN	201	201
Login ADMIN	200	200
ADMIN crée USER	201	201
ADMIN crée ADMIN	403	403
ADMIN crée OWNER	403	403
ADMIN consulte les utilisateurs	200	200
USER consulte les utilisateurs	403	403
USER crée USER	403	403
ADMIN accède à un autre tenant	403	403

Conclusion
RBAC V1 validé
Nous avons validé trois niveaux de permissions :
- OWNER : peut créer des ADMIN et des USER.
- ADMIN : peut créer uniquement des USER et consulter la liste des utilisateurs.
- USER : ne peut ni créer des utilisateurs ni consulter leur liste.
  Nous avons également vérifié l'isolation entre tenants.
-
HHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHHH

Premier test : email déjà utilisé
- POST : http://localhost:8080/api/tenants
- Authorization : No Auth
- Body : un JSON valide, avec un email déjà enregistré dans ta base DEV.
  Attention : utilise uniquement un email de test, sans modifier les données de production.

Résultat attendu :
400 Bad Request
{
"message": "Cette adresse email est déjà utilisée."
}