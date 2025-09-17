package br.com.ripplo.adapters.usuario.input.cadastro.dto.response;

import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;

import java.util.UUID;

public record CadastroUsuarioInputResponse(
        UUID id,
        String nome,
        String email,
        StatusContaEnum statusConta
) {
}
