package br.com.ripplo.adapters.consumo.input.dto.response;

public record RegistrarConsumoInputResponse(
        Double quantidadeConsumidaAgora,
        Double quantidadeConsumidaNoDia,
        Double quantidadeRestante,
        Double porcentagemConsumida,
        Boolean atingiuMetaDiaria
) {
}
