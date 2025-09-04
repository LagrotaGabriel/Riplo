package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;

public record PrimeiroAcessoUsuarioInputRequest(

        // TODO CRIAR VALIDATORS
        SexoEnum sexo,
        Double peso,
        Integer idade,
        AtividadeFisicaEnum atividadeFisica,
        String horaInicioDia,
        String horaTerminoDia
) {
}
