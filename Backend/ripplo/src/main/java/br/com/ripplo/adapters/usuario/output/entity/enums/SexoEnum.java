package br.com.ripplo.adapters.usuario.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SexoEnum {

    MASCULINO(
            "Masculino",
            1.0
    ),
    FEMININO(
            "Feminino",
            0.9
    );

    private final String descricao;
    private final Double fatorAjuste;
}
