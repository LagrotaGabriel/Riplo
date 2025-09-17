package br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;

public class CadastroUsuarioInputRequestMock {

    private CadastroUsuarioInputRequest cadastroUsuarioInputRequest;

    private CadastroUsuarioInputRequestMock() {
    }

    public static CadastroUsuarioInputRequestMock builder() {

        CadastroUsuarioInputRequestMock builder = new CadastroUsuarioInputRequestMock();

        builder.cadastroUsuarioInputRequest = new CadastroUsuarioInputRequest(
                "Gabriel",
                "gabriellagrota@gmail.com",
                "123"
        );

        return builder;
    }

    public CadastroUsuarioInputRequest build() {
        return this.cadastroUsuarioInputRequest;
    }
}