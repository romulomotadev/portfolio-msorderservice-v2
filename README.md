![Java](https://img.shields.io/badge/Java-25-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5%20%7C%204.1-green)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-Enabled-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Keycloak](https://img.shields.io/badge/Keycloak-OAuth2-red)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-green)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

# 📦 Order Service System

## 📌 Sobre o projeto

Sistema backend para gerenciamento de clientes, produtos, estoque e ordens de serviço, desenvolvido com Java, Spring Boot e arquitetura de microsserviços.

O projeto demonstra a aplicação prática de conceitos de desenvolvimento backend, integração entre serviços, segurança, persistência de dados, testes automatizados, documentação de APIs e conteinerização.

> **Status:** aplicação funcional, com ambientes DEV e PROD validados localmente. Documentação das APIs e dos microsserviços concluída. Guia de configuração do ambiente em evolução e deploy na AWS planejado.

---

## ✨ Principais funcionalidades

- Cadastro, consulta, atualização e exclusão de clientes.
- Gerenciamento de produtos e categorias.
- Consulta e atualização de estoque, com inicialização automática ao cadastrar um produto.
- Criação de ordens de serviço com consulta de clientes e produtos em outros microsserviços.
- Cálculo do valor total da ordem a partir do preço unitário e da quantidade dos itens.
- Consulta paginada de ordens, com filtros por status e nome do cliente, e atualização de status.
- Autenticação centralizada e autorização por permissões.
- Descoberta dinâmica de serviços e roteamento por API Gateway.
- Validação de dados, tratamento global de exceções e tratamento de falhas de comunicação.
- Documentação interativa das APIs com Swagger UI.

---

## 🛠️ Tecnologias

| Categoria | Tecnologias |
|---|---|
| Linguagem | Java 25 |
| Framework | Spring Boot 3.5 e 4.1 |
| Microsserviços | Spring Cloud 2025.0 e 2025.1 |
| Persistência | Spring Data JPA, Hibernate |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway, Spring WebFlux |
| Comunicação | OpenFeign |
| Segurança | Spring Security, OAuth2, JWT, Keycloak |
| Banco de dados | PostgreSQL 17, H2 |
| Validação | Jakarta Bean Validation |
| Testes | JUnit, Mockito, MockMvc |
| Cobertura | JaCoCo |
| Documentação | Swagger UI, OpenAPI 3, SpringDoc |
| Infraestrutura | Docker, Docker Compose |
| Build | Maven |
| Versionamento | Git, GitHub |
| Testes manuais | Postman, Swagger UI |

---

## 🧭 Arquitetura do sistema

O sistema é composto por três microsserviços de negócio e componentes de infraestrutura responsáveis pela descoberta de serviços, roteamento, segurança e persistência.

![diagram-msorderservice-architecture.png](docs/diagram-msorderservice-architecture.png)

### Componentes e documentação individual

| Componente | Responsabilidade | Documentação |
|---|---|---|
| Clients Service | Gerenciamento de clientes, documentos e endereços | [README](msclients/README.md) |
| Products Service | Gerenciamento de produtos, categorias e estoque | [README](msproducts/README.md) |
| Order Service | Gerenciamento de ordens de serviço e integração entre APIs | [README](msorderservice/README.md) |
| API Gateway | Roteamento, validação JWT e centralização do Swagger | [README](mscloudgateway/README.md) |
| Eureka Server | Registro e descoberta de instâncias dos serviços | [README](mseurekaserver/README.md) |
| Keycloak | Gerenciamento de identidades, autenticação e emissão de tokens | — |
| PostgreSQL | Persistência de dados das APIs e do Keycloak | — |

### Comunicação entre microsserviços

As requisições externas são encaminhadas pelo Gateway ao microsserviço correspondente. O Gateway utiliza o Eureka para localizar as instâncias disponíveis.

O Order Service utiliza OpenFeign para comunicação síncrona direta com Clients Service e Products Service, localizando as instâncias pelo nome do serviço. As chamadas internas não precisam passar pelo API Gateway.

Na criação de uma ordem de serviço, o Order Service:

1. Consulta o cliente pelo documento no Clients Service.
2. Consulta os produtos pelo nome no Products Service.
3. Utiliza os dados retornados pelos serviços, incluindo os preços cadastrados.
4. Calcula o valor total e registra a ordem com status inicial `CREATED`.

### Tratamento de falhas na comunicação

O Order Service possui tratamento centralizado de exceções do OpenFeign para retornar respostas HTTP padronizadas:

| Código | Cenário |
|---|---|
| 404 | Recurso não encontrado em outro serviço |
| 502 | Falha ou rejeição da requisição pelo serviço externo, conforme o tratamento implementado |
| 503 | Serviço indisponível |
| 504 | Timeout de comunicação identificado pelo handler |

---

## 📐 Modelagem de domínio e persistência

Os microsserviços de negócio utilizam arquitetura em camadas:

- **Controller:** exposição dos endpoints REST.
- **Service:** implementação das regras de negócio.
- **Repository:** acesso e persistência de dados.
- **Entities:** representação do modelo de domínio.
- **DTOs:** transporte, representação e validação dos dados.
- **Exception Handling:** tratamento global de exceções.

![diagram-msorderservice-entities.png](docs/diagram-msorderservice-entities.png)


### Separação dos dados

Cada domínio possui seu próprio banco de dados lógico no ambiente Docker:

| Banco | Responsabilidade |
|---|---|
| `clients_db` | Clientes, documentos e endereços |
| `products_db` | Produtos, categorias e estoque |
| `orderservice_db` | Ordens e itens |
| `keycloak_db` | Persistência do Keycloak |

Os quatro bancos compartilham uma única instância PostgreSQL no ambiente local conteinerizado. Não existem chaves estrangeiras entre bancos dos microsserviços.

Os dados de cliente e produto necessários à ordem são obtidos por chamadas REST e armazenados no domínio de ordens. Dessa forma, alterações posteriores nos dados de origem não modificam automaticamente as informações já registradas na ordem.

---

## 🔐 Segurança

A segurança é baseada em OAuth2 e JWT, utilizando Keycloak como Authorization Server e Spring Security nas aplicações.

### Authorization Server — Keycloak

- Gerenciamento de usuários, grupos e roles.
- Autenticação de usuários e emissão de tokens JWT.
- Autenticação de aplicações por Client Credentials.

### Resource Servers — Gateway e APIs

O API Gateway valida o token JWT das requisições protegidas. Os microsserviços de negócio também validam o token e aplicam as permissões específicas de seus recursos, a partir das roles do Keycloak.

| Microsserviço | Permissão de leitura | Permissão de escrita |
|---|---|---|
| Clients Service | `CLIENT_READ` | `CLIENT_WRITE` |
| Products Service | `PRODUCT_READ` | `PRODUCT_WRITE` |
| Order Service | `ORDER_READ` | `ORDER_WRITE` |

### Comunicação autenticada entre microsserviços

O Order Service utiliza o fluxo **Client Credentials** para obter um token próprio no Keycloak. Um interceptor do OpenFeign acrescenta o token ao cabeçalho HTTP das chamadas para Clients Service e Products Service.

```http
Authorization: Bearer <access_token>
```

Esse fluxo permite que aplicações se autentiquem sem depender diretamente das credenciais do usuário que iniciou a requisição.

---

## ⚙️ Perfis de execução

O projeto utiliza perfis Spring para separar as configurações dos ambientes.

| Configuração | DEV | PROD |
|---|---|---|
| Execução | IntelliJ / Maven | Docker Compose |
| Banco das APIs | H2 | PostgreSQL |
| Keycloak | Docker | Docker |
| Eureka | Local | Docker |
| Gateway | Local | Docker |

O perfil DEV é utilizado por padrão. No ambiente Docker, o perfil PROD é ativado por meio da variável de ambiente:

```yaml
environment:
  SPRING_PROFILES_ACTIVE: prod
```

> O perfil PROD representa o ambiente conteinerizado local. A publicação em AWS ainda não foi realizada.

---

## 🐳 Infraestrutura Docker

O Docker Compose é utilizado para executar de forma integrada as aplicações e os componentes de infraestrutura.

### Serviços e portas de acesso local

| Serviço | Porta externa |
|---|---|
| API Gateway | 8080 |
| Keycloak | 8081 |
| Clients Service | 8082 |
| Products Service | 8083 |
| Order Service | 8084 |
| Eureka Server | 8761 |
| PostgreSQL | 5433 |

### Pré-requisitos

- Java 25.
- Maven.
- Docker e Docker Compose.

### Clonar o repositório

```bash
git clone https://github.com/romulomotadev/portfolio-msorderservice-v2.git
cd portfolio-msorderservice-v2
```

### Preparar e executar o ambiente

Antes de iniciar os containers, é necessário:

1. Configurar as variáveis de ambiente e credenciais utilizadas pelo Docker Compose.
2. Preparar os bancos de dados lógicos do PostgreSQL e configurar o realm, clients e roles no Keycloak.
3. Gerar os arquivos JAR das aplicações com `mvn clean package`, no diretório de cada aplicação.
4. Construir as imagens Docker com os nomes e tags referenciados pelo Compose, de acordo com os Dockerfiles.

O guia detalhado de configuração do Keycloak e da preparação inicial do ambiente ainda está em elaboração.

Após preparar a infraestrutura e as imagens, execute no diretório que contém o arquivo Docker Compose:

```bash
docker compose up -d
```

| Operação | Comando |
|---|---|
| Verificar os containers | `docker compose ps` |
| Acompanhar os logs | `docker compose logs -f` |
| Parar o ambiente | `docker compose down` |

### Acesso local aos componentes

- API Gateway: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Eureka Dashboard: http://localhost:8761
- Keycloak: http://localhost:8081

---

## 🧪 Qualidade de software

O projeto utiliza testes automatizados para validar regras de negócio e comportamentos das aplicações.

- Testes unitários da camada Service com Mockito, incluindo simulação das respostas de serviços externos no Order Service.
- Testes da camada Repository e testes de integração.
- Testes de endpoints com MockMvc.
- Relatórios de cobertura de código com JaCoCo.
- Testes manuais de autenticação, autorização e dos ambientes DEV e PROD.

Para executar os testes de uma aplicação, acesse seu diretório e execute:

```bash
mvn clean test
```

Nos microsserviços de negócio com JaCoCo configurado, a geração do relatório ocorre durante o empacotamento:

```bash
mvn clean package
```

Relatório: `target/jacoco-report/index.html`.

A ampliação dos cenários de integração, especialmente do Order Service, permanece como melhoria futura.

---

## 📋 Documentação das APIs

As APIs possuem documentação interativa com Swagger UI, OpenAPI 3 e SpringDoc, incluindo endpoints, parâmetros, DTOs, exemplos, códigos HTTP e autenticação JWT.

### Swagger centralizado

**Acesso:** [Swagger UI — API Gateway](http://localhost:8080/swagger-ui/index.html)

A interface permite selecionar a documentação do microsserviço desejado, informar um Bearer Token JWT e executar requisições pelo Gateway, selecionando o servidor correspondente.

### Rotas pelo API Gateway

| Microsserviço | Rotas principais |
|---|---|
| Clients Service | `/msclients/clients` |
| Products Service | `/msproducts/products`, `/msproducts/category`, `/msproducts/stocks` |
| Order Service | `/msorderservice/orders` |

### Swagger individual

| Microsserviço | Swagger UI |
|---|---|
| Clients Service | [Acessar](http://localhost:8082/swagger-ui/index.html) |
| Products Service | [Acessar](http://localhost:8083/swagger-ui/index.html) |
| Order Service | [Acessar](http://localhost:8084/swagger-ui/index.html) |

A descrição detalhada das operações e das regras de negócio está disponível nos READMEs individuais e na documentação OpenAPI.

---

## 💡 Decisões técnicas e trade-offs

| Decisão | Benefício | Contrapartida |
|---|---|---|
| Arquitetura de microsserviços | Separação de responsabilidades e autonomia dos domínios | Maior complexidade de infraestrutura, integração e testes |
| Comunicação síncrona com OpenFeign | Integração direta e respostas imediatas | Dependência da disponibilidade dos serviços consultados |
| Keycloak e OAuth2 | Centralização de identidades e autenticação | Componente adicional de infraestrutura a configurar e manter |
| Bancos lógicos separados por serviço | Isolamento de dados e menor acoplamento entre os domínios | Consistência entre serviços exige estratégias próprias |
| Docker Compose | Execução integrada e reprodução do ambiente local | Não substitui uma estratégia de infraestrutura e orquestração para produção em maior escala |

---

## 🚀 Roadmap

### Implementação e documentação

- [x] Clients Service, Products Service e Order Service.
- [x] Eureka Server e API Gateway.
- [x] Integração síncrona com OpenFeign e tratamento de exceções.
- [x] Segurança com Keycloak.
- [x] Persistência com PostgreSQL e perfis DEV e PROD.
- [x] Testes automatizados iniciais e validação manual dos ambientes.
- [x] Docker e Docker Compose.
- [x] Swagger/OpenAPI individual e centralizado no Gateway.
- [x] Validação do Swagger em DEV e PROD.
- [x] Documentação individual dos microsserviços.
- [x] Diagrama de arquitetura e diagrama de entidades.

### Próximas etapas

- [ ] Guia completo de configuração inicial do ambiente e do Keycloak.
- [ ] Disponibilização das collections do Postman.
- [ ] Deploy na AWS.

### Melhorias futuras

- [ ] Ampliação dos testes de integração.
- [ ] Comunicação assíncrona com RabbitMQ.
- [ ] Pipeline CI/CD.
- [ ] Observabilidade e monitoramento.

---

## 📄 Licença

Este projeto está licenciado sob a [licença MIT](LICENSE).

---

## 👨‍💻 Autor

**Rômulo Mota**

Desenvolvedor Backend Java Júnior, com foco em Java, Spring Boot, APIs REST e microsserviços.

- [LinkedIn](https://linkedin.com/in/romulomotadev)
- [GitHub](https://github.com/romulomotadev)
