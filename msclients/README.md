![Java](https://img.shields.io/badge/Java-25-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-blue)
![Keycloak](https://img.shields.io/badge/Keycloak-OAuth2-red)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-green)
![Coverage](https://img.shields.io/badge/Service%20%26%20Controller%20Coverage-100%25-brightgreen)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](../LICENSE)

# 👥 Clients Service

[⬅ Voltar ao projeto principal](../README.md)

## 📌 Sobre o microsserviço

Microsserviço responsável pelo gerenciamento de clientes, pessoas físicas e jurídicas e seus respectivos endereços.

Integra o sistema Order Service System, disponibilizando informações de clientes para a criação de ordens de serviço.

Foi desenvolvido utilizando Java, Spring Boot e arquitetura em camadas, com persistência de dados, segurança, validações, tratamento global de exceções e testes automatizados.

---

## ✨ Principais funcionalidades

- Cadastro de clientes.
- Consulta de clientes por ID.
- Consulta de clientes por documento.
- Listagem de clientes.
- Atualização de dados cadastrais.
- Exclusão de clientes.
- Cadastro de pessoas físicas e jurídicas.
- Gerenciamento de múltiplos endereços por cliente.
- Controle de duplicidade de e-mail e documento.
- Autenticação e autorização utilizando JWT.
- Registro e descoberta de serviços através do Eureka.
- Documentação interativa com Swagger/OpenAPI.
- Testes automatizados.

---

## 🛠️ Tecnologias

| Categoria | Tecnologias |
|---|---|
| Linguagem | Java 25 |
| Framework | Spring Boot 4.1.0 |
| Microsserviços | Spring Cloud 2025.1.2 |
| API REST | Spring Web MVC |
| Persistência | Spring Data JPA, Hibernate |
| Banco de dados | PostgreSQL, H2 |
| Segurança | Spring Security, OAuth2, JWT, Keycloak |
| Validação | Jakarta Bean Validation |
| Service Discovery | Netflix Eureka Client |
| Documentação | Swagger UI, OpenAPI 3, SpringDoc 3.2.1 |
| Testes | JUnit, Mockito, MockMvc, Spring Security Test |
| Cobertura | JaCoCo 0.8.15 |
| Produtividade | Lombok |
| Build | Maven |
| Infraestrutura | Docker |

---

## 📐 Arquitetura e organização

O microsserviço utiliza arquitetura em camadas, mantendo a separação entre exposição dos recursos, regras de negócio e persistência de dados.

### Fluxo de uma requisição

```text
HTTP Request
     |
     v
Spring Security
     |
     v
ClientController
     |
     v
ClientService
     |
     v
ClientRepository
     |
     v
Database
```

Os DTOs são utilizados para transportar dados entre as camadas e representar as informações recebidas e retornadas pela API.

### Estrutura de pacotes

```text
src/
├── main/
│   ├── java/
│   │   └── github.romulomotadev.msclients/
│   │       ├── config/
│   │       │   ├── KeycloakJwtConverter
│   │       │   ├── OpenAPIConfig
│   │       │   └── SecurityConfig
│   │       ├── controller/
│   │       │   └── ClientController
│   │       ├── dto/
│   │       │   ├── error/
│   │       │   │   ├── CustomErrorDto
│   │       │   │   ├── FieldMessageDto
│   │       │   │   └── ValidateErrorDto
│   │       │   ├── AddressDto
│   │       │   ├── ClientDto
│   │       │   └── PersonDto
│   │       ├── entities/
│   │       │   ├── Address
│   │       │   ├── Client
│   │       │   ├── Person
│   │       │   └── Type
│   │       ├── exception/
│   │       │   ├── exceptions/
│   │       │   │   ├── DuplicateResourceException
│   │       │   │   └── ResourceNotFoundException
│   │       │   └── handler/
│   │       │       └── ControllerExceptionHandler
│   │       ├── repository/
│   │       │   ├── AddressRepository
│   │       │   ├── ClientRepository
│   │       │   └── PersonRepository
│   │       ├── service/
│   │       │   └── ClientService
│   │       └── MsclientsApplication
│   └── resources/
└── test/
    └── java/
        └── github.romulomotadev.msclients/
            ├── controller/
            │   ├── ClientControllerTests
            │   └── ClientIntegrationTests
            ├── factory/
            │   └── ClientFactory
            ├── repository/
            │   └── ClientRepositoryTests
            ├── service/
            │   └── ClientServiceTest
            └── MsclientsApplicationTests
```

### Responsabilidades das camadas

| Camada | Responsabilidade |
|---|---|
| Config | Configurações de segurança e documentação |
| Controller | Exposição dos endpoints REST |
| Service | Regras de negócio e gerenciamento de transações |
| Repository | Acesso e persistência de dados |
| Entities | Representação do modelo de domínio |
| DTO | Transporte e representação de dados |
| Exception | Tratamento centralizado de exceções |

---

## 🗃️ Modelagem de dados

O domínio é composto por três entidades e um enumerador.

### Entidades

| Entidade | Tabela | Responsabilidade |
|---|---|---|
| Client | tb_clients | Dados cadastrais do cliente |
| Person | tb_person | Tipo de pessoa e documento |
| Address | tb_address | Endereços vinculados ao cliente |

### Relacionamentos

- **Client → Person:** relacionamento One-to-One (1:1).
- **Client → Address:** relacionamento One-to-Many (1:N).
- **Address → Client:** relacionamento Many-to-One (N:1).

### Tipos de pessoa

O enumerador `Type` define os tipos de pessoa disponíveis:

| Valor | Descrição |
|---|---|
| NATURAL_PERSON | Pessoa física |
| LEGAL_PERSON | Pessoa jurídica |

### Integridade dos dados

- Identificadores gerados automaticamente.
- E-mail com restrição de unicidade.
- Documento com restrição de unicidade.
- Persistência em cascata das entidades relacionadas ao cliente.
- Remoção automática de endereços órfãos.

### Diagrama de entidades

```mermaid
erDiagram
    CLIENT ||--|| PERSON : possui
    CLIENT ||--o{ ADDRESS : possui

    CLIENT {
        Long id PK
        String name
        String email UK
    }

    PERSON {
        Long id PK
        Type type
        String document UK
        Long client_id FK
    }

    ADDRESS {
        Long id PK
        String address
        String zipCode
        String complement
        Long client_id FK
    }
```

---

## 🌐 Endpoints

O microsserviço disponibiliza seis endpoints REST para gerenciamento de clientes.

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| POST | /clients | Cadastrar cliente | 201 |
| GET | /clients | Listar clientes | 200 |
| GET | /clients/{id} | Buscar cliente por ID | 200 |
| GET | /clients/document?document= | Buscar cliente por documento | 200 |
| PUT | /clients/{id} | Atualizar cliente | 200 |
| DELETE | /clients/{id} | Excluir cliente | 204 |

### Acesso através do API Gateway

As requisições podem ser realizadas utilizando o prefixo do microsserviço:

```text
http://localhost:8080/msclients/clients
```

### Exemplo de cadastro

**POST /clients**

```json
{
  "name": "João da Silva",
  "email": "joao.silva@example.com",
  "person": {
    "type": "NATURAL_PERSON",
    "document": "12345678900"
  },
  "addresses": [
    {
      "address": "Rua das Flores, 150",
      "zipCode": "35700-000",
      "complement": "Apartamento 201"
    }
  ]
}
```

Em caso de sucesso, a API retorna HTTP 201 Created, os dados do cliente cadastrado e o cabeçalho Location.

---

## 🔐 Segurança

O microsserviço atua como OAuth2 Resource Server, utilizando Spring Security para validar tokens JWT emitidos pelo Keycloak.

A classe `KeycloakJwtConverter` é utilizada para converter as permissões presentes no token em authorities reconhecidas pelo Spring Security.

### Controle de acesso

| Método HTTP | Authority necessária |
|---|---|
| GET | CLIENT_READ |
| POST | CLIENT_WRITE |
| PUT | CLIENT_WRITE |
| DELETE | CLIENT_WRITE |

### Autenticação

As requisições aos endpoints protegidos devem incluir um token JWT válido no cabeçalho Authorization:

```http
Authorization: Bearer <access_token>
```

### Respostas de segurança

| Código | Descrição |
|---|---|
| 401 Unauthorized | Token ausente ou inválido |
| 403 Forbidden | Usuário autenticado sem a permissão necessária |

Os endpoints de documentação Swagger/OpenAPI possuem acesso liberado, enquanto os recursos de negócio permanecem protegidos.

---

## ✅ Validações e regras de negócio

A validação dos dados recebidos pela API é realizada
utilizando Jakarta Bean Validation, com aplicação de
`@Valid` nas operações de cadastro e atualização.

### Validações dos DTOs

| DTO | Campo | Validação |
|---|---|---|
| ClientDto | name | Obrigatório (`@NotBlank`) |
| ClientDto | email | Obrigatório (`@NotBlank`) |
| ClientDto | person | Validação em cascata (`@Valid`) |
| ClientDto | addresses | Validação em cascata (`@Valid`) |
| PersonDto | document | Obrigatório (`@NotBlank`) |
| AddressDto | address | Obrigatório (`@NotBlank`) |
| AddressDto | zipCode | Obrigatório (`@NotBlank`) |
| AddressDto | complement | Obrigatório (`@NotBlank`) |

A utilização de `@Valid` nos objetos relacionados permite
validar os dados pessoais e os endereços associados
ao cliente.

Os identificadores são gerados pelo banco de dados
e documentados no OpenAPI como `READ_ONLY`.

### Regras de negócio

- Verificação de duplicidade de e-mail durante o cadastro.
- Restrição de unicidade de e-mail e documento no banco de dados.
- Verificação da existência do cliente nas operações por ID.
- Verificação da existência do cliente na consulta por documento.
- Classificação de clientes como pessoa física ou jurídica.
- Persistência em cascata dos dados pessoais e endereços.
- Atualização dos dados pessoais vinculados ao cliente.
- Substituição dos endereços durante a atualização cadastral.
- Remoção automática de endereços órfãos.
- Gerenciamento transacional das operações de persistência.

---

## ⚠️ Tratamento de exceções

O tratamento de exceções é centralizado na classe `ControllerExceptionHandler`, utilizando as anotações `@ControllerAdvice` e `@ExceptionHandler`.

| Exceção | HTTP Status | Descrição |
|---|---|---|
| ResourceNotFoundException | 404 | Recurso não encontrado |
| MethodArgumentNotValidException | 400 | Dados inválidos |
| DataIntegrityViolationException | 409 | Violação de integridade do banco |
| DuplicateResourceException | 409 | Recurso duplicado |

### Padronização das respostas

As respostas tratadas incluem informações como:

- Data e horário do erro.
- Código HTTP.
- Mensagem descritiva.
- Caminho da requisição.

Para erros de validação, também são retornadas informações sobre os campos inválidos.

### DTOs de erro

| DTO | Responsabilidade |
|---|---|
| CustomErrorDto | Representação padronizada de erros |
| ValidateErrorDto | Representação de erros de validação |
| FieldMessageDto | Mensagem associada ao campo inválido |

---

## 🧪 Testes automatizados

O microsserviço possui testes automatizados para validar regras de negócio, persistência e comportamento dos endpoints.

### Organização dos testes

| Classe | Responsabilidade |
|---|---|
| ClientServiceTest | Testes da camada Service |
| ClientControllerTests | Testes da camada Controller |
| ClientRepositoryTests | Testes da camada Repository |
| ClientIntegrationTests | Testes de integração |
| ClientFactory | Criação de objetos auxiliares para testes |
| MsclientsApplicationTests | Teste da aplicação |

### Cobertura de código

A cobertura é monitorada utilizando JaCoCo.

| Indicador | Cobertura |
|---|---|
| Instruções — Service | 100% |
| Instruções — Controller | 100% |
| Ramificações | 100% (6/6) |
| Linhas | 100% (66/66) |
| Métodos | 100% (18/18) |

> Os resultados correspondem às camadas Service e Controller incluídas no relatório JaCoCo. As classes de configuração, entidades, DTOs, exceções e inicialização da aplicação estão excluídas da análise.

### Executar os testes

```bash
mvn clean test
```

### Gerar o relatório de cobertura

```bash
mvn clean verify
```

O relatório HTML estará disponível em:

```text
target/jacoco-report/index.html
```

---

## 📋 Documentação Swagger/OpenAPI

A documentação foi implementada utilizando SpringDoc e Swagger UI.

Os endpoints possuem descrições, parâmetros, códigos de resposta HTTP e exemplos de dados.

### Swagger centralizado

```text
http://localhost:8080/swagger-ui/index.html
```

Selecione **Clients Service API** e o servidor **API Gateway**.

### Swagger individual

```text
http://localhost:8082/swagger-ui/index.html
```

Selecione o servidor **Direct Service**.

Para executar operações protegidas, utilize a opção Authorize e informe um token JWT válido.

---

## ⚙️ Perfis de execução

| Configuração | DEV | PROD |
|---|---|---|
| Banco de dados | H2 | PostgreSQL |
| Execução | IntelliJ / Maven | Docker |
| Porta externa | 8082 | 8082 |
| Service Discovery | Eureka | Eureka |
| Authorization Server | Keycloak | Keycloak |

O perfil DEV é utilizado por padrão.

### Executar localmente

Com a infraestrutura necessária em execução:

```bash
mvn spring-boot:run
```

### Execução com Docker

Gerar o arquivo JAR:

```bash
mvn clean package
```

Construir a imagem:

```bash
docker build -t msclients:1.0 .
```

A execução integrada dos componentes é realizada através do Docker Compose disponível na raiz do repositório.

Consulte o [README principal](../README.md) para informações sobre a infraestrutura e configuração dos ambientes.

---

## 💡 Decisões técnicas e trade-offs

### Arquitetura em camadas

A separação entre Controller, Service e Repository facilita a manutenção, organização das responsabilidades e implementação de testes automatizados.

Como contrapartida, aumenta a quantidade de classes necessárias para representar cada operação.

### Utilização de DTOs

Os DTOs evitam a exposição direta das entidades persistidas e permitem controlar a representação dos dados recebidos e retornados pela API.

Como contrapartida, exigem o mapeamento entre entidades e DTOs.

### Persistência em cascata

A utilização de `CascadeType.ALL` permite gerenciar a persistência das entidades Person e Address através da entidade Client.

O recurso `orphanRemoval` permite remover automaticamente endereços desvinculados durante uma atualização.

Essa abordagem simplifica o gerenciamento dos relacionamentos, mas exige atenção às operações que podem provocar exclusões de registros.

### Gerenciamento de transações

As operações de escrita utilizam `@Transactional`, enquanto as operações de consulta utilizam `@Transactional(readOnly = true)`.

Essa abordagem mantém os limites transacionais na camada de serviço e permite sinalizar operações destinadas exclusivamente à leitura.

### Banco de dados por microsserviço

O Clients Service possui seu próprio banco de dados lógico, mantendo a separação dos dados em relação aos demais domínios do sistema.

No ambiente Docker local, os bancos compartilham uma mesma instância PostgreSQL.

---

## ▶️ Executando o projeto

Para executar o microsserviço juntamente com os demais componentes da arquitetura, consulte as instruções disponíveis no README principal do projeto.

[Voltar ao README principal](../README.md)

---

## 📄 Licença

Este projeto está licenciado sob a licença MIT.

[Consultar licença](../LICENSE)

---

## 👨‍💻 Autor

**Rômulo Mota**

Desenvolvedor Backend Java

- GitHub: https://github.com/romulomotadev
- LinkedIn: https://www.linkedin.com/in/romulomotadev/

