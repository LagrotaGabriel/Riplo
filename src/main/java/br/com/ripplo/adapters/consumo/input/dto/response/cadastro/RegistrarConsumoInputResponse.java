package br.com.ripplo.adapters.consumo.input.dto.response.cadastro;

public record RegistrarConsumoInputResponse(
        Double metaDiaria,
        Double quantidadeConsumidaAgora,
        Double quantidadeConsumidaNoDia,
        Double quantidadeRestante,
        Double porcentagemConsumida,
        Boolean atingiuMetaDiaria
) {
}
