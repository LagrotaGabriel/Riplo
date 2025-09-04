package br.com.ripplo.domain.conquista.models;

import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;

import java.time.LocalDateTime;
import java.util.UUID;

public class Conquista {

    private UUID id;
    private LocalDateTime dataHoraObtencao;
    private TipoConquistaEnum tipoConquista;

    public Conquista(UUID id,
                     LocalDateTime dataHoraObtencao,
                     TipoConquistaEnum tipoConquista) {

        this.id = id;
        this.dataHoraObtencao = dataHoraObtencao;
        this.tipoConquista = tipoConquista;
    }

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