package br.com.ripplo.domain.usuario.models;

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

    public AtivacaoCadastro(UUID id,
                            LocalDateTime dataHoraAtivacao,
                            Boolean isAtivado,
                            List<CodigoAtivacao> codigosAtivacao) {

        this.id = id;
        this.dataHoraAtivacao = dataHoraAtivacao;
        this.isAtivado = isAtivado;
        this.codigosAtivacao = codigosAtivacao != null ? new ArrayList<>(codigosAtivacao) : new ArrayList<>();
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

    public boolean isCodigoAtivacaoEnviadoValido(Integer codigo) {

        if (this.codigosAtivacao == null) return false;

        return this.codigosAtivacao.stream()
                .anyMatch(codigoAtivacao ->
                        codigoAtivacao.getCodigoAtivacao().equals(codigo)
                                && codigoAtivacao.getDataHoraExpiracao().isAfter(LocalDateTime.now())
                );
    }

    public void ativarCadastro() {
        this.isAtivado = true;
        this.dataHoraAtivacao = LocalDateTime.now();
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