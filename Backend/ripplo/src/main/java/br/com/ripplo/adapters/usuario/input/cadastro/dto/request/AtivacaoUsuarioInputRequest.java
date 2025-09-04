package br.com.ripplo.adapters.usuario.input.cadastro.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.*;

public record AtivacaoUsuarioInputRequest(

        @JsonProperty("email")
        @NotEmpty(message = "O e-mail do cliente deve ser informado")
        @Parameter(name = "E-mail do cliente", example = "customermail@mail.com", required = true)
        @Size(max = 60, message = "O e-mail do cliente deve ter no máximo {max} caracteres")
        @Email(message = "E-mail do cliente inválido. Use um padrão de e-mail válido")
        String email,

        @JsonProperty("codigo")
        @NotNull(message = "O código de ativação deve ser informado")
        @Parameter(name = "Código de ativação", example = "1234", required = true)
        @Min(value = 1000, message = "O código de ativação deve possuir {value} caracteres")
        @Max(value = 9999, message = "O código de ativação deve possuir {value} caracteres")
        Integer codigo
) {
}
