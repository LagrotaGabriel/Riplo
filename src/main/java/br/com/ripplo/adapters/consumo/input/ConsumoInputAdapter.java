package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.domain.consumo.usecases.HistoricoConsumoUseCase;
import br.com.ripplo.domain.consumo.usecases.RegistrarConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.consumo.input.ConsumoInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/consumo")
public class ConsumoInputAdapter implements ConsumoInputPort {

    private final RegistrarConsumoUseCase registrarConsumoUseCase;
    private final HistoricoConsumoUseCase historicoConsumoUseCase;

    @Override
    public ResponseEntity<HistoricoConsumoInputResponse> consultaHistoricoConsumo(LoginUser loginUser,
                                                                                  FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum) {

        return ResponseEntity.ok().body(historicoConsumoUseCase.consultarHistoricoConsumo(loginUser, filtroHistoricoConsumoEnum));
    }

    @Override
    public ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(LoginUser loginUser,
                                                                                  RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(registrarConsumoUseCase.registrarConsumo(loginUser, registrarConsumoInputRequest));
    }
}