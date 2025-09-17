package br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;

public class AtivacaoUsuarioInputRequestMock {

    private AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest;

    private AtivacaoUsuarioInputRequestMock() {
    }

    public static AtivacaoUsuarioInputRequestMock builder() {
        AtivacaoUsuarioInputRequestMock builder = new AtivacaoUsuarioInputRequestMock();

        builder.ativacaoUsuarioInputRequest = new AtivacaoUsuarioInputRequest(
                "gabriellagrota23@gmail.com",
                9202
        );

        return builder;
    }

    public AtivacaoUsuarioInputRequest build() {
        return this.ativacaoUsuarioInputRequest;
    }
}