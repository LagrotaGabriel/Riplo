package br.com.ripplo.modules.usuario.ports.input.cadastro;

import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;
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
}
