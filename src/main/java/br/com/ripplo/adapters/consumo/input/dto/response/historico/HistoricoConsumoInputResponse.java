package br.com.ripplo.adapters.consumo.input.dto.response.historico;

import java.util.List;

public record HistoricoConsumoInputResponse(

        Integer diasConsecutivosHidratacao,
        List<ConsumoInputResponse> consumos
) {
}