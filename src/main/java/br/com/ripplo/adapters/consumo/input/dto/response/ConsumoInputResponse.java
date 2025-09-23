package br.com.ripplo.adapters.consumo.input.dto.response;

public record ConsumoInputResponse(

        String dataHoraConsumo,
        Double quantidadeConsumo
) {
}
