package br.com.ripplo.modules.usuario.adapters.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AtividadeFisicaEnum {

    SEDENTARIO(
            "Sedentário",
            0,
            1
    ),
    LEVE(
            "Leve",
            2,
            3
    ),
    MODERADO(
            "Moderado",
            3,
            5
    ),
    INTENSO(
            "Intenso",
            5,
            5
    );

    private final String descricao;
    private final Integer quantidadeMinimaExerciciosPorSemana;
    private final Integer quantidadeMaximaExerciciosPorSemana;
}
