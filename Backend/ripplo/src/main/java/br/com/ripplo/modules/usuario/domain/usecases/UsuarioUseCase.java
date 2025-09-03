package br.com.ripplo.modules.usuario.domain.usecases;

import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;

public interface UsuarioUseCase {

    CadastroUsuarioInputResponse cadastrarUsuario(
            CadastroUsuarioInputRequest request
    );
}
