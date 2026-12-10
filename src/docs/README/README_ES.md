[🇬🇧 English](../README.md) |
[🇫🇷 Français](../README_FR.md) |
[🇧🇷 Português](README_PT.md) |
[🇪🇸 Español](README_ES.md) |
[🇨🇳 中文](README_ZH.md) |
[🇷🇺 Русский](README_RU.md) |
[🇸🇦 العربية](README_AR.md)

# FINTECH SaaS

**Una plataforma SaaS de gestión financiera**

FINTECH SaaS es una plataforma de gestión financiera multi-tenant diseñada para ayudar a particulares y empresas a gestionar sus operaciones financieras mediante una aplicación segura y escalable.

El proyecto está desarrollado con Java y Spring Boot, siguiendo una arquitectura modular centrada en la seguridad, el mantenimiento y la escalabilidad.

---

## 1. Descripción del proyecto

FINTECH SaaS tiene como objetivo ofrecer una plataforma centralizada para gestionar las actividades financieras.

La plataforma está diseñada para permitir que varias empresas (tenants) utilicen el mismo sistema, manteniendo el aislamiento lógico de sus datos y sus cuentas de usuario.

### Objetivos principales

- Gestionar usuarios y autenticación.
- Gestionar cuentas financieras.
- Controlar ingresos y gastos.
- Organizar transacciones financieras.
- Supervisar el rendimiento financiero.
- Ofrecer paneles de control e informes financieros.
- Admitir un modelo de negocio SaaS mediante suscripciones.

---

## 2. Tecnologías

| Tecnología | Uso |
|---|---|
| Java 25 | Lenguaje de programación backend |
| Spring Boot 4.1.1 | Framework backend |
| Spring Data JPA | Persistencia de datos |
| Hibernate | Mapeo objeto-relacional (ORM) |
| MySQL | Base de datos relacional |
| Maven | Gestión de dependencias |
| Spring Security | Seguridad de la aplicación |
| JWT | Autenticación |
| BCrypt | Hash de contraseñas |
| JUnit 5 | Pruebas unitarias |
| Mockito | Pruebas con objetos simulados |
| Postman | Pruebas de API |
| Git | Control de versiones |

### Frontend (Planificado)

- HTML5
- CSS3
- JavaScript Vanilla
- Bootstrap

### Aplicación móvil (Planificada)

- Java
- Android XML

---

## 3. Arquitectura

La aplicación utiliza una arquitectura monolítica modular con separación de responsabilidades.

### Capas principales

```text
FINTECH
│
├── API
│   └── Controladores, DTO y endpoints REST
│
├── Application
│   └── Servicios y lógica de aplicación
│
├── Domain
│   └── Entidades y reglas de negocio
│
└── Infrastructure
    └── Repositorios y acceso a la base de datos
```

### Módulos principales

| Módulo | Responsabilidad |
|---|---|
| Auth | Autenticación de usuarios |
| Users | Gestión de usuarios |
| Tenants | Gestión de empresas |
| Security | Autenticación y autorización |
| Accounts | Gestión de cuentas financieras |
| Transactions | Transacciones financieras |
| Categories | Categorías de ingresos y gastos |
| Budgets | Gestión de presupuestos |
| Dashboard | Resumen financiero |

---

## 4. Estructura del proyecto

```text
FINTECH/
│
├── docs/
│   ├── architecture.md
│   ├── authentication.md
│   ├── users.md
│   ├── security.md
│   └── database.md
│
├── src/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
├── README_FR.md
├── README_PT.md
├── README_ES.md
├── README_ZH.md
├── README_RU.md
└── README_AR.md
```

---

## 5. Funcionalidades

### Funcionalidades desarrolladas

- [x] Estructura inicial de gestión de usuarios.
- [x] Autenticación de usuarios (Login).
- [x] Generación de tokens JWT.
- [x] DTO de usuario.
- [x] User Service.
- [x] User Repository.
- [x] User Controller.
- [x] Primeras pruebas automatizadas.
- [x] Pruebas de API con Postman.

### En desarrollo / planificadas

- [ ] Configuración completa de seguridad.
- [ ] Aislamiento completo entre tenants.
- [ ] Gestión de roles y permisos.
- [ ] Recuperación de contraseñas.
- [ ] Verificación de correo electrónico.
- [ ] Cuentas financieras.
- [ ] Gestión de ingresos.
- [ ] Gestión de gastos.
- [ ] Transacciones financieras.
- [ ] Categorías.
- [ ] Presupuestos.
- [ ] Panel de control.
- [ ] Informes financieros.
- [ ] Gestión de suscripciones SaaS.
- [ ] Aplicación Web.
- [ ] Aplicación Android.

---

## 6. Arquitectura Multi-Tenant

FINTECH SaaS utiliza una arquitectura con una base de datos compartida.

Cada empresa tiene un identificador único denominado `tenant_id`.

Los datos de negocio están asociados a su tenant correspondiente.

Esta arquitectura permite que varias empresas utilicen la misma aplicación manteniendo el aislamiento lógico de sus datos.

### Principios principales

- Cada tenant tiene sus propios usuarios.
- Cada tenant accede únicamente a los datos para los que está autorizado.
- Las consultas a la base de datos deben respetar los límites de cada tenant.
- El aislamiento de tenants se aplica en el backend.

---

## 7. Autenticación y seguridad

El sistema de autenticación utiliza JSON Web Tokens (JWT).

### Flujo de autenticación

```text
Cliente
  |
  v
POST /api/auth/login
  |
  v
Validación de credenciales
  |
  v
Generación del JWT
  |
  v
Devolución del token de acceso
  |
  v
Acceso a recursos protegidos
```

### Principios de seguridad

- Hash de contraseñas con BCrypt.
- Autenticación basada en JWT.
- Endpoints REST protegidos.
- Aislamiento de datos por tenant.
- Variables de entorno para configuraciones sensibles.
- HTTPS en producción.

---

## 8. Base de datos

El proyecto utiliza MySQL como sistema de gestión de bases de datos relacionales.

MySQL HeatWave es el entorno de base de datos en la nube previsto.

### Entidades principales

- Tenant
- User
- Account
- Category
- Transaction

La arquitectura de la base de datos evolucionará a medida que se implementen nuevos módulos financieros.

---

## 9. Instalación y ejecución

### Requisitos previos

- Java JDK 25.
- Maven Wrapper.
- MySQL.
- IntelliJ IDEA (recomendado).
- Postman (para probar la API).

### Clonar el repositorio

```bash
git clone YOUR_REPOSITORY_URL
cd FINTECH
```

### Configurar las variables de entorno

```properties
DB_URL=jdbc:mysql://localhost:3306/fintech
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

Estos valores deben configurarse en el entorno y no deben publicarse como secretos en Git.

### Compilar y ejecutar las pruebas

En Windows:

```powershell
.\mvnw.cmd clean verify
```

### Iniciar la aplicación

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

También es posible iniciar el archivo JAR generado:

```powershell
java -jar target/fintech.jar --spring.profiles.active=local
```

El nombre real del archivo JAR debe coincidir con la configuración definida en `pom.xml`.

---

## 10. Pruebas de la API

Postman se utiliza para probar los endpoints REST.

Ejemplo de endpoint de autenticación:

```http
POST /api/auth/login
```

Ejemplo de endpoint de usuarios:

```http
GET /api/users
```

Los endpoints protegidos requieren la siguiente cabecera:

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

Consulta los controladores de la API para conocer los endpoints implementados actualmente.

---

## 11. Documentación técnica

La documentación técnica está disponible en la carpeta `docs/`.

| Archivo | Descripción |
|---|---|
| architecture.md | Arquitectura de la aplicación |
| authentication.md | Autenticación y JWT |
| users.md | Gestión de usuarios |
| security.md | Principios de seguridad |
| database.md | Arquitectura de la base de datos |

---

## 12. Hoja de ruta del proyecto

### Fase 1 — Fundamentos

- Configuración del proyecto.
- Arquitectura modular.
- Estructura multi-tenant.
- Gestión de usuarios.
- Autenticación.
- Seguridad.

### Fase 2 — Gestión financiera

- Cuentas financieras.
- Gestión de ingresos.
- Gestión de gastos.
- Transacciones.
- Categorías.

### Fase 3 — Inteligencia financiera

- Panel de control.
- Estadísticas financieras.
- Gráficos.
- Informes.
- Gestión de presupuestos.

### Fase 4 — Plataforma SaaS

- Gestión de suscripciones.
- Planes gratuitos y premium.
- Integración de pagos.
- Administración de tenants.

### Fase 5 — Aplicaciones

- Aplicación Web.
- Aplicación Android.
- Despliegue en la nube.
- Pipeline CI/CD.

---

## 13. Filosofía de desarrollo

El proyecto se desarrolla progresivamente, priorizando funcionalidades completas y probadas.

Cada funcionalidad debe incluir, cuando corresponda:

1. Domain
2. Repository
3. Service
4. Controller
5. DTO y validación
6. Pruebas unitarias y de integración
7. Pruebas de API
8. Documentación

El objetivo es mantener un código limpio, comprensible, mantenible y seguro.

---

## 14. Estado del proyecto

**Estado:** En desarrollo activo

**Versión:** 0.1.0

**Backend:** Java 25 + Spring Boot

**Base de datos:** MySQL

**Arquitectura:** Monolito modular

---

## 15. Licencia

Este proyecto se encuentra actualmente en desarrollo privado.

Los términos de licencia y distribución se definirán más adelante.