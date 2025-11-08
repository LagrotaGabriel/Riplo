package br.com.ripplo.intrastructure.security.user.models.mock;

import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

import java.util.UUID;

public class LoginUserMock {

    private LoginUser loginUser;

    private LoginUserMock() {
    }

    public static LoginUserMock builder() {

        LoginUserMock builder = new LoginUserMock();

        builder.loginUser =
                new LoginUser(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        "joao.silva@example.com",
                        "senha123",
                        StatusContaEnum.ATIVA
                );

        return builder;
    }

    public LoginUser build() {
        return this.loginUser;
    }
}