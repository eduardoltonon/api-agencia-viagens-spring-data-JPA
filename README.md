# API REST - Agência de Viagens

API RESTful desenvolvida com Spring Boot para gerenciar destinos de viagem.

## Tecnologias

- Java 17
- Spring Boot 3.2.0
- Maven
- Lombok

## Como Executar

1. Clone o repositório
2. Execute: `mvn spring-boot:run`
3. Acesse: http://localhost:8080/api/destinos

## Endpoints

- POST /api/destinos - Cadastrar destino
- GET /api/destinos - Listar todos
- GET /api/destinos/pesquisar?termo=Paris - Pesquisar
- GET /api/destinos/{id} - Buscar por ID
- PATCH /api/destinos/{id}/avaliar - Avaliar destino
- PUT /api/destinos/{id} - Atualizar destino
- DELETE /api/destinos/{id} - Excluir destino

## Autor

Eduardo Luciano Tonon