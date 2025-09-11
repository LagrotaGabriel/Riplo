package br.com.ripplo.domain.consumo.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class RegistroConsumo {

    private final UUID id;
    private final LocalDateTime dataHoraCadastro;
    private final Double quantidadeConsumida;

    public RegistroConsumo(UUID id,
                           LocalDateTime dataHoraCadastro,
                           Double quantidadeConsumida) {

        this.id = id;
        this.dataHoraCadastro = dataHoraCadastro;
        this.quantidadeConsumida = quantidadeConsumida;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public Double getQuantidadeConsumida() {
        return quantidadeConsumida;
    }

}