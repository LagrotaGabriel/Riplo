package br.com.ripplo.modules.conquista.domain.models;

import br.com.ripplo.modules.conquista.adapters.output.entity.enums.TipoConquistaEnum;

import java.time.LocalDateTime;
import java.util.UUID;

public class Conquista {

    private UUID id;
    private LocalDateTime dataHoraObtencao;
    private TipoConquistaEnum tipoConquista;

    public Conquista(TipoConquistaEnum tipoConquista) {
        this.dataHoraObtencao = LocalDateTime.now();
        this.tipoConquista = tipoConquista;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDataHoraObtencao() {
        return dataHoraObtencao;
    }

    public void setDataHoraObtencao(LocalDateTime dataHoraObtencao) {
        this.dataHoraObtencao = dataHoraObtencao;
    }

    public TipoConquistaEnum getTipoConquista() {
        return tipoConquista;
    }

    public void setTipoConquista(TipoConquistaEnum tipoConquista) {
        this.tipoConquista = tipoConquista;
    }
}