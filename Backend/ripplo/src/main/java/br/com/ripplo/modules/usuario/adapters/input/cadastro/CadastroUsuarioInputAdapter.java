package br.com.ripplo.modules.usuario.adapters.input.cadastro;

import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.modules.usuario.domain.usecases.UsuarioUseCase;
import br.com.ripplo.modules.usuario.ports.input.cadastro.CadastroUsuarioInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CadastroUsuarioInputAdapter implements CadastroUsuarioInputPort {

    private final UsuarioUseCase usuarioUseCase;

    @Override
    public ResponseEntity<CadastroUsuarioInputResponse> cadastrarUsuario(CadastroUsuarioInputRequest cadastroUsuarioInputRequest) {
        return ResponseEntity.ok().body(usuarioUseCase.cadastrarUsuario(cadastroUsuarioInputRequest));
    }
}