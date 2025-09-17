package br.com.ripplo.adapters.usuario.input.login.dto.request.mock;

import br.com.ripplo.adapters.usuario.input.login.dto.request.LoginInputRequest;

public class LoginInputRequestMock {

    private LoginInputRequest loginInputRequest;

    private LoginInputRequestMock() {
    }

    public static LoginInputRequestMock builder() {

        LoginInputRequestMock builder = new LoginInputRequestMock();

        builder.loginInputRequest =
                new LoginInputRequest(
                        "gabriellagrota@gmail.com",
                        "123"
                );

        return builder;
    }

    public LoginInputRequest build() {
        return this.loginInputRequest;
    }
}