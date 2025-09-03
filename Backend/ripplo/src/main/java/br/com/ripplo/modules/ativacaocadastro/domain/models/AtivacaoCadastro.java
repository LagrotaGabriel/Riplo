package br.com.ripplo.modules.ativacaocadastro.domain.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AtivacaoCadastro {

    private UUID id;
    private LocalDateTime dataHoraAtivacao;
    private Boolean isAtivado;
    private List<CodigoAtivacao> codigosAtivacao = new ArrayList<>();

    public AtivacaoCadastro() {
    }

    public void populaNovaAtivacaoCadastro() {
        this.isAtivado = false;
        this.dataHoraAtivacao = null;
        this.codigosAtivacao.add(new CodigoAtivacao());
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDataHoraAtivacao() {
        return dataHoraAtivacao;
    }

    public void setDataHoraAtivacao(LocalDateTime dataHoraAtivacao) {
        this.dataHoraAtivacao = dataHoraAtivacao;
    }

    public Boolean getAtivado() {
        return isAtivado;
    }

    public void setAtivado(Boolean ativado) {
        isAtivado = ativado;
    }

    public List<CodigoAtivacao> getCodigosAtivacao() {
        return codigosAtivacao;
    }

    public void setCodigosAtivacao(List<CodigoAtivacao> codigosAtivacao) {
        this.codigosAtivacao = codigosAtivacao;
    }
}