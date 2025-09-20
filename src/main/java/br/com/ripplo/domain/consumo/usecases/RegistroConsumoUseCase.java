package br.com.ripplo.domain.consumo.usecases;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

public interface RegistroConsumoUseCase {

    RegistroConsumoInputResponse registrarConsumo(
            LoginUser usuarioSessao,
            RegistroConsumoInputRequest registroConsumoInputRequest
    );
}
