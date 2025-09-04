package br.com.ripplo.domain.consumo.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class RegistroConsumo {

    private UUID id;
    private LocalDateTime dataHoraCadastro;
    private Double quantidadeConsumida;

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

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public void setDataHoraCadastro(LocalDateTime dataHoraCadastro) {
        this.dataHoraCadastro = dataHoraCadastro;
    }

    public Double getQuantidadeConsumida() {
        return quantidadeConsumida;
    }

    public void setQuantidadeConsumida(Double quantidadeConsumida) {
        this.quantidadeConsumida = quantidadeConsumida;
    }
}