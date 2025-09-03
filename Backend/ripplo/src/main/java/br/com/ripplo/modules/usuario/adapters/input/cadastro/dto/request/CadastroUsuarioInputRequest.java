package br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record CadastroUsuarioInputRequest(

        @JsonProperty("nome")
        @NotEmpty(message = "O nome do cliente deve ser informado")
        @Parameter(name = "Nome do cliente", example = "Gabriel Lagrota", required = true)
        @Size(max = 60, message = "O nome do cliente deve ter no máximo {max} caracteres")
        String nome,

        @JsonProperty("email")
        @NotEmpty(message = "O e-mail do cliente deve ser informado")
        @Parameter(name = "E-mail do cliente", example = "customermail@mail.com", required = true)
        @Size(max = 60, message = "O e-mail do cliente deve ter no máximo {max} caracteres")
        @Email(message = "E-mail do cliente inválido. Use um padrão de e-mail válido")
        String email,

        @JsonProperty("senha")
        @NotEmpty(message = "A senha do cliente deve ser informada")
        @Parameter(name = "Senha do cliente", example = "Senha123", required = true)
        @Size(max = 32, message = "A senha do cliente deve ter no máximo {max} caracteres")
        String senha
) {
}
