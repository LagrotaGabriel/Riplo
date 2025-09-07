package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.domain.conquista.models.Conquista;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.usuario.exception.CodigoAtivacaoContaUsuarioInvalidoException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Usuario {

    private UUID id;
    private LocalDateTime dataHoraCadastro;
    private String nome;
    private String email;
    private String senha;
    private StatusContaEnum statusConta;
    private PreferenciasUsuario preferencias;
    private AtivacaoCadastro ativacaoCadastro;
    private List<MetaDiaria> metasDiarias;
    private List<Conquista> conquistas;

    public Usuario(UUID id,
                   LocalDateTime dataHoraCadastro,
                   String nome,
                   String email,
                   String senha,
                   StatusContaEnum statusConta,
                   PreferenciasUsuario preferencias,
                   AtivacaoCadastro ativacaoCadastro,
                   List<MetaDiaria> metasDiarias,
                   List<Conquista> conquistas) {

        this.id = id;
        this.dataHoraCadastro = dataHoraCadastro;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.statusConta = statusConta;
        this.preferencias = preferencias;
        this.ativacaoCadastro = ativacaoCadastro;
        this.metasDiarias = metasDiarias;
        this.conquistas = conquistas;
    }

    public void popularNovoUsuario() {

        this.dataHoraCadastro = LocalDateTime.now();
        this.setSenha(new BCryptPasswordEncoder().encode(this.senha));
        this.statusConta = StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL;

        this.ativacaoCadastro = new AtivacaoCadastro();
        this.ativacaoCadastro.popularNovaAtivacaoCadastro();
    }

    public Integer obtemUltimoCodigoDeAtivacaoAtivo() {

        if (this.ativacaoCadastro == null) {
            AtivacaoCadastro novaAtivacaoCadastro = new AtivacaoCadastro();
            novaAtivacaoCadastro.popularNovaAtivacaoCadastro();
            this.ativacaoCadastro = novaAtivacaoCadastro;
        }

        return this.ativacaoCadastro.obtemUltimoCodigoDeAtivacaoAtivo();
    }

    public boolean isCadastroUsuarioAtivo() {
        return this.ativacaoCadastro != null && this.ativacaoCadastro.getAtivado();
    }

    public void validarCodigoDeAtivacaoEnviado(Integer codigo) {
        if (this.ativacaoCadastro == null || !this.ativacaoCadastro.isCodigoAtivacaoEnviadoValido(codigo))
            throw new CodigoAtivacaoContaUsuarioInvalidoException("Código de ativação inválido ou expirado.");
    }

    public void ativarConta() {

        if (this.ativacaoCadastro == null)
            throw new IllegalArgumentException("Não é possível ativar uma conta sem um código de ativação.");

        this.statusConta = StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS;
        this.ativacaoCadastro.ativarCadastro();
    }

    public boolean isPreferenciasDefinidas() {
        return this.preferencias != null || this.statusConta == StatusContaEnum.ATIVA;
    }

    public void definirPreferenciasUsuario(PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest) {

        if (primeiroAcessoUsuarioInputRequest == null) {
            throw new IllegalArgumentException("Preferências do usuário não podem ser nulas.");
        }

        this.preferencias = new PreferenciasUsuario();
        this.preferencias.popularObjeto(primeiroAcessoUsuarioInputRequest);

        this.statusConta = StatusContaEnum.ATIVA;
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public StatusContaEnum getStatusConta() {
        return statusConta;
    }

    public void setStatusConta(StatusContaEnum statusConta) {
        this.statusConta = statusConta;
    }

    public PreferenciasUsuario getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(PreferenciasUsuario preferencias) {
        this.preferencias = preferencias;
    }

    public AtivacaoCadastro getAtivacaoCadastro() {
        return ativacaoCadastro;
    }

    public void setAtivacaoCadastro(AtivacaoCadastro ativacaoCadastro) {
        this.ativacaoCadastro = ativacaoCadastro;
    }

    public List<MetaDiaria> getMetasDiarias() {
        return metasDiarias;
    }

    public void setMetasDiarias(List<MetaDiaria> metasDiarias) {
        this.metasDiarias = metasDiarias;
    }

    public List<Conquista> getConquistas() {
        return conquistas;
    }

    public void setConquistas(List<Conquista> conquistas) {
        this.conquistas = conquistas;
    }
}