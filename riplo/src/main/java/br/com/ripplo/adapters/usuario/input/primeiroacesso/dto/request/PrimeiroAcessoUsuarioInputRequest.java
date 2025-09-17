package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.NotNull;

public record PrimeiroAcessoUsuarioInputRequest(

        @JsonProperty("sexo")
        @NotNull(message = "O sexo do usuário deverá ser informado")
        @Parameter(name = "Sexo do usuário", example = "MASCULINO", required = true)
        SexoEnum sexo,

        @JsonProperty("peso")
        @NotNull(message = "O peso do usuário deverá ser informado")
        @Parameter(name = "Peso do usuário", example = "75.5", required = true)
        Double peso,

        @JsonProperty("idade")
        @NotNull(message = "A idade do deverá ser informada")
        @Parameter(name = "Idade do usuário", example = "30", required = true)
        Integer idade,

        @JsonProperty("atividadeFisica")
        @NotNull(message = "O nível de atividade física deverá ser informado")
        @Parameter(name = "Nível de atividade física do usuário", example = "LEVE", required = true)
        AtividadeFisicaEnum atividadeFisica,

        @JsonProperty("horaInicioDia")
        @NotNull(message = "A hora de início do dia deverá ser informada")
        @Parameter(name = "Hora de início do dia do usuário", example = "08:00", required = true)
        String horaInicioDia,

        @JsonProperty("horaTerminoDia")
        @NotNull(message = "A hora de término do dia deverá ser informada")
        @Parameter(name = "Hora de término do dia do usuário", example = "18:00", required = true)
        String horaTerminoDia
) {
}
