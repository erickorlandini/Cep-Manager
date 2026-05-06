readme_content = """# 🚀 Desafio Desenvolvedor Java Pleno - Santander / BRQ

Este repositório contém a solução para o desafio técnico de backend. A aplicação é responsável por realizar a busca de um CEP em uma API externa (Wiremock) e registrar o log dessa consulta em um banco de dados (PostgreSQL) de forma assíncrona, utilizando mensageria (AWS SQS via ElasticMQ).

## 📐 Desenho da Solução

A arquitetura foi desenhada para ser resiliente e desacoplada, aplicando os princípios **SOLID**. O fluxo principal de resposta ao usuário não é bloqueado pela gravação de logs, que ocorre de forma assíncrona.

![Desenho da Solução Arquitetural](./fluxograma-desafio.drawio.png)

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3.2.5** (Web, Data JPA, Validation)
* **Spring Cloud OpenFeign:** Para consumo declarativo da API de CEP externa.
* **AWSpring (Spring Cloud AWS):** Integração nativa com a fila SQS.
* **PostgreSQL:** Banco de dados relacional para armazenamento dos logs em formato JSONB.
* **ElasticMQ:** Emulador leve e confiável para AWS SQS com interface gráfica web.
* **Wiremock:** Para simular a API externa de CEP, garantindo testes isolados.
* **Docker & Docker Compose:** Orquestração completa do ambiente local.

## ⚙️ Pré-requisitos

* [Docker](https://www.docker.com/) e [Docker Compose](https://docs.docker.com/compose/) instalados.
* [JDK 17](https://adoptium.net/) instalado.
* [Maven](https://maven.apache.org/) instalado.

## 🚀 Como Executar o Projeto Localmente

### 1. Subir a Infraestrutura (Banco de Dados, SQS e Wiremock)
Abra o terminal na raiz do projeto e execute:
```bash
docker-compose up -d