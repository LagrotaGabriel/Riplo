package br.com.ripplo.ports.usuario.input.cadastro;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.ReenvioEmailInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/usuarios/cadastro")
public interface CadastroUsuarioInputPort {

    @PostMapping
    ResponseEntity<CadastroUsuarioInputResponse> cadastrarUsuario(
            @Valid @RequestBody CadastroUsuarioInputRequest cadastroUsuarioInputRequest
    );

    @PostMapping("/reenviar-email")
    ResponseEntity<Void> reenviarEmailAtivacao(
            @Valid @RequestBody ReenvioEmailInputRequest reenvioEmailInputRequest
    );

    @PostMapping("/ativacao")
    ResponseEntity<Void> ativarContaUsuario(
            @Valid @RequestBody AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest
    );
}