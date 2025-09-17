package br.com.ripplo.domain.conquista.models.mock;

import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;
import br.com.ripplo.domain.conquista.models.Conquista;

import java.time.LocalDateTime;
import java.util.UUID;

public class ConquistaMock {

    private Conquista conquista;

    private ConquistaMock() {
    }

    public static ConquistaMock builder() {
        ConquistaMock builder = new ConquistaMock();

        builder.conquista = new Conquista(
                UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92"),
                LocalDateTime.of(2025, 9, 11, 9, 41, 0),
                TipoConquistaEnum.PRIMEIRO_GOLE
        );

        return builder;
    }

    public Conquista build() {
        return this.conquista;
    }
}