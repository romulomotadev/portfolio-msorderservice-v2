package github.romulomotadev.msclients.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.servers.Server;


@OpenAPIDefinition
@Configuration
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenAPIConfig {

    @Bean
    public OpenAPI clientsAPI() {
        return new OpenAPI()
                // Definindo explicitamente os servidores disponíveis no Swagger
                .addServersItem(new Server()
                        .url("/msclients")
                        .description("API Gateway"))
                // Possibilidade de testar diretamente pelo Swagger individual do microsserviço
                .addServersItem(new Server()
                        .url("/")
                        .description("Direct Service"))

                .info(new Info()
                        .title("Clients Service API")
                        .description("API de gerenciamento de clientes")
                        .version("1.0")
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth")
                );
    }
}
