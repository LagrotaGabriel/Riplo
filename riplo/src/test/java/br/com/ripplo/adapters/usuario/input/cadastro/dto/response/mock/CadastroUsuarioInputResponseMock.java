package br.com.ripplo.adapters.usuario.input.cadastro.dto.response.mock;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;

import java.util.UUID;

/**
 * Mock para a classe CadastroUsuarioInputResponse.
 */
public class CadastroUsuarioInputResponseMock {

    private CadastroUsuarioInputResponse cadastroUsuarioInputResponse;

    private CadastroUsuarioInputResponseMock() {
    }

    public static CadastroUsuarioInputResponseMock builder() {
        CadastroUsuarioInputResponseMock builder = new CadastroUsuarioInputResponseMock();

        builder.cadastroUsuarioInputResponse = new CadastroUsuarioInputResponse(
                UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                "Gabriel Lagrota",
                "gabriellagrota@gmail.com",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL
        );

        return builder;
    }

    public CadastroUsuarioInputResponse build() {
        return this.cadastroUsuarioInputResponse;
    }
}