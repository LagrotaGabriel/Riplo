package br.com.ripplo.modules.usuario.adapters.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SexoEnum {

    MASCULINO("Masculino"),
    FEMININO("Feminino");

    private final String descricao;
}
