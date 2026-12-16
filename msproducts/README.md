
# Products Service — msproducts

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Coverage](https://img.shields.io/badge/Coverage-96%25-brightgreen)
![License](https://img.shields.io/badge/License-MIT-green)

## 📌 Sobre o projeto

O Products Service é um microsserviço responsável pelo gerenciamento de produtos, categorias e estoques.

Faz parte do Sistema de Gerenciamento de Ordens de Serviço, desenvolvido utilizando uma arquitetura de microsserviços com Java e Spring Boot.

Disponibiliza uma API REST utilizada para operações de cadastro, consulta, atualização e exclusão de produtos e categorias, além do gerenciamento de estoque.

Também fornece informações sobre produtos ao Order Service por meio de comunicação síncrona utilizando OpenFeign.

---

## 🚀 Principais funcionalidades

- Cadastro, consulta, atualização e exclusão de produtos.
- Cadastro, consulta, atualização e exclusão de categorias.
- Associação de produtos a categorias.
- Criação automática de estoque ao cadastrar um produto.
- Consulta e atualização de estoque.
- Busca de produtos por ID, nome e SKU.
- Busca de produtos por categoria.
- Filtro de produtos ativos e inativos.
- Paginação e ordenação de produtos.
- Validação de dados utilizando Bean Validation.
- Tratamento global de exceções.
- Autenticação e autorização utilizando Keycloak e JWT.
- Documentação da API utilizando Swagger/OpenAPI.
- Testes automatizados e relatório de cobertura com JaCoCo.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação |
| Spring Boot 4.1.0 | Desenvolvimento da aplicação |
| Spring MVC | Desenvolvimento da API REST |
| Spring Data JPA | Acesso e persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| Spring Security | Segurança da aplicação |
| OAuth2 Resource Server | Validação de tokens JWT |
| Keycloak | Autenticação e gerenciamento de permissões |
| Spring Cloud 2025.1.2 | Integração com a arquitetura de microsserviços |
| Netflix Eureka | Registro e descoberta de serviços |
| PostgreSQL | Banco de dados de produção |
| H2 | Banco de dados de desenvolvimento e testes |
| Bean Validation | Validação de dados |
| Lombok | Redução de código repetitivo |
| Swagger/OpenAPI 3.2.1 | Documentação da API (Springdoc) |
| JUnit | Testes automatizados |
| Mockito | Simulação de dependências |
| MockMvc | Testes da camada web |
| JaCoCo 0.8.15 | Cobertura de testes |
| Maven | Gerenciamento de dependências e build |
| Docker | Conteinerização da aplicação |

---

## 📂 Estrutura do projeto

```text
msproducts/
├── src/
│   ├── main/
│   │   ├── java/github/romulomotadev/msproducts/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   │   └── error/
│   │   │   ├── entities/
│   │   │   ├── exception/
│   │   │   │   ├── exceptions/
│   │   │   │   └── handler/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── MsproductsApplication.java
│   │   └── resources/
│   └── test/
│       └── java/github/romulomotadev/msproducts/
│           ├── controller/
│           ├── factory/
│           ├── repository/
│           └── service/
├── Dockerfile
├── pom.xml
└── README.md
```

### Responsabilidades das camadas

| Camada | Responsabilidade |
|---|---|
| Controller | Recebimento de requisições HTTP |
| Service | Regras de negócio e gerenciamento de transações |
| Repository | Acesso ao banco de dados |
| Entities | Representação das entidades persistidas |
| DTO | Transferência e validação de dados |
| Exception | Exceções personalizadas e tratamento global |
| Config | Configurações de segurança e documentação |
| Factory | Criação de objetos para testes |

---

## 🗃️ Modelagem de dados

O microsserviço possui três entidades principais.

### Category

Responsável pelo agrupamento dos produtos.

| Atributo | Tipo |
|---|---|
| id | Long |
| name | String |
| products | List\<Product> |

### Product

Responsável pelas informações comerciais dos produtos.

| Atributo | Tipo |
|---|---|
| id | Long |
| name | String |
| description | String |
| sku | String |
| price | Double |
| active | Boolean |
| category | Category |
| stock | Stock |
| createdAt | Instant |
| updatedAt | Instant |

### Stock

Responsável pelo controle das quantidades em estoque.

| Atributo | Tipo |
|---|---|
| id | Long |
| quantity | Integer |
| minQuantity | Integer |
| product | Product |

### Relacionamentos

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : possui
    PRODUCT ||--|| STOCK : possui

    CATEGORY {
        Long id PK
        String name UK
    }

    PRODUCT {
        Long id PK
        String name
        String description
        String sku UK
        Double price
        Boolean active
        Long category_id FK
        Instant createdAt
        Instant updatedAt
    }

    STOCK {
        Long id PK
        Integer quantity
        Integer minQuantity
        Long product_id FK
    }
```

- Category e Product: relacionamento One-to-Many.
- Product e Category: relacionamento Many-to-One.
- Product e Stock: relacionamento One-to-One.
- O estoque é persistido juntamente com o produto utilizando CascadeType.ALL.
- As datas de criação e atualização são gerenciadas utilizando @PrePersist e @PreUpdate.

---

## 📦 DTOs

A aplicação utiliza DTOs para evitar a exposição direta das entidades e controlar os dados recebidos e retornados pela API.

| DTO | Responsabilidade |
|---|---|
| CategoryDto | Transferência de dados de categorias |
| ProductDto | Retorno dos dados do produto com sua categoria |
| ProductMinDto | Cadastro e atualização de produtos utilizando o ID da categoria |
| StockDto | Consulta e atualização das informações de estoque |
| CustomErrorDto | Padronização das respostas de erro |
| ValidateErrorDto | Respostas de erros de validação |
| FieldMessageDto | Identificação dos campos com erros de validação |

---

## 📋 Validações e regras de negócio

### Categorias

- O nome da categoria é obrigatório.
- Não é permitido cadastrar categorias com nomes duplicados.
- Não é permitido atualizar uma categoria utilizando um nome já cadastrado.
- Atualizações que mantenham o próprio nome da categoria também são rejeitadas intencionalmente.
- A exclusão de categorias deve respeitar as restrições de integridade do banco de dados.

### Produtos

- Nome, descrição e SKU são obrigatórios.
- O SKU deve ser único.
- O preço deve ser positivo.
- O status do produto deve ser informado.
- O produto deve estar associado a uma categoria existente.
- Ao cadastrar um produto, seu estoque é criado automaticamente.
- A quantidade inicial e a quantidade mínima do estoque são iniciadas com zero.

### Estoque

- A quantidade em estoque não pode ser negativa.
- A quantidade mínima não pode ser negativa.
- É permitido atualizar o estoque com quantidade zero.
- A consulta e atualização individual do estoque são realizadas utilizando o ID do produto associado.

---

## 🌐 Endpoints

### Categorias

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| POST | `/category` | Cadastrar categoria | 201 |
| GET | `/category` | Listar categorias | 200 |
| GET | `/category/{id}` | Buscar categoria por ID | 200 |
| GET | `/category/search?name=` | Buscar categorias por nome | 200 |
| PUT | `/category/{id}` | Atualizar categoria | 200 |
| DELETE | `/category/{id}` | Excluir categoria | 204 |

### Produtos

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| POST | `/products` | Cadastrar produto | 201 |
| GET | `/products` | Listar produtos com paginação | 200 |
| GET | `/products/{id}` | Buscar produto por ID | 200 |
| GET | `/products/sku?sku=` | Buscar produto por SKU | 200 |
| GET | `/products/name?name=` | Buscar produto por nome | 200 |
| GET | `/products/search?name=` | Pesquisar produtos por nome | 200 |
| GET | `/products/category?category=` | Buscar produtos por categoria | 200 |
| GET | `/products/status?active=` | Filtrar produtos por status | 200 |
| PUT | `/products/{id}` | Atualizar produto | 200 |
| DELETE | `/products/{id}` | Excluir produto | 204 |

### Estoques

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| GET | `/stocks` | Listar estoques | 200 |
| GET | `/stocks/{id}` | Buscar estoque pelo ID do produto | 200 |
| PUT | `/stocks/{id}` | Atualizar estoque pelo ID do produto | 200 |

### Paginação e ordenação

Os endpoints de listagem paginada de produtos utilizam Pageable e Page do Spring Data.

Exemplo:

```http
GET /products?page=0&size=10&sort=name,asc
```

| Parâmetro | Descrição |
|---|---|
| page | Número da página, iniciando em zero |
| size | Quantidade de registros por página |
| sort | Campo e direção da ordenação |

---

## 📝 Exemplos de requisições

### Cadastro de categoria

```http
POST /category
```

```json
{
  "name": "Processador"
}
```

### Cadastro de produto

```http
POST /products
```

```json
{
  "name": "Intel Core i5 12400F",
  "description": "Alto desempenho, 6 núcleos e 12 threads",
  "sku": "PROD-001",
  "price": 699.00,
  "active": true,
  "categoryId": 1
}
```

A categoria informada deve existir previamente no banco de dados.

### Atualização de estoque

```http
PUT /stocks/1
```

```json
{
  "quantity": 100,
  "minQuantity": 10
}
```

O identificador informado na URL corresponde ao ID do produto.

---

## 🔐 Segurança

O microsserviço atua como um OAuth2 Resource Server, utilizando Spring Security para validar tokens JWT emitidos pelo Keycloak.

O Keycloak é responsável pelo gerenciamento de usuários, autenticação e permissões.

A autorização é realizada com base nas authorities extraídas do token JWT pelo KeycloakJwtConverter.

### Permissões

| Permissão | Operações |
|---|---|
| PRODUCT_READ | Consultar produtos, categorias e estoques |
| PRODUCT_WRITE | Cadastrar, atualizar e excluir produtos e categorias, além de atualizar estoques |

### Controle de acesso

| Método HTTP | Permissão necessária |
|---|---|
| GET | PRODUCT_READ |
| POST | PRODUCT_WRITE |
| PUT | PRODUCT_WRITE |
| DELETE | PRODUCT_WRITE |

As rotas da documentação Swagger/OpenAPI possuem acesso público. A execução dos endpoints protegidos exige um token JWT válido com a permissão correspondente.

Exemplo de cabeçalho:

```http
Authorization: Bearer <access_token>
```

---

## ⚠️ Tratamento de exceções

O tratamento de exceções é centralizado utilizando @ControllerAdvice e @ExceptionHandler.

| Código HTTP | Descrição |
|---|---|
| 400 Bad Request | Dados inválidos |
| 401 Unauthorized | Autenticação ausente ou inválida |
| 403 Forbidden | Permissão insuficiente |
| 404 Not Found | Recurso não encontrado |
| 409 Conflict | Dados duplicados ou violação de integridade |

### Exceções tratadas

- ResourceNotFoundException
- DataDuplicateException
- DataIntegrityViolationException
- MethodArgumentNotValidException

Exemplo de resposta:

```json
{
  "timestamp": "2026-12-14T12:00:00Z",
  "status": 404,
  "error": "Category not found",
  "path": "/category/99"
}
```

---

## 🧪 Testes automatizados

O microsserviço possui testes automatizados utilizando JUnit, Mockito, MockMvc e Spring Boot Test.

### Testes unitários — Service

- CategoryServiceTests
- ProductServiceTests
- StockServiceTests

### Testes da camada web — Controller

- CategoryControllerTests
- ProductControllerTests
- StockControllerTests

### Testes de persistência — Repository

- CategoryRepositoryTests
- ProductRepositoryTests

### Testes de integração

- ProductIntegrationTests

### Cobertura de testes — JaCoCo

| Camada | Instruções | Ramificações |
|---|---|---|
| Controller | 100% | N/A |
| Service | 95% | 85% |
| Total | 96% | 85% |

O relatório considera as classes incluídas na configuração do JaCoCo, com foco nas camadas Controller e Service.

As classes de configuração, entidades, DTOs, exceções e inicialização da aplicação são excluídas do cálculo de cobertura.

### Executar os testes

```bash
mvn clean test
```

### Gerar relatório de cobertura

```bash
mvn clean verify
```

O relatório HTML será disponibilizado em:

```text
target/jacoco-report/index.html
```

---

## ⚙️ Perfis de execução

A aplicação possui perfis separados para desenvolvimento e produção.

| Configuração | DEV | PROD |
|---|---|---|
| Banco de dados | H2 | PostgreSQL |
| Execução | Local | Docker |
| Porta de acesso local | 8083 | 8083 |
| Service Discovery | Eureka | Eureka |
| Autenticação | Keycloak | Keycloak |

O perfil PROD utiliza variáveis de ambiente para configuração das credenciais e conexão com o banco de dados.

---

## 📖 Documentação da API

A documentação foi desenvolvida utilizando Swagger/OpenAPI e disponibiliza:

- Descrição dos endpoints.
- Exemplos de requisições e respostas.
- Documentação dos DTOs.
- Códigos de resposta HTTP.
- Autenticação utilizando Bearer Token.
- Execução interativa das requisições.
- Parâmetros de paginação e ordenação.

### Acesso individual

http://localhost:8083/swagger-ui/index.html

### Acesso centralizado pelo API Gateway

http://localhost:8080/swagger-ui/index.html

Selecione Products Service na documentação centralizada para acessar os endpoints do microsserviço.

---

## 🧠 Decisões técnicas e trade-offs

### Arquitetura em camadas

Separação das responsabilidades entre Controller, Service e Repository, facilitando a manutenção e os testes da aplicação.

### Utilização de DTOs

Os DTOs permitem controlar os dados expostos pela API e separar o contrato HTTP das entidades persistidas.

### Criação automática de estoque

O estoque é criado juntamente com o produto, garantindo que todo produto cadastrado pela API possua seu registro de estoque associado.

### Gerenciamento de transações

As operações de escrita utilizam @Transactional.

As operações de consulta utilizam @Transactional(readOnly = true), indicando que são destinadas à leitura e mantendo o contexto de persistência durante a conversão para DTOs.

### Integridade dos dados

A aplicação utiliza validações na camada de serviço e restrições de unicidade no banco de dados para evitar inconsistências.

### Paginação

A paginação foi implementada nas consultas de produtos para limitar a quantidade de registros retornados e facilitar o crescimento da base de dados.

### Representação de valores monetários

Atualmente, os preços são representados utilizando Double.

Em um cenário comercial que exija maior precisão monetária, a utilização de BigDecimal seria mais adequada.

### Segurança centralizada

A autenticação é delegada ao Keycloak, enquanto o microsserviço permanece responsável pela validação dos tokens e autorização das operações.

### Comunicação entre microsserviços

O Products Service disponibiliza endpoints REST consumidos pelo Order Service, permitindo a consulta de informações de produtos sem acesso direto ao banco de dados de outro microsserviço.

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

