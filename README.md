# 🌍 API de Viagens - Spring Boot

API REST completa para gerenciamento de destinos turísticos com autenticação e autorização.

## Tecnologias

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** + JWT
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway** (Migrations)
- **Maven**

## Funcionalidades

✅ Autenticação com JWT  
✅ Controle de acesso por perfis (ADMIN e USER)  
✅ CRUD completo de destinos turísticos  
✅ Buscas avançadas (nome, localização, preço)  
✅ Validações de dados  
✅ Migrações automáticas de banco de dados  

## Pré-requisitos

- JDK 17+
- Maven 3.9+
- PostgreSQL 14+
- Git

## Instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/eduardoltonon/api-agencia-viagens-spring-data-JPA.git
```

### 2. Configurar o banco de dados

Crie o banco no PostgreSQL:

```sql
CREATE DATABASE api_viagens_db;
```

### 3. Configurar application.properties

Edite `src/main/resources/application.properties` com suas credenciais:

```properties
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
```

### 4. Executar a aplicação

```bash
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

## Usuários Padrão

Após executar as migrations, os seguintes usuários estarão disponíveis:

| Username | Senha    | Role      |
|----------|----------|-----------|
| admin    | admin123 | ROLE_ADMIN|
| usuario  | user123  | ROLE_USER |

## Endpoints da API

### Autenticação

| Método | Endpoint          | Descrição       | Autenticação |
|--------|-------------------|-----------------|--------------|
| POST   | /api/auth/signin  | Login           | Não          |
| POST   | /api/auth/signup  | Registrar       | Não          |

### Destinos

| Método | Endpoint                     ' | Descrição                  | Role         |
|--------|-------------------------------|----------------------------|--------------|
| GET    | /api/destinos                 | Listar todos               | USER, ADMIN  |
| GET    | /api/destinos/{id}            | Buscar por ID              | USER, ADMIN  |
| POST   | /api/destinos                 | Criar destino              | ADMIN        |
| PUT    | /api/destinos/{id}            | Atualizar destino          | ADMIN        |
| DELETE | /api/destinos/{id}            | Deletar destino            | ADMIN        |
| GET    | /api/destinos/buscar/nome     | Buscar por nome            | USER, ADMIN  |
| GET    | /api/destinos/buscar/localizacao | Buscar por localização  | USER, ADMIN  |
| GET    | /api/destinos/buscar/preco    | Buscar por faixa de preço  | USER, ADMIN  |
| GET    | /api/destinos/ordenados/preco | Listar ordenado por preço  | USER, ADMIN  |