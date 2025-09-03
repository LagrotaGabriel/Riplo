package br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response;

import java.util.UUID;

public record CadastroUsuarioInputResponse(
        UUID id,
        String nome,
        String email
) {
}
