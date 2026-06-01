# Sistema de Controle de Férias API

API REST desenvolvida em Java com Spring Boot para controle de férias de funcionários.

## Tecnologias

- Java 21
- Spring Boot 3
- Spring Data JPA
- H2 Database para testes
- MySQL pronto para evolução
- Swagger/OpenAPI
- Maven
- Docker

## Funcionalidades

- Cadastro de funcionários
- Listagem e busca por nome ou matrícula
- Edição e exclusão de funcionários
- Agendamento de férias
- Alteração de status das férias
- Consulta de férias por funcionário
- Dashboard com indicadores

## Como rodar

```bash
mvn spring-boot:run
```

Acesse:

- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## Endpoints principais

### Funcionários

- `GET /api/funcionarios`
- `GET /api/funcionarios?busca=joao`
- `POST /api/funcionarios`
- `PUT /api/funcionarios/{id}`
- `DELETE /api/funcionarios/{id}`

### Férias

- `GET /api/ferias`
- `POST /api/ferias`
- `PATCH /api/ferias/{id}/status?status=EM_ANDAMENTO`

### Dashboard

- `GET /api/dashboard`

## Exemplo para criar funcionário

```json
{
  "nome": "Vinicius Iozsa",
  "matricula": "1004",
  "cargo": "Desenvolvedor Java Junior",
  "dataAdmissao": "2026-06-01",
  "ativo": true
}
```

## Exemplo para agendar férias

```json
{
  "funcionarioId": 1,
  "dataInicio": "2026-07-01",
  "dataFim": "2026-07-15",
  "observacao": "Ferias programadas"
}
```

## Objetivo do projeto

Este projeto foi criado para portfólio profissional, demonstrando conhecimentos em Java, Spring Boot, API REST, JPA, banco de dados e arquitetura em camadas.
