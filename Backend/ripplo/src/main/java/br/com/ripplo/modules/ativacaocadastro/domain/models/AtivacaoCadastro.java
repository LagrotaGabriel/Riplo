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

    public void popularNovaAtivacaoCadastro() {
        this.isAtivado = false;
        this.dataHoraAtivacao = null;
        geraNovoCodigoAtivacao();
    }

    public Integer obtemUltimoCodigoDeAtivacaoAtivo() {

        if (this.codigosAtivacao == null) this.codigosAtivacao = new ArrayList<>();

        CodigoAtivacao codigoAtivacaoAtivo =
                this.codigosAtivacao.stream()
                        .filter(codigo -> codigo.getDataHoraExpiracao().isAfter(LocalDateTime.now()))
                        .reduce((first, second) -> second)
                        .orElse(null);

        if (codigoAtivacaoAtivo != null) {
            return codigoAtivacaoAtivo.getCodigoAtivacao();
        }

        return geraNovoCodigoAtivacao().getCodigoAtivacao();
    }

    public CodigoAtivacao geraNovoCodigoAtivacao() {

        CodigoAtivacao novoCodigo = new CodigoAtivacao();
        novoCodigo.popularObjeto();
        this.codigosAtivacao.add(novoCodigo);
        return novoCodigo;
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