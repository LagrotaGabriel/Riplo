package br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.ReenvioEmailInputRequest;

/**
 * Mock para a classe ReenvioEmailInputRequest.
 */
public class ReenvioEmailInputRequestMock {

    private ReenvioEmailInputRequest reenvioEmailInputRequest;

    private ReenvioEmailInputRequestMock() {
    }

    public static ReenvioEmailInputRequestMock builder() {
        ReenvioEmailInputRequestMock builder = new ReenvioEmailInputRequestMock();

        builder.reenvioEmailInputRequest = new ReenvioEmailInputRequest(
                "gabriellagrota@gmail.com"
        );

        return builder;
    }

    public ReenvioEmailInputRequest build() {
        return this.reenvioEmailInputRequest;
    }
}