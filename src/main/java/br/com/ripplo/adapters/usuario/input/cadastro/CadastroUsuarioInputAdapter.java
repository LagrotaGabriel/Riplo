package br.com.ripplo.adapters.usuario.input.cadastro;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.ReenvioEmailInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
import br.com.ripplo.ports.usuario.input.cadastro.CadastroUsuarioInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CadastroUsuarioInputAdapter implements CadastroUsuarioInputPort {

    private final UsuarioUseCase usuarioUseCase;

    @Override
    public ResponseEntity<CadastroUsuarioInputResponse> cadastrarUsuario(CadastroUsuarioInputRequest cadastroUsuarioInputRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioUseCase.cadastrarUsuario(cadastroUsuarioInputRequest));
    }

    @Override
    public ResponseEntity<Void> reenviarEmailAtivacao(ReenvioEmailInputRequest reenvioEmailInputRequest) {
        usuarioUseCase.reenviarEmailAtivacao(reenvioEmailInputRequest.email());
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> ativarContaUsuario(AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest) {
        usuarioUseCase.ativarContaUsuario(ativacaoUsuarioInputRequest);
        return ResponseEntity.noContent().build();
    }
}