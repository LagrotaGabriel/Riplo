package br.com.ripplo.adapters.consumo.input.dto.request.historico;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FiltroHistoricoConsumoEnum {

    DIA(0, "Dia"),
    SEMANA(1, "Semana"),
    MES(2, "Mês");

    private final Integer codigo;
    private final String descricao;
}
