![Java](https://img.shields.io/badge/Java-25-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5%20%7C%204.1-green)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-Enabled-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Keycloak](https://img.shields.io/badge/Keycloak-OAuth2-red)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Status](https://img.shields.io/badge/Status-Functional-green)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-green)

# 📦 Order Service System

## 📌 Sobre o projeto

Sistema backend para gerenciamento de clientes, produtos,
estoque e ordens de serviço, desenvolvido utilizando
Java, Spring Boot e arquitetura de microsserviços.

O projeto tem como objetivo demonstrar a aplicação prática
de conceitos de desenvolvimento backend, integração entre
serviços, segurança, persistência de dados, testes
automatizados e conteinerização.

> **Status do projeto:** aplicação funcional, com ambientes
> DEV e PROD validados localmente. Documentação técnica
> em desenvolvimento e deploy na AWS planejado.

---

## ✨ Principais funcionalidades

- Gerenciamento de clientes.
- Gerenciamento de produtos e categorias.
- Controle de estoque.
- Criação e gerenciamento de ordens de serviço.
- Consulta de ordens por ID e status.
- Atualização de status das ordens.
- Comunicação síncrona entre microsserviços.
- Autenticação e autorização centralizadas.
- Descoberta dinâmica de serviços.
- Centralização do acesso às APIs através de API Gateway.
- Validação de dados e tratamento global de exceções.
- Configuração de ambientes DEV e PROD.
- Testes automatizados.
- Conteinerização com Docker e Docker Compose.
- Documentação interativa das APIs centralizada no API Gateway.
- Tratamento de falhas na comunicação entre microsserviços.

---

## 🛠️ Tecnologias

| Categoria | Tecnologias |
|---|---|
| Linguagem | Java 25 |
| Framework | Spring Boot 3.5 e 4.1 |
| Persistência | Spring Data JPA, Hibernate |
| Microsserviços | Spring Cloud |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Comunicação | OpenFeign |
| Segurança | Spring Security, OAuth2, JWT, Keycloak |
| Banco de dados | PostgreSQL 17, H2 |
| Testes | JUnit 5, Mockito, MockMvc |
| Cobertura | JaCoCo |
| Infraestrutura | Docker, Docker Compose |
| Build | Maven |
| Versionamento | Git, GitHub |
| Testes manuais | Postman, Swagger UI |
| Documentação | Swagger UI, OpenAPI 3, SpringDoc |

---

## 🧭 Arquitetura do sistema

O sistema é composto por três microsserviços de negócio
e componentes de infraestrutura responsáveis pela
descoberta de serviços, roteamento e segurança.

### Componentes

| Componente | Responsabilidade |
|---|---|
| Clients Service | Gerenciamento de clientes |
| Products Service | Gerenciamento de produtos e estoque |
| Order Service | Gerenciamento de ordens de serviço |
| Eureka Server | Registro e descoberta de serviços |
| API Gateway | Roteamento, centralização do acesso e documentação das APIs |
| Keycloak | Autenticação e autorização |
| PostgreSQL | Persistência de dados |

### Comunicação entre microsserviços

O Order Service utiliza OpenFeign para realizar
comunicação síncrona com Clients Service e Products
Service.

A descoberta dos serviços é realizada através do
Netflix Eureka, evitando a necessidade de configurar
endereços fixos para a comunicação entre as APIs.

### Tratamento de falhas na comunicação

O Order Service possui tratamento centralizado das
exceções do OpenFeign, permitindo retornar respostas
HTTP padronizadas em situações como:

- Recursos não encontrados em serviços externos (404).
- Falhas na comunicação com serviços externos (502).
- Indisponibilidade de serviços (503).
- Timeout de comunicação (504).
---

## 📐 Arquitetura e modelagem

Cada microsserviço de negócio possui responsabilidades
específicas e organização interna em camadas.

- **Controller:** exposição dos endpoints REST.
- **Service:** implementação das regras de negócio.
- **Repository:** acesso e persistência de dados.
- **Entities:** representação do modelo de domínio.
- **DTOs:** transporte e representação dos dados.
- **Exception Handling:** tratamento global de exceções.
- **Validation:** validação dos dados recebidos.

Os microsserviços possuem bancos de dados lógicos
independentes, mantendo a separação dos dados de
cada domínio.

No ambiente Docker local, esses bancos compartilham
uma mesma instância PostgreSQL.

---

## 🔐 Segurança

A segurança da aplicação é baseada em OAuth2 e JWT,
utilizando Keycloak como servidor de autorização.

### Authorization Server

O Keycloak é responsável por:

- Gerenciamento de usuários.
- Gerenciamento de grupos e roles.
- Autenticação de usuários.
- Emissão de tokens JWT.

### Resource Servers

Os microsserviços utilizam Spring Security para:

- Validação dos tokens JWT.
- Controle de acesso aos recursos.
- Autorização baseada em roles.
- Proteção dos endpoints.

### Comunicação entre serviços

A comunicação autenticada entre microsserviços utiliza
o fluxo Client Credentials do OAuth2, permitindo a
autenticação de aplicações sem depender diretamente
das credenciais de um usuário.

---

## ⚙️ Perfis de execução

O projeto utiliza perfis Spring para separar as
configurações dos ambientes.

| Configuração | DEV | PROD |
|---|---|---|
| Execução | IntelliJ / Maven | Docker Compose |
| Banco das APIs | H2 | PostgreSQL |
| Keycloak | Docker | Docker |
| Eureka | Local | Docker |
| Gateway | Local | Docker |

O perfil DEV é utilizado por padrão.

No ambiente Docker, o perfil PROD é ativado através
da variável de ambiente:

```yaml
environment:
  SPRING_PROFILES_ACTIVE: prod
```

O perfil PROD representa a configuração utilizada
no ambiente conteinerizado local. A publicação em
um ambiente de produção na AWS ainda está planejada.

---

## 🐳 Infraestrutura Docker

O Docker Compose é utilizado para gerenciar os
containers das aplicações e da infraestrutura.

### Serviços e portas

| Serviço | Porta externa |
|---|---|
| API Gateway | 8080 |
| Keycloak | 8081 |
| Clients Service | 8082 |
| Products Service | 8083 |
| Order Service | 8084 |
| Eureka Server | 8761 |
| PostgreSQL | 5433 |

### Requisitos

- Java 25.
- Maven.
- Docker.
- Docker Compose.

### Clonando o repositório

```bash
git clone https://github.com/romulomotadev/portfolio-msorderservice-v2.git

cd portfolio-msorderservice-v2
```

### Configuração do ambiente

A aplicação utiliza variáveis de ambiente para
configuração de credenciais e integração com
serviços externos.

Os procedimentos completos para configuração
dos bancos de dados, importação do realm Keycloak,
geração dos arquivos JAR e construção das imagens
Docker estão em documentação.

Após a configuração do ambiente e construção
das imagens, os containers podem ser iniciados
através do comando:

```bash
docker compose up -d
```

Verificar os containers:

```bash
docker compose ps
```

Visualizar os logs:

```bash
docker compose logs -f
```

Parar o ambiente:

```bash
docker compose down
```

### Acesso aos componentes

- API Gateway: http://localhost:8080
- Eureka Dashboard: http://localhost:8761
- Keycloak: http://localhost:8081
- Swagger UI: http://localhost:8080/swagger-ui/index.html

---

## 🧪 Qualidade de software

O projeto utiliza testes automatizados para validar
regras de negócio e comportamentos das aplicações.

- Testes unitários da camada Service.
- Testes da camada Repository.
- Testes de integração nos serviços de clientes
  e produtos.
- Testes com JUnit 5, Mockito e MockMvc.
- Relatórios de cobertura com JaCoCo.
- Testes manuais de autenticação e autorização.
- Validação manual dos ambientes DEV e PROD.

Os testes automatizados podem ser executados
individualmente no diretório de cada microsserviço:

```bash
mvn clean test
```

A ampliação dos testes de integração do Order
Service está prevista como melhoria futura.

---

## 📋 Documentação das APIs

A documentação das APIs foi implementada utilizando Swagger UI, OpenAPI 3 e SpringDoc, permitindo consultar e testar os endpoints de forma interativa.

### Swagger centralizado

O API Gateway disponibiliza uma interface centralizada para acesso à documentação dos três microsserviços.

**Acesso:** http://localhost:8080/swagger-ui/index.html

A interface permite selecionar a API desejada, realizar autenticação utilizando Bearer Token (JWT) e executar requisições através do API Gateway.

### Documentação individual

| Microsserviço | Swagger UI |
|---|---|
| Clients Service | [Acessar](http://localhost:8082/swagger-ui/index.html) |
| Products Service | [Acessar](http://localhost:8083/swagger-ui/index.html) |
| Order Service | [Acessar](http://localhost:8084/swagger-ui/index.html) |

### Recursos documentados

- Endpoints REST e suas operações.
- Parâmetros de requisição.
- DTOs e exemplos de dados.
- Códigos de resposta HTTP.
- Autenticação utilizando JWT.
- Paginação e filtros.
- Respostas de erro.

### Progresso da documentação

- [x] Documentação interativa com Swagger/OpenAPI.
- [x] Centralização do Swagger no API Gateway.
- [x] Validação do Swagger nos ambientes DEV e PROD.
- [ ] Diagramas de arquitetura.
- [ ] Diagramas de modelagem de dados.
- [ ] Disponibilização das collections do Postman.
- [ ] Guia completo de configuração do Keycloak.
- [ ] Documentação individual dos microsserviços.

---

## 💡 Decisões técnicas e trade-offs

### Arquitetura de microsserviços

Permite separar responsabilidades e reduzir o
acoplamento entre os domínios de negócio.

Como contrapartida, aumenta a complexidade de
infraestrutura, comunicação e testes de integração.

### Comunicação síncrona com OpenFeign

Simplifica a integração entre os serviços e permite
obter respostas imediatas durante as operações.

Entretanto, cria dependência da disponibilidade dos
serviços envolvidos na comunicação.

### Autenticação centralizada com Keycloak

Centraliza o gerenciamento de identidades e
responsabilidades de autenticação, evitando
implementar essas funcionalidades em cada API.

Como contrapartida, adiciona um componente de
infraestrutura que precisa ser configurado e mantido.

### Bancos de dados separados por serviço

Mantém o isolamento lógico dos dados e reduz o
acoplamento entre os domínios.

Em contrapartida, operações envolvendo múltiplos
serviços exigem maior atenção à consistência dos dados.

### Docker Compose

Facilita a execução integrada dos componentes
e a reprodução do ambiente local.

Não substitui soluções de infraestrutura e
orquestração destinadas a ambientes de produção
de maior escala.

---

## 🚀 Roadmap

- [x] Tratamento de exceções do OpenFeign.
- [x] Documentação Swagger/OpenAPI.
- [x] Centralização do Swagger no API Gateway.
- [x] Validação do Swagger nos ambientes DEV e PROD.

### Implementação

- [x] Clients Service.
- [x] Products Service.
- [x] Order Service.
- [x] Eureka Server.
- [x] API Gateway.
- [x] Integração com OpenFeign.
- [x] Segurança com Keycloak.
- [x] Persistência com PostgreSQL.
- [x] Testes automatizados iniciais.
- [x] Docker e Docker Compose.
- [x] Configuração dos perfis DEV e PROD.
- [x] Validação manual dos ambientes.


### Próximas etapas

- [ ] Documentação individual dos microsserviços.
- [ ] Diagrama de arquitetura.
- [ ] Diagramas de modelagem de dados.
- [ ] Finalização da documentação técnica.
- [ ] Deploy na AWS.

### Melhorias futuras

- [ ] Ampliação dos testes de integração.
- [ ] Comunicação assíncrona com RabbitMQ.
- [ ] Pipeline CI/CD.
- [ ] Observabilidade e monitoramento.

---

## 👨‍💻 Autor

**Rômulo Mota**

Desenvolvedor Backend Java Júnior, com foco em
Java, Spring Boot, APIs REST e microsserviços.

- [LinkedIn](https://linkedin.com/in/romulomotadev)
- [GitHub](https://github.com/romulomotadev)