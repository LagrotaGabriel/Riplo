package br.com.ripplo.adapters.usuario.input.cadastro.dto.response;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.enums.StatusCadastroUsuarioEnum;

import java.util.UUID;

public record CadastroUsuarioInputResponse(
        UUID id,
        String nome,
        String email,
        StatusCadastroUsuarioEnum statusCadastroUsuario
) {
}
