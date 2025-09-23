package br.com.ripplo.adapters.consumo.input.dto.request.mock;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistrarConsumoInputRequest;

public class RegistrarConsumoInputRequestMock {

    private RegistrarConsumoInputRequest registrarConsumoInputRequest;

    private RegistrarConsumoInputRequestMock() {
    }

    public static RegistrarConsumoInputRequestMock builder() {

        RegistrarConsumoInputRequestMock builder = new RegistrarConsumoInputRequestMock();

        builder.registrarConsumoInputRequest =
                new RegistrarConsumoInputRequest(
                        500.0
                );

        return builder;
    }

    public RegistrarConsumoInputRequest build() {
        return this.registrarConsumoInputRequest;
    }
}