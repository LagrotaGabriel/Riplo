package br.com.ripplo.domain.conquista.models;

import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;

import java.time.LocalDateTime;
import java.util.UUID;

public class Conquista {

    private final UUID id;
    private final LocalDateTime dataHoraObtencao;
    private final TipoConquistaEnum tipoConquista;

    public Conquista(UUID id,
                     LocalDateTime dataHoraObtencao,
                     TipoConquistaEnum tipoConquista) {

        this.id = id;
        this.dataHoraObtencao = dataHoraObtencao;
        this.tipoConquista = tipoConquista;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHoraObtencao() {
        return dataHoraObtencao;
    }

    public TipoConquistaEnum getTipoConquista() {
        return tipoConquista;
    }
}