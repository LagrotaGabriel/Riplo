package br.com.ripplo.adapters.consumo.input.dto.response.historico;

public record ConsumoInputResponse(

        String dataHoraConsumo,
        Double quantidadeConsumo
) {
}
