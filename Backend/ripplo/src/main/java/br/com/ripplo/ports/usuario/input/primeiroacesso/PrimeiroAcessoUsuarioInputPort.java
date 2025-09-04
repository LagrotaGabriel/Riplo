package br.com.ripplo.ports.usuario.input.primeiroacesso;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/usuarios/primeiro-acesso")
public interface PrimeiroAcessoUsuarioInputPort {

    @PostMapping
    ResponseEntity<PrimeiroAcessoUsuarioInputResponse> cadastrarPreferenciasUsuario(
            @AuthenticationPrincipal LoginUser usuarioSessao,
            @Valid @RequestBody PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest
    );

}
