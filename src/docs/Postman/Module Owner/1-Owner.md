Créer un nouveau tenant et OWNER
================================
POST http://localhost:8080/api/tenants
{
"name": "Fintech Test",
"ownerName": "Owner Dev",
"ownerEmail": "owner.dev@example.com",
"ownerPassword": "OwnerDev123!"
}
Résultat attendu : 201 Created
[
{
"tenantId": "9a7ea7be-85aa-4f0b-b427-855dac9d198a",
"tenantName": "Fintech Test",
"ownerId": "d7ffa31f-0770-4c1d-a7a6-2e90e08bfde4",
"ownerName": "Owner Dev",
"ownerEmail": "owner.dev@example.com",
"ownerStatus": "ACTIVE",
"ownerRole": "OWNER",
"ownerCreatedAt": "2026-11-19T20:24:39.9250918"
}
]

tester le login OWNER
=====================
POST http://localhost:8080/api/auth/login
{
"email": "owner.dev@example.com",
"password": "OwnerDev123!"
}
Résultat attendu : 200 ok
[
{
"accessToken": "eyJhbGciOiJIUzI1NiJ9.eyJ0ZW5hbnRJZCI6IjlhN2VhN2JlLTg1YWEtNGYwYi1iNDI3LTg1NWRhYzlkMTk4YSIsInN1YiI6ImQ3ZmZhMzFmLTA3NzAtNGMxZC1hN2E2LTJlOTBlMDhiZmRlNCIsInJvbGUiOiJPV05FUiIsImV4cCI6MTc5NTEzMTc2OCwiaWF0IjoxNzk1MTMwODY4LCJlbWFpbCI6Im93bmVyLmRldkBleGFtcGxlLmNvbSJ9.KMAS2VGsYxJvho2svKV12SMec6khdStzOVA7WkgJ8j0",
"tokenType": "Bearer",
"expiresIn": 900
}
]

Le login OWNER fonctionne. Nous avons donc validé :
- Création du tenant : 201 Created.
- Création du compte OWNER : confirmée.
- Authentification OWNER : 200 OK.
- Génération du JWT : confirmée.
