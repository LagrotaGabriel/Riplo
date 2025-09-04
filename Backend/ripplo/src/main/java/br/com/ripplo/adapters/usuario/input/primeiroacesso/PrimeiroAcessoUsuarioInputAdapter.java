package br.com.ripplo.adapters.usuario.input.primeiroacesso;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.input.primeiroacesso.PrimeiroAcessoUsuarioInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PrimeiroAcessoUsuarioInputAdapter implements PrimeiroAcessoUsuarioInputPort {

    private final UsuarioUseCase usuarioUseCase;

    @Override
    public ResponseEntity<PrimeiroAcessoUsuarioInputResponse> cadastrarPreferenciasUsuario(LoginUser usuarioSessao,
                                                                                           PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest) {

        return ResponseEntity.ok().body(
                usuarioUseCase.cadastrarPreferenciasUsuario(
                        usuarioSessao,
                        primeiroAcessoUsuarioInputRequest
                )
        );
    }
}