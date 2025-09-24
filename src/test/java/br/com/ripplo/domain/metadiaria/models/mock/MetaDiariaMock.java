package br.com.ripplo.domain.metadiaria.models.mock;

import br.com.ripplo.domain.metadiaria.models.MetaDiaria;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

public class MetaDiariaMock {

    private MetaDiaria metaDiaria;

    private MetaDiariaMock() {
    }

    public static MetaDiariaMock builder() {
        MetaDiariaMock builder = new MetaDiariaMock();

        builder.metaDiaria = new MetaDiaria(
                UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                LocalDate.of(2025, 9, 11),
                2000.0,
                500.0,
                new ArrayList<>()
        );

        return builder;
    }

    public MetaDiariaMock comDataCustomizada(LocalDate data) {

        this.metaDiaria = new MetaDiaria(
                this.metaDiaria.getId(),
                data,
                this.metaDiaria.getQuantidadeAlvo(),
                this.metaDiaria.getQuantidadeAtual(),
                this.metaDiaria.getConsumos()
        );

        return this;
    }

    public MetaDiaria build() {
        return this.metaDiaria;
    }
}