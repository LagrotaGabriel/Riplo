package br.com.ripplo.domain.consumo.usecases;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistrarConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

public interface RegistrarConsumoUseCase {

    RegistrarConsumoInputResponse registrarConsumo(
            LoginUser usuarioSessao,
            RegistrarConsumoInputRequest registrarConsumoInputRequest
    );
}
