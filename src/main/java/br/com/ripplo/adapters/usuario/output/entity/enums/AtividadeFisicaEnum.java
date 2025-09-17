package br.com.ripplo.adapters.usuario.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AtividadeFisicaEnum {

    SEDENTARIO(
            "Sedentário",
            0,
            1,
            1.0
    ),
    LEVE(
            "Leve",
            2,
            3,
            1.2
    ),
    MODERADO(
            "Moderado",
            3,
            5,
            1.4
    ),
    INTENSO(
            "Intenso",
            5,
            5,
            1.6
    );

    private final String descricao;
    private final Integer quantidadeMinimaExerciciosPorSemana;
    private final Integer quantidadeMaximaExerciciosPorSemana;
    private final Double fatorAjuste;
}
