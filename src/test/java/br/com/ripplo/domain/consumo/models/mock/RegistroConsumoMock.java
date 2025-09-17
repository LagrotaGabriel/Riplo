package br.com.ripplo.domain.consumo.models.mock;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;

import java.time.LocalDateTime;
import java.util.UUID;

public class RegistroConsumoMock {

    private RegistroConsumo registroConsumo;

    private RegistroConsumoMock() {
    }

    public static RegistroConsumoMock builder() {

        RegistroConsumoMock builder = new RegistroConsumoMock();

        builder.registroConsumo =
                new RegistroConsumo(
                        UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92"),
                        LocalDateTime.of(2025, 9, 11, 9, 41, 0),
                        500.0
                );

        return builder;
    }

    public RegistroConsumo build() {
        return registroConsumo;
    }
}