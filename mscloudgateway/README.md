
# 🌐 Cloud Gateway — API Gateway

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.0-green)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.0.0-green)
![WebFlux](https://img.shields.io/badge/Spring-WebFlux-green)
![Keycloak](https://img.shields.io/badge/Keycloak-OAuth2-blue)
![Docker](https://img.shields.io/badge/Docker-Container-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📖 Sobre o microsserviço

O **mscloudgateway** é o componente responsável por atuar como ponto de entrada centralizado para as requisições externas destinadas aos microsserviços da aplicação.

Desenvolvido utilizando Spring Cloud Gateway e Spring WebFlux, permite o roteamento dinâmico das requisições, a validação de tokens JWT e a centralização da documentação das APIs.

Este componente faz parte do projeto **Sistema de Gerenciamento de Ordens de Serviço**, desenvolvido utilizando uma arquitetura de microsserviços com Java e Spring Boot.

Para mais informações sobre a arquitetura geral, configuração e execução do ambiente completo, consulte o [README principal](../README.md).

---

## 🎯 Funcionalidades

- Ponto de entrada centralizado para as APIs.
- Roteamento dinâmico de requisições HTTP.
- Integração com Netflix Eureka.
- Registro e descoberta automática de serviços.
- Balanceamento de carga entre instâncias disponíveis.
- Autenticação utilizando JWT.
- Integração com Keycloak.
- Processamento reativo e não bloqueante de requisições.
- Centralização da documentação Swagger/OpenAPI.
- Configuração de perfis DEV e PROD.
- Execução em ambiente conteinerizado utilizando Docker.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação |
| Spring Boot 3.5.0 | Desenvolvimento da aplicação |
| Spring Cloud 2025.0.0 | Infraestrutura de microsserviços |
| Spring Cloud Gateway | Roteamento de requisições |
| Spring WebFlux | Processamento reativo |
| Spring Security | Segurança da aplicação |
| OAuth2 Resource Server | Validação de tokens JWT |
| Keycloak | Servidor de autenticação e autorização |
| Netflix Eureka Client | Registro e descoberta de serviços |
| SpringDoc OpenAPI 2.8.9 | Centralização da documentação das APIs |
| Maven | Gerenciamento de dependências e build |
| Docker | Conteinerização da aplicação |

---

## 🏗️ Arquitetura

O API Gateway atua como intermediário entre os consumidores externos e os microsserviços responsáveis pelas regras de negócio.

```mermaid
flowchart TD
    U[Consumidor da API]
    G[API Gateway]
    K[Keycloak]
    E[Netflix Eureka]
    C[msclients]
    P[msproducts]
    O[msorderservice]

    U -->|Requisição HTTP + JWT| G
    U -->|Obtenção do token| K
    G -.->|Consulta de chaves públicas| K
    G <-->|Registro e descoberta| E

    G -->|Roteamento| C
    G -->|Roteamento| P
    G -->|Roteamento| O

    C -.->|Registro| E
    P -.->|Registro| E
    O -.->|Registro| E
```

O Gateway não possui banco de dados próprio e não executa regras de negócio.

Suas principais responsabilidades são o roteamento das requisições, a autenticação dos consumidores e a integração com a infraestrutura de descoberta de serviços.

---

## 📂 Estrutura do projeto

```text
mscloudgateway/
├── src/
│   └── main/
│       ├── java/
│       │   └── github/romulomotadev/mscloudgateway/
│       │       ├── config/
│       │       │   └── SecurityConfig.java
│       │       └── MscloudgatewayApplication.java
│       └── resources/
│           ├── application.yml
│           ├── application-dev.yml
│           └── application-prod.yml
├── Dockerfile
├── pom.xml
└── README.md
```

### Responsabilidade dos componentes

| Componente | Responsabilidade |
|---|---|
| SecurityConfig | Configuração da autenticação e segurança reativa |
| MscloudgatewayApplication | Inicialização da aplicação |
| application.yml | Configurações compartilhadas entre os ambientes |
| application-dev.yml | Configurações do ambiente de desenvolvimento |
| application-prod.yml | Configurações do ambiente conteinerizado |
| Dockerfile | Definição da imagem Docker |

---

## 🔄 Roteamento e descoberta de serviços

O roteamento das requisições é realizado dinamicamente através da integração entre Spring Cloud Gateway e Netflix Eureka.

A configuração de descoberta automática permite criar rotas com base nos serviços registrados no Eureka.

```yaml
spring:
  cloud:
    gateway:
      server:
        webflux:
          discovery:
            locator:
              enabled: true
              lower-case-service-id: true
```

### Configurações

| Propriedade | Finalidade |
|---|---|
| enabled | Habilita a criação dinâmica de rotas |
| lower-case-service-id | Utiliza identificadores dos serviços em letras minúsculas |

O Gateway consulta o registro de serviços para identificar as instâncias disponíveis e encaminhar as requisições ao destino correspondente.

A descoberta automática utiliza o mecanismo de balanceamento de carga do Spring Cloud para selecionar instâncias disponíveis de um serviço.

### Rotas disponíveis

| Rota através do Gateway | Microsserviço | Endpoint interno |
|---|---|---|
| /msclients/clients | msclients | /clients |
| /msproducts/products | msproducts | /products |
| /msproducts/category | msproducts | /category |
| /msproducts/stocks | msproducts | /stocks |
| /msorderservice/orders | msorderservice | /orders |

O prefixo correspondente ao nome do microsserviço é utilizado para identificar o destino da requisição e removido durante o encaminhamento.

### Exemplo de roteamento

Requisição externa:

```http
GET http://localhost:8080/msclients/clients/1
Authorization: Bearer <access_token>
```

Endpoint interno de destino:

```http
GET /clients/1
```

O consumidor não precisa conhecer diretamente o endereço ou a porta da instância responsável pelo atendimento da requisição.

---

## 🔐 Segurança

A segurança é implementada utilizando Spring Security, OAuth2 Resource Server e Keycloak.

O Gateway atua como Resource Server, validando os tokens JWT recebidos antes de encaminhar as requisições aos microsserviços protegidos.

### Configuração de segurança reativa

A configuração utiliza os componentes:

- SecurityWebFilterChain.
- ServerHttpSecurity.
- OAuth2 Resource Server.
- JWT Authentication.

Diferentemente dos microsserviços desenvolvidos utilizando Spring Web MVC, o Gateway utiliza a infraestrutura de segurança reativa do Spring WebFlux.

### Fluxo de autenticação

```mermaid
sequenceDiagram
    participant U as Consumidor da API
    participant K as Keycloak
    participant G as API Gateway
    participant M as Microsserviço

    U->>K: Solicita Access Token
    K-->>U: JWT

    U->>G: Requisição HTTP com Bearer Token
    G->>G: Valida JWT

    alt Token válido
        G->>M: Encaminha requisição com JWT
        M->>M: Valida JWT e authorities

        alt Permissão suficiente
            M-->>G: Resposta da operação
            G-->>U: Resposta HTTP
        else Permissão insuficiente
            M-->>G: HTTP 403 Forbidden
            G-->>U: HTTP 403 Forbidden
        end
    else Token ausente ou inválido
        G-->>U: HTTP 401 Unauthorized
    end
```

### Separação entre autenticação e autorização

| Responsabilidade | Gateway | Microsserviços |
|---|---|---|
| Validação do JWT | Sim | Sim |
| Exigência de autenticação | Sim | Sim |
| Autorização por authorities específicas | Não | Sim |
| Roteamento de requisições | Sim | Não |
| Execução de regras de negócio | Não | Sim |

O Gateway é responsável por exigir autenticação nas rotas protegidas.

A autorização específica de cada operação é realizada pelos respectivos microsserviços, utilizando as authorities definidas no Keycloak.

Essa abordagem evita a duplicação das regras de autorização no Gateway e nos microsserviços.

### Rotas públicas

Os endpoints necessários para disponibilização do Swagger e da documentação OpenAPI possuem acesso público.

```text
/swagger-ui.html
/swagger-ui/**
/v3/api-docs
/v3/api-docs/**
/v3/api-docs.yaml
/msclients/v3/api-docs
/msproducts/v3/api-docs
/msorderservice/v3/api-docs
```

As demais requisições exigem autenticação.

O acesso público à documentação não permite executar operações protegidas sem um token válido e as permissões necessárias.

---

## 📚 Documentação centralizada das APIs

O Gateway disponibiliza uma interface Swagger centralizada, permitindo acessar as documentações dos microsserviços em um único endereço.

### Endereço de acesso

```text
http://localhost:8080/swagger-ui.html
```

### APIs disponíveis

| Documentação | Endpoint OpenAPI |
|---|---|
| Clients Service API | /msclients/v3/api-docs |
| Products Service API | /msproducts/v3/api-docs |
| Order Service API | /msorderservice/v3/api-docs |

A seleção da API desejada pode ser realizada diretamente através da interface Swagger.

### Configuração

```yaml
springdoc:
  swagger-ui:
    path: /swagger-ui.html
    disable-swagger-default-url: true
    urls:
      - name: Clients Service API
        url: /msclients/v3/api-docs

      - name: Products Service API
        url: /msproducts/v3/api-docs

      - name: Order Service API
        url: /msorderservice/v3/api-docs
```

Cada microsserviço permanece responsável pela geração e manutenção de sua própria documentação OpenAPI.

O Gateway centraliza o acesso a essas documentações.

---

## ⚙️ Perfis de execução

A aplicação possui dois perfis principais de execução.

| Perfil | Ambiente |
|---|---|
| DEV | Desenvolvimento local |
| PROD | Ambiente conteinerizado utilizando Docker |

O perfil DEV é utilizado como padrão quando nenhum outro perfil é informado.

### Configurações por ambiente

| Configuração | DEV | PROD local |
|---|---|---|
| Porta do Gateway | 8080 | 8080 |
| Eureka Server | localhost:8761 | eureka:8761 |
| Keycloak JWK | localhost:8081 | keycloak:8080 |
| JWT Issuer | localhost:8081 | localhost:8081 |
| Realm | PORTFOLIO_REALM | PORTFOLIO_REALM |

### Issuer URI e JWK Set URI

A configuração de segurança utiliza duas propriedades principais:

| Propriedade | Responsabilidade |
|---|---|
| issuer-uri | Identifica o emissor esperado do JWT |
| jwk-set-uri | Define o endereço utilizado para obter as chaves públicas de validação da assinatura |

No ambiente conteinerizado local, o endereço interno do Keycloak é utilizado para obter as chaves públicas.

O issuer permanece correspondente ao endereço configurado como emissor dos tokens.

Os endereços deverão ser adaptados durante a implantação em um ambiente externo, como a AWS.

---

## 🚀 Execução da aplicação

### Pré-requisitos

- Java 25.
- Maven.
- Netflix Eureka Server.
- Keycloak configurado.
- Microsserviços registrados no Eureka.

### Executar em ambiente de desenvolvimento

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

O Gateway estará disponível em:

```text
http://localhost:8080
```

### Gerar o artefato da aplicação

```bash
mvn clean package
```

### Gerar imagem Docker

Execute o comando no diretório do mscloudgateway:

```bash
docker build -t mscloudgateway:1.0 .
```

O Dockerfile utiliza uma imagem base Eclipse Temurin com Java 25 JRE e o arquivo JAR previamente gerado pelo Maven.

### Execução com Docker Compose

A execução conteinerizada é realizada através do Docker Compose disponível na raiz do projeto.

O perfil PROD é ativado através da variável de ambiente:

```text
SPRING_PROFILES_ACTIVE=prod
```

Consulte o [README principal](../README.md) para verificar a configuração e inicialização da infraestrutura completa.

---

## 🧪 Validação funcional

A validação do Gateway é realizada através de requisições HTTP e da interface Swagger.

### Cenários de validação

| Cenário | Resultado esperado |
|---|---|
| Acesso ao Swagger sem autenticação | Permitido |
| Consulta das documentações OpenAPI | Permitido |
| Requisição protegida sem JWT | HTTP 401 |
| Requisição com JWT inválido | HTTP 401 |
| Consulta com JWT válido e authority adequada | HTTP 200 |
| Requisição com JWT válido e authority insuficiente | HTTP 403 |
| Registro do Gateway no Eureka | Instância disponível |
| Roteamento para msclients | Encaminhamento correto |
| Roteamento para msproducts | Encaminhamento correto |
| Roteamento para msorderservice | Encaminhamento correto |

A implementação atual não possui uma suíte específica de testes automatizados para o Gateway.

A implementação de testes reativos utilizando WebTestClient está prevista como evolução futura.

---

## 💡 Decisões técnicas e trade-offs

### Arquitetura reativa

A utilização do Spring Cloud Gateway com Spring WebFlux permite trabalhar com processamento reativo e não bloqueante de requisições.

Essa abordagem é adequada à responsabilidade do Gateway, que atua principalmente no encaminhamento de requisições HTTP.

Os microsserviços responsáveis pelas regras de negócio utilizam Spring Web MVC, não sendo necessário que toda a arquitetura utilize programação reativa.

### Roteamento dinâmico

A descoberta automática de serviços através do Eureka reduz a necessidade de configurar manualmente as rotas.

Como consequência, outros serviços registrados podem se tornar acessíveis através do Gateway.

Em um ambiente de produção real, rotas explícitas ou restrições de descoberta podem oferecer maior controle sobre os serviços expostos externamente.

### Autenticação centralizada e autorização descentralizada

O Gateway exige autenticação nas requisições protegidas, enquanto os microsserviços permanecem responsáveis pelas regras específicas de autorização.

Essa abordagem mantém a independência dos serviços e evita concentrar todas as regras de acesso em um único componente.

### Centralização do Swagger

A documentação centralizada facilita a exploração e utilização das APIs, evitando a necessidade de acessar individualmente cada microsserviço.

Em ambientes de produção, o acesso à documentação pode ser restringido conforme os requisitos de segurança.

### Independência das versões do Spring Boot

O Gateway utiliza Spring Boot 3.5.0 e Spring Cloud 2025.0.0, enquanto outros componentes utilizam versões diferentes.

Como os serviços são aplicações independentes que se comunicam através de HTTP, não existe a necessidade de utilizar exatamente a mesma versão do framework em todos os componentes.

A compatibilidade entre Java, Spring Boot e Spring Cloud deve ser considerada individualmente em cada aplicação.

### Conteinerização

O Dockerfile utiliza um arquivo JAR previamente compilado, mantendo o processo de construção da imagem simples.

Uma possível evolução é utilizar Multi-stage Build para integrar a compilação e a construção da imagem Docker.

---

## 📈 Melhorias futuras

- Implementação de testes automatizados utilizando WebTestClient.
- Restrição dos serviços expostos pelo roteamento dinâmico.
- Configuração de CORS conforme os requisitos dos consumidores.
- Implementação de observabilidade e monitoramento.
- Implementação de rastreamento distribuído.
- Configuração de HTTPS no ambiente externo.

---

## 🎓 Conhecimentos demonstrados

Este componente demonstra a aplicação prática dos seguintes conhecimentos:

- Arquitetura de microsserviços.
- Padrão arquitetural API Gateway.
- Spring Cloud Gateway.
- Fundamentos de programação reativa.
- Spring WebFlux.
- Roteamento dinâmico.
- Registro e descoberta de serviços.
- Fundamentos de balanceamento de carga.
- Spring Security.
- OAuth2 Resource Server.
- Autenticação utilizando JWT.
- Integração com Keycloak.
- Separação entre autenticação e autorização.
- Centralização da documentação Swagger/OpenAPI.
- Configuração de múltiplos ambientes.
- Conteinerização utilizando Docker.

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
