# API REST - Agência de Viagens

API RESTful desenvolvida com Spring Boot para gerenciar destinos de viagem.

---

## Tecnologias

- Java 17
- Spring Boot 3.2.0
- Maven
- Lombok

---

## Como Executar

1. Clone o repositório
2. Execute: `mvn spring-boot:run`
3. Acesse: http://localhost:8080/api/destinos

---

## Testando a API

### Usando Postman:
- Baixe o Postman em https://www.postman.com/downloads/

#### 1. Listar Todos os Destinos

- **Método:** GET
- **URL:** `http://localhost:8080/api/destinos`
- **Resposta esperada:** Lista com 5 destinos iniciais

#### 2. Cadastrar Novo Destino

- **Método:** POST
- **URL:** `http://localhost:8080/api/destinos`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**

```json
{
  "nome": "Londres",
  "localizacao": "Inglaterra",
  "descricao": "Capital do Reino Unido",
  "precoBase": 5500.0
}
```

#### 3. Pesquisar Destinos

- **Método:** GET
- **URL:** `http://localhost:8080/api/destinos/pesquisar?termo=Brasil`

#### 4. Buscar Destino por ID

- **Método:** GET
- **URL:** `http://localhost:8080/api/destinos/1`

#### 5. Avaliar Destino

- **Método:** PATCH
- **URL:** `http://localhost:8080/api/destinos/1/avaliar`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**

```json
{
  "nota": 9.5
}
```

#### 6. Atualizar Destino

- **Método:** PUT
- **URL:** `http://localhost:8080/api/destinos/1`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**

```json
{
  "nome": "Paris",
  "localizacao": "França",
  "descricao": "Cidade Luz atualizada",
  "precoBase": 5200.0
}
```

#### 7. Excluir Destino

- **Método:** DELETE
- **URL:** `http://localhost:8080/api/destinos/1`

---

## Endpoints

- POST /api/destinos - Cadastrar destino
- GET /api/destinos - Listar todos
- GET /api/destinos/pesquisar?termo=Paris - Pesquisar
- GET /api/destinos/{id} - Buscar por ID
- PATCH /api/destinos/{id}/avaliar - Avaliar destino
- PUT /api/destinos/{id} - Atualizar destino
- DELETE /api/destinos/{id} - Excluir destino

---

## Autor

Eduardo Luciano Tonon - UNISENAI - Análise e Desenvolvimento de Sistemas

---