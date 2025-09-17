package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.mock;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;

public class PrimeiroAcessoUsuarioInputRequestMock {

    private PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest;

    private PrimeiroAcessoUsuarioInputRequestMock() {
    }

    public static PrimeiroAcessoUsuarioInputRequestMock builder() {

        PrimeiroAcessoUsuarioInputRequestMock builder = new PrimeiroAcessoUsuarioInputRequestMock();

        builder.primeiroAcessoUsuarioInputRequest =
                new PrimeiroAcessoUsuarioInputRequest(
                        SexoEnum.MASCULINO,
                        78.0,
                        27,
                        AtividadeFisicaEnum.LEVE,
                        "07:00",
                        "23:00"
                );

        return builder;
    }

    public PrimeiroAcessoUsuarioInputRequest build() {
        return this.primeiroAcessoUsuarioInputRequest;
    }
}