[🇬🇧 English](../README.md) |
[🇫🇷 Français](../README_FR.md) |
[🇧🇷 Português](README_PT.md) |
[🇪🇸 Español](README_ES.md) |
[🇨🇳 中文](README_ZH.md) |
[🇷🇺 Русский](README_RU.md) |
[🇸🇦 العربية](README_AR.md)

# FINTECH SaaS

**Uma plataforma SaaS de gestão financeira**

FINTECH SaaS é uma plataforma de gestão financeira multi-tenant, desenvolvida para ajudar pessoas e empresas a gerenciar suas operações financeiras por meio de uma aplicação segura e escalável.

O projeto é desenvolvido com Java e Spring Boot, seguindo uma arquitetura modular com foco em segurança, manutenção e escalabilidade.

---

## 1. Visão geral do projeto

FINTECH SaaS tem como objetivo oferecer uma plataforma centralizada para gerenciar atividades financeiras.

A plataforma foi projetada para permitir que várias empresas (tenants) utilizem o mesmo sistema, mantendo o isolamento lógico de seus dados e suas contas de usuários.

### Principais objetivos

- Gerenciar usuários e autenticação.
- Gerenciar contas financeiras.
- Controlar receitas e despesas.
- Organizar transações financeiras.
- Acompanhar o desempenho financeiro.
- Disponibilizar dashboards e relatórios financeiros.
- Oferecer um modelo de negócio SaaS por assinatura.

---

## 2. Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação backend |
| Spring Boot 4.1.1 | Framework backend |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional (ORM) |
| MySQL | Banco de dados relacional |
| Maven | Gerenciamento de dependências |
| Spring Security | Segurança da aplicação |
| JWT | Autenticação |
| BCrypt | Hash de senhas |
| JUnit 5 | Testes unitários |
| Mockito | Testes com objetos simulados |
| Postman | Testes da API |
| Git | Controle de versão |

### Frontend (Planejado)

- HTML5
- CSS3
- JavaScript Vanilla
- Bootstrap

### Aplicativo móvel (Planejado)

- Java
- Android XML

---

## 3. Arquitetura

A aplicação utiliza uma arquitetura monolítica modular com separação de responsabilidades.

### Camadas principais

```text
FINTECH
│
├── API
│   └── Controllers, DTOs e endpoints REST
│
├── Application
│   └── Services e lógica de negócio
│
├── Domain
│   └── Entidades e regras de negócio
│
└── Infrastructure
    └── Repositories e acesso ao banco de dados
```

### Principais módulos

| Módulo | Responsabilidade |
|---|---|
| Auth | Autenticação de usuários |
| Users | Gerenciamento de usuários |
| Tenants | Gerenciamento de empresas |
| Security | Autenticação e autorização |
| Accounts | Gerenciamento de contas financeiras |
| Transactions | Transações financeiras |
| Categories | Categorias de receitas e despesas |
| Budgets | Gerenciamento de orçamentos |
| Dashboard | Visão geral financeira |

---

## 4. Estrutura do projeto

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

### Funcionalidades desenvolvidas

- [x] Estrutura inicial de gerenciamento de usuários.
- [x] Autenticação de usuários (Login).
- [x] Geração de tokens JWT.
- [x] DTO de usuário.
- [x] User Service.
- [x] User Repository.
- [x] User Controller.
- [x] Primeiros testes automatizados.
- [x] Testes da API com Postman.

### Em desenvolvimento / planejadas

- [ ] Configuração completa de segurança.
- [ ] Isolamento completo entre tenants.
- [ ] Gerenciamento de funções e permissões.
- [ ] Recuperação de senha.
- [ ] Verificação de endereço de e-mail.
- [ ] Contas financeiras.
- [ ] Gerenciamento de receitas.
- [ ] Gerenciamento de despesas.
- [ ] Transações financeiras.
- [ ] Categorias.
- [ ] Orçamentos.
- [ ] Dashboard.
- [ ] Relatórios financeiros.
- [ ] Gerenciamento de assinaturas SaaS.
- [ ] Aplicação Web.
- [ ] Aplicativo Android.

---

## 6. Arquitetura Multi-Tenant

FINTECH SaaS utiliza uma arquitetura com banco de dados compartilhado.

Cada empresa possui um identificador exclusivo chamado `tenant_id`.

Os dados de negócio são associados ao respectivo tenant.

Essa arquitetura permite que várias empresas utilizem a mesma aplicação, mantendo o isolamento lógico de seus dados.

### Princípios principais

- Cada tenant possui seus próprios usuários.
- Cada tenant acessa somente os dados aos quais está autorizado.
- As consultas ao banco de dados devem respeitar os limites de cada tenant.
- O isolamento dos tenants é aplicado no backend.

---

## 7. Autenticação e segurança

O sistema de autenticação utiliza JSON Web Tokens (JWT).

### Fluxo de autenticação

```text
Cliente
  |
  v
POST /api/auth/login
  |
  v
Validação das credenciais
  |
  v
Geração do JWT
  |
  v
Retorno do token de acesso
  |
  v
Acesso aos recursos protegidos
```

### Princípios de segurança

- Hash de senhas com BCrypt.
- Autenticação baseada em JWT.
- Endpoints REST protegidos.
- Isolamento de dados por tenant.
- Variáveis de ambiente para configurações sensíveis.
- HTTPS em produção.

---

## 8. Banco de dados

O projeto utiliza MySQL como sistema de gerenciamento de banco de dados relacional.

O MySQL HeatWave é o ambiente de banco de dados em nuvem planejado.

### Principais entidades

- Tenant
- User
- Account
- Category
- Transaction

A arquitetura do banco de dados evoluirá conforme novos módulos financeiros forem implementados.

---

## 9. Instalação e execução

### Pré-requisitos

- Java JDK 25.
- Maven Wrapper.
- MySQL.
- IntelliJ IDEA (recomendado).
- Postman (para testar a API).

### Clonar o repositório

```bash
git clone YOUR_REPOSITORY_URL
cd FINTECH
```

### Configurar variáveis de ambiente

```properties
DB_URL=jdbc:mysql://localhost:3306/fintech
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

Esses valores devem ser configurados no ambiente e não devem ser publicados como segredos no Git.

### Compilar e executar os testes

No Windows:

```powershell
.\mvnw.cmd clean verify
```

### Iniciar a aplicação

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

Também é possível iniciar o arquivo JAR gerado:

```powershell
java -jar target/fintech.jar --spring.profiles.active=local
```

O nome real do arquivo JAR deve corresponder à configuração definida no `pom.xml`.

---

## 10. Testes da API

O Postman é utilizado para testar os endpoints REST.

Exemplo de endpoint de autenticação:

```http
POST /api/auth/login
```

Exemplo de endpoint de usuários:

```http
GET /api/users
```

Os endpoints protegidos exigem o seguinte cabeçalho:

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

Consulte os controllers da API para conhecer os endpoints atualmente implementados.

---

## 11. Documentação técnica

A documentação técnica está disponível na pasta `docs/`.

| Arquivo | Descrição |
|---|---|
| architecture.md | Arquitetura da aplicação |
| authentication.md | Autenticação e JWT |
| users.md | Gerenciamento de usuários |
| security.md | Princípios de segurança |
| database.md | Arquitetura do banco de dados |

---

## 12. Roteiro de desenvolvimento

### Fase 1 — Fundação

- Configuração do projeto.
- Arquitetura modular.
- Estrutura multi-tenant.
- Gerenciamento de usuários.
- Autenticação.
- Segurança.

### Fase 2 — Gestão financeira

- Contas financeiras.
- Gerenciamento de receitas.
- Gerenciamento de despesas.
- Transações.
- Categorias.

### Fase 3 — Inteligência financeira

- Dashboard.
- Estatísticas financeiras.
- Gráficos.
- Relatórios.
- Gerenciamento de orçamentos.

### Fase 4 — Plataforma SaaS

- Gerenciamento de assinaturas.
- Planos gratuitos e premium.
- Integração de pagamentos.
- Administração de tenants.

### Fase 5 — Aplicações

- Aplicação Web.
- Aplicativo Android.
- Implantação em nuvem.
- Pipeline CI/CD.

---

## 13. Filosofia de desenvolvimento

O projeto é desenvolvido progressivamente, priorizando funcionalidades completas e testadas.

Cada funcionalidade deve incluir, quando aplicável:

1. Domain
2. Repository
3. Service
4. Controller
5. DTO e validação
6. Testes unitários e de integração
7. Testes da API
8. Documentação

O objetivo é manter um código limpo, compreensível, sustentável e seguro.

---

## 14. Status do projeto

**Status:** Em desenvolvimento ativo

**Versão:** 0.1.0

**Backend:** Java 25 + Spring Boot

**Banco de dados:** MySQL

**Arquitetura:** Monólito modular

---

## 15. Licença

Este projeto está atualmente em desenvolvimento privado.

Os termos de licença e distribuição serão definidos posteriormente.