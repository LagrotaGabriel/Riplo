package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.mock;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;

public class PrimeiroAcessoUsuarioInputResponseMock {

    private PrimeiroAcessoUsuarioInputResponse primeiroAcessoUsuarioInputResponse;

    private PrimeiroAcessoUsuarioInputResponseMock() {
    }

    public static PrimeiroAcessoUsuarioInputResponseMock builder() {

        PrimeiroAcessoUsuarioInputResponseMock builder = new PrimeiroAcessoUsuarioInputResponseMock();

        builder.primeiroAcessoUsuarioInputResponse =
                new PrimeiroAcessoUsuarioInputResponse(
                        3270.0
                );

        return builder;
    }

    public PrimeiroAcessoUsuarioInputResponse build() {
        return this.primeiroAcessoUsuarioInputResponse;
    }
}