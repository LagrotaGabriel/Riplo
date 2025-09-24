package br.com.ripplo.domain.consumo.usecases;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

public interface RegistrarConsumoUseCase {

    RegistrarConsumoInputResponse registrarConsumo(
            LoginUser usuarioSessao,
            RegistrarConsumoInputRequest registrarConsumoInputRequest
    );
}
