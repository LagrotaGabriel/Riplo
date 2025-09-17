package br.com.ripplo.domain.usuario.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class CodigoAtivacao {

    private UUID id;
    private LocalDateTime dataHoraEmissao;
    private LocalDateTime dataHoraExpiracao;
    private Integer codigoAtivacao;

    public CodigoAtivacao() {
    }

    public CodigoAtivacao(UUID id,
                          LocalDateTime dataHoraEmissao,
                          LocalDateTime dataHoraExpiracao,
                          Integer codigoAtivacao) {

        this.id = id;
        this.dataHoraEmissao = dataHoraEmissao;
        this.dataHoraExpiracao = dataHoraExpiracao;
        this.codigoAtivacao = codigoAtivacao;
    }

    public void popularObjeto() {
        this.dataHoraEmissao = LocalDateTime.now();
        this.dataHoraExpiracao = this.dataHoraEmissao.plusHours(1);
        this.codigoAtivacao = (int) (Math.random() * 9000) + 1000;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHoraEmissao() {
        return dataHoraEmissao;
    }

    public LocalDateTime getDataHoraExpiracao() {
        return dataHoraExpiracao;
    }

    public Integer getCodigoAtivacao() {
        return codigoAtivacao;
    }

}