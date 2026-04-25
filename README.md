# Checkpoint 2 - API REST de Pedidos

## Integrantes

* Carolina Santana Ferraz — RM: 86833
* Evellyn Valencia Choque — RM: 557929
* Milena Codinhoto — RM: 554682

---

## Descrição do Projeto

Este projeto consiste no desenvolvimento de uma API REST utilizando **Spring Boot**, com o objetivo de realizar operações de CRUD (Create, Read, Update, Delete) para gerenciamento de pedidos de clientes.

A aplicação segue os conceitos de arquitetura em camadas, utilizando:

* Controller
* Service
* Repository
* Model

---

## Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven
* Lombok

---

## Estrutura do Projeto

```
src/main/java/br/com/fiap/checkpoint2
 ├── controller
 ├── model
 ├── repository
 └── service
```

---

## Endpoints da API

### Criar pedido

* **POST** `/pedidos`

### Listar pedidos

* **GET** `/pedidos`

### Buscar pedido por ID

* **GET** `/pedidos/{id}`

### Atualizar pedido

* **PUT** `/pedidos/{id}`

### Deletar pedido

* **DELETE** `/pedidos/{id}`

---

## Exemplo de Requisição (POST)

```json
{
  "clienteNome": "João",
  "valorTotal": 100.0
}
```

---

## Como Executar o Projeto

1. Clonar o repositório:

```
git clone https://github.com/seu-usuario/seu-repositorio.git
```

2. Abrir o projeto em uma IDE (IntelliJ ou Eclipse)

3. Executar a classe:

```
Checkpoint2Application
```

4. Acessar a API:

```
http://localhost:8085/pedidos
```

---

## Banco de Dados (H2)

Acesse o console do banco em:

```
http://localhost:8085/h2-console
```

### Configuração:

```
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (vazio)
```

---

## Funcionalidades Implementadas

* ✔ Criar pedidos
* ✔ Listar todos os pedidos
* ✔ Buscar pedido por ID
* ✔ Atualizar pedido
* ✔ Deletar pedido

---

## Observações

Projeto desenvolvido para a disciplina de **Arquitetura SOA e Web Services**, com foco na aplicação prática de APIs REST utilizando Spring Boot.

---
