package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;

import java.util.UUID;

public class PreferenciasUsuario {

    private UUID id;
    private String horaInicioDia;
    private String horaTerminoDia;
    private Double peso;
    private Integer idade;
    private Double metaDiariaSugerida;
    private SexoEnum sexo;
    private AtividadeFisicaEnum atividadeFisica;
    private UnidadeMedidaLiquidoEnum unidadeMedidaLiquido;

    public PreferenciasUsuario() {
    }

    public PreferenciasUsuario(UUID id,
                               String horaInicioDia,
                               String horaTerminoDia,
                               Double peso,
                               Integer idade,
                               Double metaDiariaSugerida,
                               SexoEnum sexo,
                               AtividadeFisicaEnum atividadeFisica,
                               UnidadeMedidaLiquidoEnum unidadeMedidaLiquido) {

        this.id = id;
        this.horaInicioDia = horaInicioDia;
        this.horaTerminoDia = horaTerminoDia;
        this.peso = peso;
        this.idade = idade;
        this.metaDiariaSugerida = metaDiariaSugerida;
        this.sexo = sexo;
        this.atividadeFisica = atividadeFisica;
        this.unidadeMedidaLiquido = unidadeMedidaLiquido;
    }

    public void popularObjeto(PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest) {

        this.horaInicioDia = primeiroAcessoUsuarioInputRequest.horaInicioDia();
        this.horaTerminoDia = primeiroAcessoUsuarioInputRequest.horaTerminoDia();
        this.peso = primeiroAcessoUsuarioInputRequest.peso();
        this.idade = primeiroAcessoUsuarioInputRequest.idade();
        this.sexo = primeiroAcessoUsuarioInputRequest.sexo();
        this.atividadeFisica = primeiroAcessoUsuarioInputRequest.atividadeFisica();
        this.unidadeMedidaLiquido = UnidadeMedidaLiquidoEnum.ML;

        calculaMetaDiariaSugerida();
    }

    private void calculaMetaDiariaSugerida() {

        // TODO IMPLEMENTAR LOGS E EXCEPTION CUSTOMIZADA
        if (this.peso == null || this.idade == null || this.sexo == null || this.atividadeFisica == null) {
            throw new IllegalArgumentException("Todos os campos necessários para o cálculo devem estar preenchidos.");
        }

        double metaBase = this.peso * 35; // Consumo base: 35 ml por kg de peso

        metaBase *= obtemFatorAjustePorIdade(this.idade);
        metaBase *= this.sexo.getFatorAjuste();
        metaBase *= this.atividadeFisica.getFatorAjuste();

        this.metaDiariaSugerida = metaBase;
    }

    private Double obtemFatorAjustePorIdade(Integer idade) {
        if (idade < 30) return 1.0;
        else if (idade <= 55) return 0.95;
        else return 0.90;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getHoraInicioDia() {
        return horaInicioDia;
    }

    public void setHoraInicioDia(String horaInicioDia) {
        this.horaInicioDia = horaInicioDia;
    }

    public String getHoraTerminoDia() {
        return horaTerminoDia;
    }

    public void setHoraTerminoDia(String horaTerminoDia) {
        this.horaTerminoDia = horaTerminoDia;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Double getMetaDiariaSugerida() {
        return metaDiariaSugerida;
    }

    public void setMetaDiariaSugerida(Double metaDiariaSugerida) {
        this.metaDiariaSugerida = metaDiariaSugerida;
    }

    public SexoEnum getSexo() {
        return sexo;
    }

    public void setSexo(SexoEnum sexo) {
        this.sexo = sexo;
    }

    public AtividadeFisicaEnum getAtividadeFisica() {
        return atividadeFisica;
    }

    public void setAtividadeFisica(AtividadeFisicaEnum atividadeFisica) {
        this.atividadeFisica = atividadeFisica;
    }

    public UnidadeMedidaLiquidoEnum getUnidadeMedidaLiquido() {
        return unidadeMedidaLiquido;
    }

    public void setUnidadeMedidaLiquido(UnidadeMedidaLiquidoEnum unidadeMedidaLiquido) {
        this.unidadeMedidaLiquido = unidadeMedidaLiquido;
    }
}