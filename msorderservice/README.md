
# 📦 Order Service API — Microsserviço de Ordens de Serviço

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.1-green)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1.2-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Keycloak](https://img.shields.io/badge/Keycloak-OAuth2-blue)
![OpenFeign](https://img.shields.io/badge/OpenFeign-REST-green)
![Docker](https://img.shields.io/badge/Docker-Container-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📖 Sobre o microsserviço

O **msorderservice** é o microsserviço responsável pelo gerenciamento de ordens de serviço, integrando informações provenientes dos microsserviços de clientes e produtos.

A aplicação permite cadastrar, consultar e atualizar o status das ordens de serviço, realizando automaticamente a consulta dos dados do cliente, a obtenção dos preços dos produtos e o cálculo do valor total da ordem.

Este microsserviço faz parte do projeto **Sistema de Gerenciamento de Ordens de Serviço**, desenvolvido utilizando uma arquitetura de microsserviços com Java e Spring Boot.

Para mais informações sobre a arquitetura geral, configuração e execução do ambiente completo, consulte o [README principal](../README.md).

---

## 🎯 Funcionalidades

- Cadastro de ordens de serviço.
- Consulta de ordens por ID.
- Listagem paginada de ordens.
- Busca de ordens pelo nome do cliente.
- Filtragem de ordens por status.
- Atualização do status das ordens.
- Consulta de clientes através do msclients.
- Consulta paginada de produtos através do msproducts.
- Cálculo automático do valor total da ordem.
- Validação dos dados de entrada.
- Autenticação e autorização utilizando JWT.
- Comunicação autenticada entre microsserviços.
- Tratamento centralizado de exceções.
- Tratamento de falhas provenientes de serviços externos.
- Documentação interativa com Swagger/OpenAPI.
- Testes automatizados.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação |
| Spring Boot 4.1.1 | Desenvolvimento da aplicação |
| Spring Cloud 2025.1.2 | Infraestrutura de microsserviços |
| Spring Web MVC | Desenvolvimento da API REST |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| Bean Validation | Validação dos dados de entrada |
| Spring Security | Segurança da aplicação |
| OAuth2 Resource Server | Validação de tokens JWT |
| Keycloak | Autenticação e autorização |
| Spring Cloud OpenFeign | Comunicação HTTP entre microsserviços |
| Netflix Eureka Client | Registro e descoberta de serviços |
| PostgreSQL | Banco de dados do perfil PROD |
| H2 Database | Banco de dados em memória |
| Lombok | Redução de código repetitivo |
| Maven | Gerenciamento de dependências e build |
| Docker | Conteinerização da aplicação |
| Swagger/OpenAPI | Documentação da API |
| JUnit | Testes automatizados |
| Mockito | Simulação de dependências |
| MockMvc | Testes da camada Controller |
| JaCoCo | Relatório de cobertura de código |

---

## 🏗️ Arquitetura

O microsserviço utiliza uma arquitetura em camadas, mantendo a separação de responsabilidades entre os componentes da aplicação.

| Camada | Responsabilidade |
|---|---|
| Controller | Recebimento das requisições HTTP |
| Service | Regras de negócio e integração entre serviços |
| Repository | Acesso e persistência dos dados |
| Entity | Representação do modelo de domínio |
| DTO | Transferência e validação de dados |
| Response | Interfaces de comunicação utilizando OpenFeign |
| Config | Configurações de segurança e infraestrutura |
| Exception | Tratamento centralizado de exceções |

### Fluxo interno

```text
Requisição HTTP
       |
       v
OrderController
       |
       v
OrderService
       |
       +----> ClientResponse ----> msclients
       |
       +----> ProductResponse ---> msproducts
       |
       v
OrderRepository
       |
       v
Banco de dados
```

---

## 📂 Estrutura do projeto

```text
msorderservice/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── github/romulomotadev/msorderservice/
│   │   │       ├── config/
│   │   │       │   ├── FeignSecurityConfig.java
│   │   │       │   ├── KeycloakJwtConverter.java
│   │   │       │   ├── OpenAPIConfig.java
│   │   │       │   └── SecurityConfig.java
│   │   │       ├── controller/
│   │   │       │   └── OrderController.java
│   │   │       ├── dto/
│   │   │       │   ├── error/
│   │   │       │   │   ├── CustomErrorDto.java
│   │   │       │   │   ├── FieldMessageDto.java
│   │   │       │   │   └── ValidateErrorDto.java
│   │   │       │   ├── AddressResponseDto.java
│   │   │       │   ├── ClientDataResponseDTO.java
│   │   │       │   ├── ClientResponseDto.java
│   │   │       │   ├── KeycloakTokenResponse.java
│   │   │       │   ├── OrderDto.java
│   │   │       │   ├── OrderItemDto.java
│   │   │       │   ├── OrderStatusDto.java
│   │   │       │   ├── PersonResponseDto.java
│   │   │       │   ├── ProductDataResponseDTO.java
│   │   │       │   └── ProductResponseDto.java
│   │   │       ├── entities/
│   │   │       │   ├── Order.java
│   │   │       │   ├── OrderItem.java
│   │   │       │   └── RequestStatus.java
│   │   │       ├── exception/
│   │   │       │   ├── exceptions/
│   │   │       │   │   ├── DataDuplicateException.java
│   │   │       │   │   └── ResourceNotFoundException.java
│   │   │       │   └── handler/
│   │   │       │       └── ControllerExceptionHandler.java
│   │   │       ├── repository/
│   │   │       │   ├── ItemsRepository.java
│   │   │       │   └── OrderRepository.java
│   │   │       ├── response/
│   │   │       │   ├── ClientResponse.java
│   │   │       │   ├── KeycloakClient.java
│   │   │       │   └── ProductResponse.java
│   │   │       ├── service/
│   │   │       │   ├── OrderService.java
│   │   │       │   └── TokenService.java
│   │   │       └── MsorderserviceApplication.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── github/romulomotadev/msorderservice/
│               ├── controller/
│               │   └── OrderControllerTests.java
│               ├── factory/
│               │   ├── ClientDataResponseDtoFactory.java
│               │   ├── OrderFactory.java
│               │   ├── OrderItemFactory.java
│               │   └── ProductDataResponseDtoFactory.java
│               ├── repository/
│               │   └── OrderRepositoryTests.java
│               ├── service/
│               │   └── OrderServiceTests.java
│               └── MsorderserviceApplicationTests.java
├── Dockerfile
├── pom.xml
└── README.md
```

---

## 🗃️ Modelo de domínio

O modelo de domínio é composto por duas entidades principais e um enum responsável pela representação do status das ordens de serviço.

### Order

Representa uma ordem de serviço cadastrada no sistema.

| Atributo | Tipo | Descrição |
|---|---|---|
| id | Long | Identificador da ordem |
| clientName | String | Nome do cliente |
| clientDocument | String | Documento do cliente |
| creationDate | LocalDateTime | Data e horário de criação |
| totalValue | Double | Valor total da ordem |
| requestStatus | RequestStatus | Status atual da ordem |
| orderItems | List\<OrderItem> | Lista de itens da ordem |

### OrderItem

Representa um produto associado a uma ordem de serviço.

| Atributo | Tipo | Descrição |
|---|---|---|
| id | Long | Identificador do item |
| productName | String | Nome do produto |
| quantity | Integer | Quantidade de unidades |
| uniPrice | Double | Preço unitário |
| order | Order | Ordem de serviço associada |

### RequestStatus

Enum responsável por representar os possíveis estados de uma ordem de serviço.

| Status | Descrição |
|---|---|
| CREATED | Ordem criada |
| PROCESSING | Ordem em processamento |
| FINISHED | Ordem finalizada |
| CANCELED | Ordem cancelada |

O status é persistido no banco de dados utilizando `EnumType.STRING`.

### Relacionamento entre entidades

```mermaid
erDiagram
    ORDER ||--o{ ORDER_ITEM : possui

    ORDER {
        Long id PK
        String clientName
        String clientDocument
        LocalDateTime creationDate
        Double totalValue
        String requestStatus
    }

    ORDER_ITEM {
        Long id PK
        String productName
        Integer quantity
        Double uniPrice
        Long order_id FK
    }
```

- Relacionamento OneToMany entre Order e OrderItem.
- Relacionamento ManyToOne entre OrderItem e Order.
- Utilização de CascadeType.ALL.
- Utilização de orphanRemoval para gerenciamento dos itens associados.

As informações de clientes e produtos são obtidas através dos respectivos microsserviços, sem relacionamentos JPA entre bancos de dados distintos.

---

## 🔄 Comunicação entre microsserviços

A comunicação entre os microsserviços é realizada de forma síncrona utilizando Spring Cloud OpenFeign.

O Netflix Eureka permite localizar as instâncias dos microsserviços através de seus nomes registrados.

### Interfaces Feign

| Interface | Serviço | Responsabilidade |
|---|---|---|
| ClientResponse | msclients | Buscar cliente pelo documento |
| ProductResponse | msproducts | Consultar produtos |
| KeycloakClient | Keycloak | Solicitar tokens de acesso |

### Endpoints externos consumidos

| Serviço | Método | Endpoint |
|---|---|---|
| msclients | GET | /clients/document?document= |
| msproducts | GET | /products/search?name= |
| msproducts | GET | /products/name?name= |
| Keycloak | POST | /realms/{realm}/protocol/openid-connect/token |

### Fluxo de criação de uma ordem

```mermaid
sequenceDiagram
    participant U as Consumidor da API
    participant G as API Gateway
    participant O as msorderservice
    participant K as Keycloak
    participant C as msclients
    participant P as msproducts
    participant D as Banco de dados

    U->>G: POST /msorderservice/orders
    G->>O: Encaminha requisição autenticada

    O->>K: Solicita token (Client Credentials)
    K-->>O: Access Token

    O->>C: Busca cliente pelo documento
    C-->>O: Dados do cliente

    loop Para cada item da ordem
        O->>K: Solicita token de acesso
        K-->>O: Access Token
        O->>P: Busca produto pelo nome
        P-->>O: Dados e preço do produto
    end

    O->>O: Calcula valor total
    O->>D: Persiste ordem e itens
    D-->>O: Ordem persistida
    O-->>G: HTTP 201 Created
    G-->>U: Ordem cadastrada
```

---

## 📋 Regras de negócio

### Criação de uma ordem de serviço

Durante o cadastro de uma nova ordem, o microsserviço realiza as seguintes operações:

1. Recebe e valida os dados da requisição.
2. Consulta o cliente pelo documento informado.
3. Verifica a existência do cliente.
4. Consulta cada produto pelo nome informado.
5. Verifica a existência dos produtos.
6. Valida a quantidade de cada item.
7. Obtém os preços diretamente do microsserviço de produtos.
8. Associa os itens à ordem de serviço.
9. Define automaticamente a data de criação.
10. Define o status inicial como CREATED.
11. Calcula o valor total da ordem.
12. Persiste a ordem e seus respectivos itens.

O nome do cliente e os preços dos produtos são obtidos diretamente dos microsserviços responsáveis por essas informações.

### Cálculo do valor total

O valor de cada item é calculado multiplicando sua quantidade pelo preço unitário.

```text
Valor do item = Quantidade × Preço unitário

Valor total = Soma dos valores de todos os itens
```

Exemplo:

| Produto | Quantidade | Preço unitário | Subtotal |
|---|---:|---:|---:|
| Processador | 2 | R$ 699,00 | R$ 1.398,00 |
| Memória RAM | 1 | R$ 250,00 | R$ 250,00 |
| **Total** | | | **R$ 1.648,00** |

### Atualização de status

A atualização do status é realizada através de um endpoint específico, utilizando os valores definidos no enum RequestStatus.

O microsserviço verifica a existência da ordem antes de realizar a atualização.

Atualmente, não existem restrições específicas de transição entre os estados válidos.

---

## 🔐 Segurança

A segurança da aplicação é implementada utilizando Spring Security, OAuth2 Resource Server, JWT e Keycloak.

O microsserviço atua como Resource Server, sendo responsável pela validação dos tokens recebidos nas requisições.

### Controle de acesso

As permissões são extraídas da claim `realm_access.roles` do JWT através do KeycloakJwtConverter.

| Authority | Permissão |
|---|---|
| ORDER_READ | Consultar ordens, clientes e produtos através da API |
| ORDER_WRITE | Cadastrar ordens e atualizar seus status |

### Autenticação entre microsserviços

A comunicação interna utiliza o fluxo OAuth2 Client Credentials.

Nesse fluxo, o msorderservice possui sua própria identidade no Keycloak, permitindo realizar requisições autenticadas aos demais microsserviços.

O TokenService é responsável por solicitar o Access Token utilizando:

- Client ID.
- Client Secret.
- Grant Type: client_credentials.

O FeignSecurityConfig utiliza um RequestInterceptor para adicionar automaticamente o token ao cabeçalho das requisições destinadas aos microsserviços de clientes e produtos.

```http
Authorization: Bearer <access_token>
```

As credenciais sensíveis são configuradas através de variáveis de ambiente, evitando sua exposição no código-fonte.

---

## 🌐 Endpoints da API

### Ordens de serviço

| Método | Endpoint | Descrição | Authority |
|---|---|---|---|
| GET | /orders | Listar ordens de serviço | ORDER_READ |
| GET | /orders/{id} | Buscar ordem pelo ID | ORDER_READ |
| GET | /orders/status?status= | Buscar ordens pelo status | ORDER_READ |
| GET | /orders/clientName?clientName= | Buscar ordens pelo cliente | ORDER_READ |
| POST | /orders | Cadastrar ordem de serviço | ORDER_WRITE |
| PUT | /orders/{id}/status | Atualizar status da ordem | ORDER_WRITE |

### Integração com outros microsserviços

| Método | Endpoint | Descrição | Authority |
|---|---|---|---|
| GET | /orders/document?document= | Buscar cliente pelo documento | ORDER_READ |
| GET | /orders/search?name= | Buscar produtos pelo nome | ORDER_READ |

### Paginação e ordenação

Os endpoints de listagem de ordens, filtros e busca de produtos utilizam Pageable do Spring Data.

Exemplo:

```http
GET /orders?page=0&size=10&sort=id,desc
```

| Parâmetro | Descrição |
|---|---|
| page | Número da página |
| size | Quantidade de registros por página |
| sort | Campo e direção da ordenação |

---

## 📝 Exemplos de requisições

### Cadastrar ordem de serviço

```http
POST /orders
Content-Type: application/json
Authorization: Bearer <access_token>
```

```json
{
  "clientDocument": "12345678900",
  "orderItems": [
    {
      "productName": "I5 12400F",
      "quantity": 2
    }
  ]
}
```

O cliente e o produto informados devem existir nos respectivos microsserviços.

### Exemplo de resposta

HTTP 201 Created

```json
{
  "id": 1,
  "requestStatus": "CREATED",
  "creationDate": "2026-12-09T10:30:00",
  "clientName": "João da Silva",
  "clientDocument": "12345678900",
  "orderItems": [
    {
      "id": 1,
      "productName": "I5 12400F",
      "quantity": 2,
      "unitPrice": 699.00
    }
  ],
  "totalValue": 1398.00
}
```

### Atualizar status

```http
PUT /orders/1/status
Content-Type: application/json
Authorization: Bearer <access_token>
```

```json
{
  "status": "PROCESSING"
}
```

Resposta HTTP 200 OK:

```json
{
  "status": "PROCESSING"
}
```

### Buscar ordens por status

```http
GET /orders/status?status=CREATED&page=0&size=10
```

### Buscar ordens pelo nome do cliente

```http
GET /orders/clientName?clientName=João&page=0&size=10
```

---

## ✅ Validação dos dados

As validações são realizadas utilizando Bean Validation e verificações complementares na camada Service.

| Campo | Validação |
|---|---|
| clientDocument | Obrigatório e não vazio |
| orderItems | Lista obrigatória e não vazia |
| orderItems[] | Não permite elementos nulos |
| productName | Obrigatório e não vazio |
| quantity | Obrigatória e maior que zero |
| status | Obrigatório e pertencente ao enum RequestStatus |

A utilização de `@Valid` permite validar os objetos internos da lista de itens antes da execução das regras de negócio.

A camada Service também possui verificações relacionadas à existência dos recursos externos e à quantidade dos produtos.

---

## ⚠️ Tratamento de exceções

O tratamento de exceções é centralizado através do ControllerExceptionHandler, utilizando `@ControllerAdvice` e `@ExceptionHandler`.

### Principais códigos HTTP

| Código | Descrição |
|---|---|
| 200 OK | Consulta ou atualização realizada com sucesso |
| 201 Created | Ordem cadastrada com sucesso |
| 400 Bad Request | Dados ou argumentos inválidos |
| 401 Unauthorized | Autenticação ausente ou inválida |
| 403 Forbidden | Permissão insuficiente |
| 404 Not Found | Recurso local ou externo não encontrado |
| 409 Conflict | Conflito ou violação de integridade |
| 502 Bad Gateway | Falha ou rejeição de serviço externo |
| 503 Service Unavailable | Serviço externo indisponível |
| 504 Gateway Timeout | Timeout identificado na comunicação externa |

### Tratamento de falhas do OpenFeign

| Exceção | Tratamento |
|---|---|
| FeignException.NotFound | HTTP 404 |
| FeignException.FeignClientException | HTTP 502, exceto NotFound |
| FeignException.FeignServerException | HTTP 503 ou 502 |
| RetryableException | HTTP 503 ou 504, conforme a causa identificada |

### Exemplo de resposta de erro

```json
{
  "timestamp": "2026-12-09T13:30:00Z",
  "status": 404,
  "error": "Resource not found in external service",
  "path": "/orders"
}
```

A padronização das respostas facilita a identificação de erros e o consumo da API por aplicações externas.

---

## ⚙️ Gerenciamento de transações

O gerenciamento de transações é realizado através da anotação `@Transactional`.

As operações de consulta ao banco de dados utilizam:

```java
@Transactional(readOnly = true)
```

As operações de criação e atualização utilizam:

```java
@Transactional
```

A criação da ordem e a persistência de seus itens fazem parte da mesma transação local.

Em caso de exceções não verificadas durante a operação, o Spring realiza o rollback da transação conforme seu comportamento padrão.

As transações são locais ao banco de dados do microsserviço, não sendo utilizadas transações distribuídas entre os serviços.

---

## 🧪 Testes automatizados

O microsserviço possui testes automatizados utilizando JUnit, Mockito e MockMvc.

### Estrutura dos testes

| Classe | Responsabilidade |
|---|---|
| OrderServiceTests | Testes unitários das regras de negócio |
| OrderControllerTests | Testes dos endpoints REST |
| OrderRepositoryTests | Testes da camada de persistência |
| MsorderserviceApplicationTests | Validação do contexto da aplicação |

### Principais cenários testados

- Criação de ordem com dados válidos.
- Criação com cliente não encontrado.
- Criação com produto não encontrado.
- Criação com quantidade nula.
- Criação com quantidade igual a zero.
- Criação com quantidade negativa.
- Consulta de ordem por ID.
- Consulta de ordem inexistente.
- Listagem paginada.
- Filtragem de ordens.
- Consulta de dados provenientes de outros microsserviços.
- Atualização de status com sucesso.
- Atualização de ordem inexistente.
- Validação das respostas HTTP.

### Simulação de serviços externos

Os testes unitários utilizam Mockito para simular as dependências do OrderService, incluindo:

- ClientResponse.
- ProductResponse.
- OrderRepository.

Dessa forma, é possível validar as regras de negócio sem depender da execução real dos microsserviços externos.

### Cobertura de código

O JaCoCo é utilizado para acompanhar a cobertura dos testes automatizados.

Resultados de referência:

| Componente | Instruções | Ramificações |
|---|---:|---:|
| OrderService | 100% | 100% |
| OrderController | 100% | N/A |
| TokenService | 0% | N/A |
| Pacote service | 89% | 100% |
| Pacote config | 81% | N/A |
| **Cobertura geral** | **88%** | **100%** |

A cobertura considera as classes incluídas na configuração do JaCoCo, não representando a totalidade do código-fonte.

Os testes específicos do TokenService e o aprofundamento dos testes de integração entre microsserviços estão previstos como evoluções futuras.

### Executar os testes

```bash
mvn clean test
```

### Gerar relatório de cobertura

```bash
mvn clean verify
```

O relatório estará disponível em:

```text
target/jacoco-report/index.html
```

---

## 📚 Documentação da API

A documentação da API é disponibilizada através do Swagger/OpenAPI.

### Acesso direto ao microsserviço

```text
http://localhost:8084/swagger-ui/index.html
```

### Acesso através do API Gateway

```text
http://localhost:8080/swagger-ui/index.html
```

A documentação permite:

- Consultar os endpoints disponíveis.
- Visualizar os parâmetros das requisições.
- Consultar os modelos de entrada e saída.
- Visualizar os códigos de resposta HTTP.
- Executar requisições autenticadas utilizando JWT.

Para testar os endpoints protegidos, utilize a opção Authorize do Swagger e informe um Access Token válido.

---

## 🚀 Execução da aplicação

O microsserviço possui dois perfis principais de execução.

| Perfil | Banco de dados | Ambiente |
|---|---|---|
| DEV | H2 Database | Desenvolvimento local |
| PROD | PostgreSQL | Ambiente conteinerizado |

### Serviços necessários

| Serviço | Porta externa local |
|---|---:|
| API Gateway | 8080 |
| Keycloak | 8081 |
| msclients | 8082 |
| msproducts | 8083 |
| msorderservice | 8084 |
| Netflix Eureka | 8761 |

### Executar em ambiente de desenvolvimento

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Para utilizar todas as funcionalidades, os serviços dependentes devem estar disponíveis e corretamente configurados.

### Variáveis de ambiente

| Variável | Finalidade |
|---|---|
| SPRING_PROFILES_ACTIVE | Perfil de execução |
| DB_HOST | Endereço do PostgreSQL |
| DB_PORT | Porta do PostgreSQL |
| POSTGRES_USER | Usuário do banco de dados |
| POSTGRES_PASSWORD | Senha do banco de dados |
| KEYCLOAK_CLIENT_SECRET | Credencial do client utilizado na comunicação interna |

### Execução com Docker

A execução conteinerizada é realizada através do Docker Compose disponível na raiz do projeto.

Consulte o [README principal](../README.md) para verificar os requisitos, a configuração das variáveis de ambiente, a geração das imagens e a inicialização da infraestrutura completa.

---

## 💡 Decisões técnicas e trade-offs

### Comunicação síncrona com OpenFeign

A utilização do OpenFeign simplifica a comunicação HTTP entre os microsserviços e permite consultar informações atualizadas durante a criação das ordens.

Como consequência, a criação de uma ordem depende da disponibilidade dos serviços de clientes, produtos e autenticação.

Uma possível evolução é a utilização de mensageria para operações que possam ser processadas de forma assíncrona.

### Independência dos bancos de dados

O msorderservice possui seu próprio banco de dados, mantendo a independência da persistência em relação aos demais microsserviços.

Os dados de clientes e produtos são obtidos através das APIs responsáveis por essas informações.

### Armazenamento de informações históricas

O nome e documento do cliente, assim como o nome e preço unitário dos produtos, são armazenados na ordem de serviço.

Essa abordagem permite preservar as informações utilizadas no momento da criação da ordem, mesmo que os dados originais sejam alterados posteriormente.

### Autenticação via Client Credentials

A comunicação interna utiliza uma identidade própria do microsserviço, evitando a necessidade de encaminhar o token do usuário para todas as chamadas externas.

O token é solicitado durante as chamadas Feign autenticadas.

Uma possível melhoria é implementar o reaproveitamento do token até sua expiração, reduzindo requisições ao servidor de autenticação.

### Tratamento de falhas externas

As exceções provenientes do OpenFeign são tratadas de maneira centralizada, permitindo retornar respostas HTTP padronizadas.

A implementação atual não utiliza mecanismos específicos de Circuit Breaker ou fallback.

### Representação de valores monetários

Os valores monetários são representados utilizando Double no escopo atual do projeto.

Em uma evolução destinada a um ambiente financeiro real, a utilização de BigDecimal seria mais adequada para garantir precisão nos cálculos monetários.

### Identificação dos produtos

A consulta dos produtos durante a criação da ordem utiliza o nome informado.

Uma possível evolução é utilizar identificadores únicos, como ID ou SKU, evitando ambiguidades entre produtos com nomes semelhantes.

### Gerenciamento de estoque

O escopo atual contempla o cadastro de ordens e a consulta dos dados dos produtos.

A criação de uma ordem não realiza automaticamente a reserva ou a baixa de estoque no msproducts.

---

## 📈 Melhorias futuras

- Implementação de comunicação assíncrona utilizando RabbitMQ.
- Implementação de reserva e baixa de estoque.
- Implementação de regras de transição de status.
- Identificação de produtos através de ID ou SKU.
- Implementação de cache de tokens de acesso.
- Ampliação dos testes do TokenService.
- Ampliação dos testes de integração entre microsserviços.
- Implementação de observabilidade e monitoramento.

---

## 🎓 Conhecimentos demonstrados

Este microsserviço demonstra a aplicação prática dos seguintes conhecimentos:

- Programação orientada a objetos.
- Desenvolvimento de APIs REST.
- Arquitetura de microsserviços.
- Arquitetura em camadas.
- Injeção de dependências.
- Modelagem de entidades e relacionamentos JPA.
- Gerenciamento de transações.
- Paginação e filtragem de dados.
- DTOs e Bean Validation.
- Tratamento centralizado de exceções.
- Comunicação síncrona utilizando OpenFeign.
- Registro e descoberta de serviços com Netflix Eureka.
- Autenticação e autorização utilizando OAuth2 e JWT.
- Comunicação autenticada via Client Credentials.
- Testes unitários com múltiplas dependências.
- Testes de endpoints utilizando MockMvc.
- Cobertura de código utilizando JaCoCo.
- Conteinerização com Docker.
- Documentação de APIs utilizando Swagger/OpenAPI.

---

## ▶️ Executando o projeto

Para executar o microsserviço juntamente com os demais componentes da arquitetura, consulte as instruções disponíveis no README principal do projeto.

[Voltar ao README principal](../README.md)

---

## 📄 Licença

Este projeto está licenciado sob a licença MIT.

Consulte o arquivo [LICENSE](../LICENSE) para mais informações.

---

## 👨‍💻 Autor

**Rômulo Mota**

Desenvolvedor Backend Java

- GitHub: https://github.com/romulomotadev
- LinkedIn: https://www.linkedin.com/in/romulomotadev
