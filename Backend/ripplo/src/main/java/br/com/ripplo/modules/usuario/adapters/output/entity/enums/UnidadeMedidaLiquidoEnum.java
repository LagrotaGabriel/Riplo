package br.com.ripplo.modules.usuario.adapters.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UnidadeMedidaLiquidoEnum {

    ML("Mililitro"),
    LITRO("Litro");

    private final String descricao;
}
