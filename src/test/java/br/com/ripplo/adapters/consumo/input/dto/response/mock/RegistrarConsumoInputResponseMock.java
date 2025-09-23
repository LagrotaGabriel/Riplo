package br.com.ripplo.adapters.consumo.input.dto.response.mock;

import br.com.ripplo.adapters.consumo.input.dto.response.RegistrarConsumoInputResponse;

public class RegistrarConsumoInputResponseMock {

    private RegistrarConsumoInputResponse registrarConsumoInputResponse;

    private RegistrarConsumoInputResponseMock() {
    }

    public static RegistrarConsumoInputResponseMock builder() {

        RegistrarConsumoInputResponseMock builder = new RegistrarConsumoInputResponseMock();

        builder.registrarConsumoInputResponse =
                new RegistrarConsumoInputResponse(
                        200.0,
                        800.0,
                        200.0,
                        80.0,
                        false
                );

        return builder;
    }

    public RegistrarConsumoInputResponse build() {
        return this.registrarConsumoInputResponse;
    }
}