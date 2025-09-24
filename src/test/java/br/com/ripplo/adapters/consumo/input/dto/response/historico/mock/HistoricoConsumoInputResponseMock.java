package br.com.ripplo.adapters.consumo.input.dto.response.historico.mock;

import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;

import java.util.List;

public class HistoricoConsumoInputResponseMock {

    private HistoricoConsumoInputResponse historicoConsumoInputResponse;

    private HistoricoConsumoInputResponseMock() {
    }

    public static HistoricoConsumoInputResponseMock builder() {

        HistoricoConsumoInputResponseMock builder = new HistoricoConsumoInputResponseMock();

        builder.historicoConsumoInputResponse =
                new HistoricoConsumoInputResponse(
                        5,
                        List.of(
                                ConsumoInputResponseMock.builder().build(),
                                ConsumoInputResponseMock.builder().build()
                        )
                );

        return builder;
    }

    public HistoricoConsumoInputResponse build() {
        return this.historicoConsumoInputResponse;
    }
}