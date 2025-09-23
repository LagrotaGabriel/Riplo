package br.com.ripplo.ports.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistrarConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/consumo/cadastro")
public interface RegistrarConsumoInputPort {

    @PostMapping
    ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(
            @AuthenticationPrincipal LoginUser loginUser,
            @Valid @RequestBody RegistrarConsumoInputRequest registrarConsumoInputRequest
    );
}
