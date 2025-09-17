package br.com.ripplo.domain.usuario.usecases;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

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

    PrimeiroAcessoUsuarioInputResponse cadastrarPreferenciasUsuario(
            LoginUser usuarioSessao,
            PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest
    );
}
