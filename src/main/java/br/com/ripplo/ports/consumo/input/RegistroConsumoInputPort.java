package br.com.ripplo.ports.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/consumo/cadastro")
public interface RegistroConsumoInputPort {

    @PostMapping
    ResponseEntity<RegistroConsumoInputResponse> cadastraRegistroConsumo(
            @AuthenticationPrincipal LoginUser loginUser,
            @Valid @RequestBody RegistroConsumoInputRequest registroConsumoInputRequest
    );
}
