package br.com.ripplo.adapters.consumo.input.dto.response.historico.mock;

import br.com.ripplo.adapters.consumo.input.dto.response.historico.ConsumoInputResponse;

public class ConsumoInputResponseMock {

    private ConsumoInputResponse consumoInputResponse;

    private ConsumoInputResponseMock() {
    }

    public static ConsumoInputResponseMock builder() {

        ConsumoInputResponseMock builder = new ConsumoInputResponseMock();

        builder.consumoInputResponse =
                new ConsumoInputResponse(
                        "2023-10-01T10:00:00",
                        150.0
                );

        return builder;
    }

    public ConsumoInputResponse build() {
        return this.consumoInputResponse;
    }
}