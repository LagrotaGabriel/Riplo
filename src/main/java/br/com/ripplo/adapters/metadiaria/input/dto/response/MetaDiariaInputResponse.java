package br.com.ripplo.adapters.metadiaria.input.dto.response;

public record MetaDiariaInputResponse(

        Double metaDoDia,
        Double quantidadeIngerida,
        Double percentualAtingido
) {
}