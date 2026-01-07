# Projeto de Microsserviços

Este projeto consiste em uma arquitetura de microsserviços desenvolvida com **Java 21**, **Spring Boot 4.0.1** e **Spring Cloud 2025.1.0**. A infraestrutura é gerenciada via **Docker Compose**.

## Arquitetura

O sistema é composto pelos seguintes serviços:

1.  **service-main (Porta 8888):**
    *   Atua como **Config Server** (buscando configurações de um repositório Git externo).
    *   Atua como **Eureka Server** para descoberta de serviços.
    *   Possui Healthcheck configurado para garantir que os outros serviços subam apenas quando ele estiver pronto.

2.  **service-tasks (Porta 8081):**
    *   Localizado no diretório `service-one`.
    *   Cliente Eureka e Config.
    *   Utiliza **Spring Data JPA** com banco de dados **H2**.
    *   Utiliza **OpenFeign** para comunicação entre serviços.

3.  **service-notification (Porta 8082):**
    *   Localizado no diretório `service.notification`.
    *   Cliente Eureka e Config.
    *   Utiliza **OpenFeign** para comunicação.

## Tecnologias Utilizadas

*   **Java 21**
*   **Spring Boot 4.0.1**
*   **Spring Cloud 2025.1.0** (Config Server, Eureka, OpenFeign)
*   **Lombok**
*   **Docker & Docker Compose**
*   **H2 Database** (no service-tasks)

## Como Executar

### Pré-requisitos

*   Docker e Docker Compose instalados.
*   Java 21 e Maven (caso queira rodar localmente sem Docker).

### Executando com Docker

Na raiz do projeto, execute:

```bash
docker-compose up --build
```

O Docker Compose seguirá a ordem de dependência:
1. Inicia o `service-main`.
2. Aguarda o healthcheck do `service-main` estar saudável.
3. Inicia o `service-notification`.
4. Inicia o `service-tasks`.

## Endpoints Principais (Exemplos)

*   **Eureka Dashboard:** `http://localhost:8888`
*   **Config Server:** `http://localhost:8888/config/`
*   **Service Tasks:** `http://localhost:8081`
*   **Service Notification:** `http://localhost:8082`
