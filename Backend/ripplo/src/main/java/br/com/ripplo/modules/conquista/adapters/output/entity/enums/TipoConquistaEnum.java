package br.com.ripplo.modules.conquista.adapters.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoConquistaEnum {

    PRIMEIRO_GOLE("Primeiro Gole", "Registre o primeiro consumo de água"),
    NOVATO("Novato", "Cumpra a sua meta de consumo de água pela primeira vez"),
    UM_NOVO_HABITO("Um Novo Hábito", "Atinja sua meta diária por 3 dias seguidos"),
    FLEXIONANDO_OS_MUSCULOS("Flexionando os Músculos", "Atinja sua meta diária por 7 dias seguidos"),
    TORRE_DE_FORCA("Torre de Força", "Atinja sua meta diária por 15 dias seguidos"),
    HABITO_FORMADO("Hábito formado", "Atinja sua meta diária por 30 dias seguidos");

    private final String nome;
    private final String descricao;
}