package br.com.ripplo.adapters.consumo.input.dto.request.cadastro;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RegistrarConsumoInputRequest(

        @JsonProperty("quantidadeConsumida")
        @NotNull(message = "A quantidade consumida deve ser informado")
        @Parameter(name = "Quantidade consumida", example = "600.0", required = true)
        @Min(value = 1, message = "A quantidade consumida deve ser no mínimo {value}")
        @Max(value = 10000, message = "A quantidade consumida deve ser no máximo {value}")
        Double quantidadeConsumida
) {
}
