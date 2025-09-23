package br.com.ripplo.domain.consumo.usecases;

import br.com.ripplo.adapters.consumo.input.dto.request.enums.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.HistoricoConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;

public interface HistoricoConsumoUseCase {

    HistoricoConsumoInputResponse consultarHistoricoConsumo(
            LoginUser loginUser,
            FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum
    );
}
