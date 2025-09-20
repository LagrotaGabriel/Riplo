package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.domain.conquista.models.Conquista;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.usuario.exception.CodigoAtivacaoContaUsuarioInvalidoException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Usuario {

    private final UUID id;
    private LocalDateTime dataHoraCadastro;
    private final String nome;
    private final String email;
    private String senha;
    private StatusContaEnum statusConta;
    private PreferenciasUsuario preferencias;
    private AtivacaoCadastro ativacaoCadastro;
    private final List<MetaDiaria> metasDiarias;
    private final List<Conquista> conquistas;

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
        this.metasDiarias = metasDiarias != null ? new ArrayList<>(metasDiarias) : new ArrayList<>();
        this.conquistas = conquistas != null ? new ArrayList<>(conquistas) : new ArrayList<>();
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

    public MetaDiaria obtemMetaDiaria() {

        return this.metasDiarias.stream()
                .filter(metaDiaria -> Objects.equals(metaDiaria.getData(), LocalDate.now()))
                .findFirst()
                .orElse(null);
    }

    public void geraNovaMetaDiaria() {
        MetaDiaria novaMetaDiaria = new MetaDiaria(this.preferencias);
        this.metasDiarias.add(novaMetaDiaria);
    }

    public void adicionaRegistroConsumo(RegistroConsumo registroConsumo) {

        MetaDiaria metaDiaria = this.obtemMetaDiaria();

        if (metaDiaria == null) {
            this.geraNovaMetaDiaria();
            metaDiaria = this.obtemMetaDiaria();
        }

        metaDiaria.adicionaRegistroConsumo(registroConsumo);
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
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

    public PreferenciasUsuario getPreferencias() {
        return preferencias;
    }

    public AtivacaoCadastro getAtivacaoCadastro() {
        return ativacaoCadastro;
    }

    public List<MetaDiaria> getMetasDiarias() {
        return metasDiarias;
    }

    public List<Conquista> getConquistas() {
        return conquistas;
    }
}