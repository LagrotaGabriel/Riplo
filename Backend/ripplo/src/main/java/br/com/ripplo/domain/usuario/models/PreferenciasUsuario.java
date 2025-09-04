package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;

import java.util.UUID;

public class PreferenciasUsuario {

    private UUID id;
    private String horaInicioDia;
    private String horaTerminoDia;
    private SexoEnum sexo;
    private AtividadeFisicaEnum atividadeFisica;
    private UnidadeMedidaLiquidoEnum unidadeMedidaLiquido;

    public PreferenciasUsuario(UUID id,
                               String horaInicioDia,
                               String horaTerminoDia,
                               SexoEnum sexo,
                               AtividadeFisicaEnum atividadeFisica,
                               UnidadeMedidaLiquidoEnum unidadeMedidaLiquido) {

        this.id = id;
        this.horaInicioDia = horaInicioDia;
        this.horaTerminoDia = horaTerminoDia;
        this.sexo = sexo;
        this.atividadeFisica = atividadeFisica;
        this.unidadeMedidaLiquido = unidadeMedidaLiquido;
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