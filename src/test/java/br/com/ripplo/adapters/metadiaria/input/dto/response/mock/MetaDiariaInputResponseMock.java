package br.com.ripplo.adapters.metadiaria.input.dto.response.mock;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;

public class MetaDiariaInputResponseMock {

    private MetaDiariaInputResponse metaDiariaInputResponse;

    private MetaDiariaInputResponseMock() {
    }

    public static MetaDiariaInputResponseMock builder() {

        MetaDiariaInputResponseMock builder = new MetaDiariaInputResponseMock();

        builder.metaDiariaInputResponse =
                new MetaDiariaInputResponse(
                        1000.0,
                        700.0,
                        70.0
                );

        return builder;
    }

    public MetaDiariaInputResponse build() {
        return this.metaDiariaInputResponse;
    }
}