package br.com.ripplo.adapters.usuario.input.login.dto.response.mock;

import br.com.ripplo.adapters.usuario.input.login.dto.response.LoginInputResponse;

import java.util.Date;

public class LoginInputResponseMock {

    private LoginInputResponse loginInputResponse;

    private LoginInputResponseMock() {
    }

    public static LoginInputResponseMock builder() {
        LoginInputResponseMock builder = new LoginInputResponseMock();

        builder.loginInputResponse =
                new LoginInputResponse(
                        new Date(),
                        new Date(System.currentTimeMillis() + 3600000),
                        "tokenJwtExemplo123"
                );

        return builder;
    }

    public LoginInputResponse build() {
        return this.loginInputResponse;
    }
}