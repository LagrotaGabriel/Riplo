package br.com.ripplo.domain.usuario.usecases;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;

public interface UsuarioUseCase {

    CadastroUsuarioInputResponse cadastrarUsuario(
            CadastroUsuarioInputRequest request
    );

    void reenviarEmailAtivacao(
            String email
    );

    void ativarContaUsuario(
            AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest
    );
}
