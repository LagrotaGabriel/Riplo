package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.domain.consumo.usecases.HistoricoConsumoUseCase;
import br.com.ripplo.domain.consumo.usecases.RegistrarConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.consumo.input.ConsumoInputPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/consumo")
public class ConsumoInputAdapter implements ConsumoInputPort {

    private final RegistrarConsumoUseCase registrarConsumoUseCase;
    private final HistoricoConsumoUseCase historicoConsumoUseCase;

    @Override
    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ATIVA')")
    public ResponseEntity<HistoricoConsumoInputResponse> consultaHistoricoConsumo(@AuthenticationPrincipal LoginUser loginUser,
                                                                                  @RequestParam(value = "filtro-busca", defaultValue = "DIA", required = false) FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum) {

        return ResponseEntity.ok().body(historicoConsumoUseCase.consultarHistoricoConsumo(loginUser, filtroHistoricoConsumoEnum));
    }

    @Override
    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ATIVA')")
    public ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(@AuthenticationPrincipal LoginUser loginUser,
                                                                                  @Valid @RequestBody RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        return ResponseEntity.status(HttpStatus.CREATED).body(registrarConsumoUseCase.registrarConsumo(loginUser, registrarConsumoInputRequest));
    }
}