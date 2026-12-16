
# 🔎 Eureka Server — Service Discovery

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-green)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.1.2-green)
![Netflix Eureka](https://img.shields.io/badge/Netflix-Eureka-red)
![Docker](https://img.shields.io/badge/Docker-Container-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📖 Sobre o microsserviço

O **mseurekaserver** é o componente de infraestrutura responsável pelo registro e descoberta de serviços da aplicação.

Desenvolvido utilizando Spring Boot e Spring Cloud Netflix Eureka, permite que os microsserviços registrem suas instâncias e descubram dinamicamente os endereços dos demais serviços disponíveis na arquitetura.

Este componente faz parte do projeto **Sistema de Gerenciamento de Ordens de Serviço**, desenvolvido utilizando uma arquitetura de microsserviços com Java e Spring Boot.

Para mais informações sobre a arquitetura geral, configuração e execução do ambiente completo, consulte o [README principal](../README.md).

---

## 🎯 Funcionalidades

- Registro centralizado de microsserviços.
- Descoberta dinâmica de serviços.
- Gerenciamento do registro de instâncias.
- Recebimento periódico de heartbeats dos serviços registrados.
- Disponibilização de informações sobre as instâncias registradas.
- Integração com Spring Cloud Gateway.
- Suporte à descoberta de serviços utilizados pelo OpenFeign.
- Disponibilização de dashboard para acompanhamento dos serviços.
- Configuração de perfis DEV e PROD.
- Execução em ambiente conteinerizado utilizando Docker.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação |
| Spring Boot 4.1.0 | Desenvolvimento da aplicação |
| Spring Cloud 2025.1.2 | Infraestrutura de microsserviços |
| Netflix Eureka Server | Registro e descoberta de serviços |
| Maven | Gerenciamento de dependências e build |
| Docker | Conteinerização da aplicação |

---

## 🏗️ Arquitetura

O Eureka Server atua como um registro centralizado de serviços, permitindo que os componentes da aplicação descubram dinamicamente as instâncias registradas.

```mermaid
flowchart TD
    E[Netflix Eureka Server]
    G[mscloudgateway]
    C[msclients]
    P[msproducts]
    O[msorderservice]

    G <-->|Registro e descoberta| E
    C -->|Registro e heartbeat| E
    P -->|Registro e heartbeat| E
    O <-->|Registro e descoberta| E
```

Os microsserviços registram suas instâncias no Eureka Server durante a inicialização.

O API Gateway utiliza as informações do registro para identificar os destinos das requisições.

O microsserviço de ordens de serviço utiliza a descoberta de serviços para realizar chamadas HTTP através do OpenFeign, sem depender de endereços fixos dos microsserviços de clientes e produtos.

O Eureka não atua como intermediário das requisições de negócio. Sua responsabilidade é disponibilizar informações sobre as instâncias registradas.

---

## 📂 Estrutura do projeto

```text
mseurekaserver/
├── src/
│   └── main/
│       ├── java/
│       │   └── github/romulomotadev/mseurekaserver/
│       │       └── MseurekaserverApplication.java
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
| MseurekaserverApplication | Inicialização e habilitação do Eureka Server |
| application.yml | Configurações compartilhadas entre os ambientes |
| application-dev.yml | Configurações do ambiente de desenvolvimento |
| application-prod.yml | Configurações do ambiente conteinerizado |
| Dockerfile | Definição da imagem Docker |
| pom.xml | Gerenciamento de dependências e build |

O componente não possui Controllers, Services, Repositories ou entidades de negócio próprias, pois suas funcionalidades são disponibilizadas pela infraestrutura do Spring Cloud Netflix Eureka.

---

## ⚙️ Configuração do Eureka Server

### Dependência principal

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
</dependency>
```

### Habilitação do Eureka Server

O servidor é habilitado através da anotação `@EnableEurekaServer` na classe principal da aplicação.

```java
@SpringBootApplication
@EnableEurekaServer
public class MseurekaserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            MseurekaserverApplication.class, args
        );
    }
}
```

O Spring Boot realiza a configuração automática dos componentes necessários para o funcionamento do servidor.

### Configuração compartilhada

```yaml
spring:
  application:
    name: mseurekaserver

  profiles:
    default: dev

eureka:
  client:
    register-with-eureka: false
    fetch-registry: false
```

| Propriedade | Finalidade |
|---|---|
| spring.application.name | Define o nome da aplicação |
| spring.profiles.default | Define o perfil padrão de execução |
| register-with-eureka | Desabilita o registro do próprio servidor como Eureka Client |
| fetch-registry | Desabilita a consulta do registro pelo próprio servidor como Eureka Client |

A configuração atual utiliza uma única instância do Eureka Server, denominada standalone.

---

## 🔄 Registro e descoberta de serviços

### Serviços registrados

| Serviço | Responsabilidade |
|---|---|
| mscloudgateway | Roteamento e autenticação das requisições |
| msclients | Gerenciamento de clientes |
| msproducts | Gerenciamento de produtos, categorias e estoque |
| msorderservice | Gerenciamento de ordens de serviço |

### Fluxo de registro e descoberta

```mermaid
sequenceDiagram
    participant M as Microsserviço
    participant E as Eureka Server
    participant G as API Gateway

    M->>E: Registra sua instância
    E-->>M: Confirma o registro

    loop Periodicamente
        M->>E: Envia heartbeat
        E-->>M: Confirma recebimento
    end

    G->>E: Consulta registro de serviços
    E-->>G: Retorna instâncias registradas

    G->>M: Encaminha requisição HTTP
    M-->>G: Retorna resposta
```

### Registro de serviços

Durante a inicialização, os Eureka Clients enviam informações sobre suas instâncias ao Eureka Server.

Essas informações permitem identificar os serviços e seus respectivos endereços de comunicação.

### Heartbeat

Os serviços registrados enviam periodicamente heartbeats ao Eureka Server para renovar seu registro.

Caso uma instância deixe de renovar seu registro, ela poderá ser removida após o período de expiração, considerando os mecanismos de proteção e configuração do Eureka.

### Service Discovery

A descoberta de serviços permite que os componentes identifiquem instâncias através do nome da aplicação, reduzindo a necessidade de configurar endereços IP e portas fixas.

### Balanceamento de carga

O Eureka disponibiliza informações sobre as instâncias registradas de cada serviço.

A seleção da instância responsável pelo atendimento de uma requisição é realizada pelo mecanismo de balanceamento de carga do lado cliente, disponibilizado pelo Spring Cloud LoadBalancer.

O Eureka Server não realiza diretamente o balanceamento de carga nem o encaminhamento das requisições HTTP.

---

## 🖥️ Dashboard

O Netflix Eureka disponibiliza uma interface web para acompanhamento dos serviços registrados.

### Endereço de acesso

```text
http://localhost:8761
```

Através do dashboard é possível visualizar:

- Serviços registrados.
- Identificadores das instâncias.
- Quantidade de instâncias registradas.
- Status informado pelas instâncias.
- Informações do ambiente.
- Informações sobre o funcionamento do Eureka Server.

O dashboard permite acompanhar o registro dos componentes da arquitetura durante a execução da aplicação.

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
| Porta | 8761 | 8761 |
| Registro do próprio servidor | Desabilitado | Desabilitado |
| Consulta do registro como cliente | Desabilitado | Desabilitado |
| Modo de execução | Standalone | Standalone |

Ambos os perfis utilizam a mesma configuração de porta:

```yaml
server:
  port: 8761
```

### Endereços utilizados pelos Eureka Clients

| Ambiente | Endereço |
|---|---|
| DEV | http://localhost:8761/eureka |
| PROD local | http://eureka:8761/eureka |

No ambiente conteinerizado, os microsserviços utilizam o nome do serviço Docker para acessar o Eureka Server através da rede interna.

A separação dos perfis mantém o padrão adotado pelos demais componentes e permite futuras configurações específicas por ambiente.

---

## 🔐 Segurança

O Eureka Server é um componente de infraestrutura destinado à comunicação interna entre os serviços da aplicação.

A implementação atual não possui autenticação própria utilizando Spring Security ou Keycloak.

Durante a implantação em um ambiente externo, o acesso ao Eureka deverá ser restringido através das configurações de rede e infraestrutura.

A porta 8761 e o dashboard não deverão ser disponibilizados publicamente.

Também deverão ser restringidas possíveis rotas de acesso ao Eureka através do API Gateway.

---

## 🚀 Execução da aplicação

### Pré-requisitos

- Java 25.
- Maven.
- Docker, para execução conteinerizada.

### Executar em ambiente de desenvolvimento

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

O Eureka Server estará disponível em:

```text
http://localhost:8761
```

### Gerar o artefato da aplicação

```bash
mvn clean package
```

### Gerar imagem Docker

Execute o comando no diretório do mseurekaserver:

```bash
docker build -t mseurekaserver:1.0 .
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

A validação do Eureka Server pode ser realizada através do dashboard e da inicialização dos demais componentes da arquitetura.

### Cenários de validação

| Cenário | Resultado esperado |
|---|---|
| Inicialização do Eureka Server | Aplicação disponível na porta 8761 |
| Acesso ao dashboard | Interface disponível |
| Inicialização do mscloudgateway | Serviço registrado |
| Inicialização do msclients | Serviço registrado |
| Inicialização do msproducts | Serviço registrado |
| Inicialização do msorderservice | Serviço registrado |
| Consulta do registro pelo Gateway | Serviços identificados |
| Comunicação através do OpenFeign | Descoberta dos serviços de destino |

A implementação atual não possui uma suíte específica de testes automatizados para o Eureka Server.

---

## 💡 Decisões técnicas e trade-offs

### Registro centralizado de serviços

A utilização do Netflix Eureka permite reduzir o acoplamento entre os componentes da arquitetura em relação aos seus endereços de rede.

Os serviços podem ser identificados através de seus nomes, facilitando a comunicação em ambientes distribuídos.

### Instância única do Eureka Server

A arquitetura atual utiliza uma única instância do Eureka Server, simplificando a configuração e a execução do ambiente.

Como consequência, o registro centralizado representa um ponto único de falha para operações que dependem de informações atualizadas de descoberta.

Os clientes podem continuar utilizando informações previamente armazenadas em cache, dependendo das condições do ambiente.

Em ambientes que exigem alta disponibilidade, seria possível configurar múltiplas instâncias do Eureka Server.

### Descoberta dinâmica de serviços

A descoberta dinâmica reduz a necessidade de configurar manualmente os endereços dos microsserviços.

Entretanto, alterações no registro podem levar algum tempo para serem propagadas aos clientes devido aos intervalos de atualização e mecanismos de cache.

### Segurança baseada na infraestrutura

O Eureka Server não possui autenticação própria na implementação atual.

A proteção do componente em um ambiente externo deverá ser realizada através do isolamento de rede e da restrição dos serviços expostos pelo Gateway.

### Separação dos perfis

Embora os perfis DEV e PROD possuam configurações semelhantes, sua separação mantém a padronização da arquitetura e facilita futuras alterações específicas de cada ambiente.

### Conteinerização

O Dockerfile utiliza um arquivo JAR previamente compilado, mantendo o processo de construção da imagem simples.

Uma possível evolução é utilizar Multi-stage Build para integrar a compilação e a construção da imagem Docker.

---

## 📈 Melhorias futuras

- Configuração de múltiplas instâncias do Eureka Server.
- Implementação de alta disponibilidade.
- Configuração de autenticação própria, caso necessário.
- Implementação de monitoramento e observabilidade.
- Implementação de testes automatizados específicos.
- Revisão e atualização das dependências.

---

## 🎓 Conhecimentos demonstrados

Este componente demonstra a aplicação prática dos seguintes conhecimentos:

- Arquitetura de microsserviços.
- Spring Boot.
- Spring Cloud.
- Netflix Eureka Server.
- Service Registry.
- Service Discovery.
- Registro dinâmico de instâncias.
- Heartbeat e renovação de registros.
- Fundamentos de balanceamento de carga.
- Integração com API Gateway.
- Integração com OpenFeign.
- Configuração de múltiplos ambientes.
- Comunicação em redes Docker.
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
