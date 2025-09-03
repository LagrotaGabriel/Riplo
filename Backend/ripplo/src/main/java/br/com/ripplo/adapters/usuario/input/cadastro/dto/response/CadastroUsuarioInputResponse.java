package br.com.ripplo.adapters.usuario.input.cadastro.dto.response;

import java.util.UUID;

public record CadastroUsuarioInputResponse(
        UUID id,
        String nome,
        String email
) {
}
