package br.com.ripplo.modules.usuario.adapters.input.login.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record LoginInputRequest(

        @JsonProperty("email")
        @NotEmpty(message = "O e-mail do cliente é obrigatório para login")
        @Parameter(name = "E-mail do cliente", example = "cliente@email.com", required = true)
        @Size(max = 60, message = "O e-mail do cliente deve ter no máximo {max} caracteres")
        @Email(message = "E-mail do cliente inválido. Use um padrão de e-mail válido")
        String email,

        @JsonProperty("senha")
        @NotEmpty(message = "A senha do cliente é obrigatória para login")
        @Parameter(name = "Senha do cliente", example = "senha123", required = true)
        String senha
) {
}
