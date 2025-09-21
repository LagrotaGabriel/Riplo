package br.com.ripplo.adapters.consumo.input.dto.request.mock;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;

public class RegistroConsumoInputRequestMock {

    private RegistroConsumoInputRequest registroConsumoInputRequest;

    private RegistroConsumoInputRequestMock() {
    }

    public static RegistroConsumoInputRequestMock builder() {

        RegistroConsumoInputRequestMock builder = new RegistroConsumoInputRequestMock();

        builder.registroConsumoInputRequest =
                new RegistroConsumoInputRequest(
                        500.0
                );

        return builder;
    }

    public RegistroConsumoInputRequest build() {
        return this.registroConsumoInputRequest;
    }
}