package br.com.ripplo.domain.consumo.models.mock;

import br.com.ripplo.domain.consumo.models.Consumo;

import java.time.LocalDateTime;
import java.util.UUID;

public class ConsumoMock {

    private Consumo consumo;

    private ConsumoMock() {
    }

    public static ConsumoMock builder() {

        ConsumoMock builder = new ConsumoMock();

        builder.consumo =
                new Consumo(
                        UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92"),
                        LocalDateTime.of(2025, 9, 11, 9, 41, 0),
                        500.0
                );

        return builder;
    }

    public ConsumoMock comDataCustomizada(LocalDateTime dataHoraCadastro) {

        this.consumo =
                new Consumo(
                        this.consumo.getId(),
                        dataHoraCadastro,
                        this.consumo.getQuantidadeConsumida()
                );

        return this;
    }

    public Consumo build() {
        return consumo;
    }
}