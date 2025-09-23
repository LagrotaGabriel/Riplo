package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistrarConsumoInputResponse;
import br.com.ripplo.domain.consumo.usecases.RegistrarConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.consumo.input.RegistrarConsumoInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegistrarConsumoInputAdapter implements RegistrarConsumoInputPort {

    private final RegistrarConsumoUseCase registrarConsumoUseCase;

    @Override
    public ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(LoginUser loginUser,
                                                                                RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(registrarConsumoUseCase.registrarConsumo(loginUser, registrarConsumoInputRequest));
    }
}