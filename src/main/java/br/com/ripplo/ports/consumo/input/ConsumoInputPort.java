package br.com.ripplo.ports.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import org.springframework.http.ResponseEntity;

public interface ConsumoInputPort {

    ResponseEntity<HistoricoConsumoInputResponse> consultaHistoricoConsumo(
            LoginUser loginUser,
            FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum
    );

    ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(
            LoginUser loginUser,
            RegistrarConsumoInputRequest registrarConsumoInputRequest
    );
}
