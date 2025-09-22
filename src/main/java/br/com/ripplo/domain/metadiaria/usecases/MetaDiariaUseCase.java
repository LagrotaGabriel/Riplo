package br.com.ripplo.domain.metadiaria.usecases;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

public interface MetaDiariaUseCase {

    MetaDiariaInputResponse obterMetaDiaria(LoginUser loginUser);
}
