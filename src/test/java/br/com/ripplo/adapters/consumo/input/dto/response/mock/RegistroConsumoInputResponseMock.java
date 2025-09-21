package br.com.ripplo.adapters.consumo.input.dto.response.mock;

import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;

public class RegistroConsumoInputResponseMock {

    private RegistroConsumoInputResponse registroConsumoInputResponse;

    private RegistroConsumoInputResponseMock() {
    }

    public static RegistroConsumoInputResponseMock builder() {

        RegistroConsumoInputResponseMock builder = new RegistroConsumoInputResponseMock();

        builder.registroConsumoInputResponse =
                new RegistroConsumoInputResponse(
                        200.0,
                        800.0,
                        200.0,
                        80.0,
                        false
                );

        return builder;
    }

    public RegistroConsumoInputResponse build() {
        return this.registroConsumoInputResponse;
    }
}