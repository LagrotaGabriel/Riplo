package br.com.ripplo.infrastructure.swagger;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Riplo",
                version = "v1",
                description = "API de assistência de hidratação pessoal",
                contact = @Contact(name = "Gabriel Henrique Afonso Cruz Lagrota", email = "gabriellagrota23@gmail.com")
        )
)
public class SwaggerConfiguration {

    @Bean
    public GroupedOpenApi authGroup() {
        return GroupedOpenApi.builder()
                .group("auth")
                .displayName("Autenticação")
                .pathsToMatch("/riplo/api/v1/auth/**")
                .build();
    }
}