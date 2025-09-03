package br.com.ripplo.modules.usuario.domain.models;

import br.com.ripplo.modules.usuario.adapters.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.modules.usuario.adapters.output.entity.enums.SexoEnum;
import br.com.ripplo.modules.usuario.adapters.output.entity.enums.UnidadeMedidaLiquidoEnum;

import java.util.UUID;

public class PreferenciasUsuario {

    private UUID id;
    private String horaInicioDia;
    private String horaTerminoDia;
    private SexoEnum sexo;
    private AtividadeFisicaEnum atividadeFisica;
    private UnidadeMedidaLiquidoEnum unidadeMedidaLiquido;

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