USER tente de consulter la liste des utilisateurs
=================================================
GET http://localhost:8080/api/tenants/{tenantId}/users
9a7ea7be-85aa-4f0b-b427-855dac9d198a
Authorization : Bearer Token → JWT du compte USER (user.test@example.com).

Résultat attendu : 403 Forbidden.

Pourquoi ? Notre Controller autorise uniquement OWNER et ADMIN à consulter cette liste.

...........................................................

USER tente de créer un utilisateur
==================================
POST http://localhost:8080/api/tenants/{tenantId}/users
9a7ea7be-85aa-4f0b-b427-855dac9d198a
{
"name": "User Test 2",
"email": "user.test2@example.com",
"password": "UserTest123!",
"role": "USER"
}
Résultat attendu : 403 Forbidden.

Pourquoi ? Un USER ne possède aucune permission pour créer d'autres comptes.


