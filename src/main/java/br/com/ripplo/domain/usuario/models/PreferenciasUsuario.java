package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

    public void calculaMetaDiariaSugerida() {

        if (this.peso == null || this.idade == null || this.sexo == null || this.atividadeFisica == null) {
            throw new IllegalArgumentException("Todos os campos necessários para o cálculo devem estar preenchidos.");
        }

        double metaBase = this.peso * 35; // Consumo base: 35 ml por kg de peso

        metaBase *= obtemFatorAjustePorIdade(this.idade);
        metaBase *= this.sexo.getFatorAjuste();
        metaBase *= this.atividadeFisica.getFatorAjuste();

        metaBase =
                BigDecimal.valueOf(metaBase)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();

        this.metaDiariaSugerida = metaBase;
    }

    public Double obtemFatorAjustePorIdade(Integer idade) {
        if (idade < 30) return 1.0;
        else if (idade <= 55) return 0.95;
        else return 0.90;
    }

    public UUID getId() {
        return id;
    }

    public String getHoraInicioDia() {
        return horaInicioDia;
    }

    public String getHoraTerminoDia() {
        return horaTerminoDia;
    }

    public Double getPeso() {
        return peso;
    }

    public Integer getIdade() {
        return idade;
    }

    public Double getMetaDiariaSugerida() {
        return metaDiariaSugerida;
    }

    public SexoEnum getSexo() {
        return sexo;
    }

    public AtividadeFisicaEnum getAtividadeFisica() {
        return atividadeFisica;
    }

    public UnidadeMedidaLiquidoEnum getUnidadeMedidaLiquido() {
        return unidadeMedidaLiquido;
    }
}