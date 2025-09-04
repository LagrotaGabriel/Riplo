package br.com.ripplo.adapters.usuario.input.login;

import br.com.ripplo.adapters.usuario.input.login.dto.request.LoginInputRequest;
import br.com.ripplo.adapters.usuario.input.login.dto.response.LoginInputResponse;
import br.com.ripplo.infrastructure.security.jwt.JwtService;
import br.com.ripplo.ports.usuario.input.login.LoginInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class LoginInputAdapter implements LoginInputPort {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public ResponseEntity<LoginInputResponse> login(LoginInputRequest loginInputRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginInputRequest.email(), loginInputRequest.senha()));
        return ResponseEntity.ok().body(jwtService.geraTokenJwt(loginInputRequest));
    }
}