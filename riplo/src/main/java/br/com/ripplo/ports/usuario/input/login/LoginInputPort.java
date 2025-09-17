package br.com.ripplo.ports.usuario.input.login;

import br.com.ripplo.adapters.usuario.input.login.dto.request.LoginInputRequest;
import br.com.ripplo.adapters.usuario.input.login.dto.response.LoginInputResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/usuarios/login")
public interface LoginInputPort {

    @PostMapping
    ResponseEntity<LoginInputResponse> login(
            @Valid @RequestBody LoginInputRequest loginInputRequest
    );
}
