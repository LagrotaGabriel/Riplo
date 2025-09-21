package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.domain.consumo.usecases.RegistroConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.consumo.input.RegistroConsumoInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegistroConsumoInputAdapter implements RegistroConsumoInputPort {

    private final RegistroConsumoUseCase registroConsumoUseCase;

    @Override
    public ResponseEntity<RegistroConsumoInputResponse> cadastraRegistroConsumo(LoginUser loginUser,
                                                                                RegistroConsumoInputRequest registroConsumoInputRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(registroConsumoUseCase.registrarConsumo(loginUser, registroConsumoInputRequest));
    }
}