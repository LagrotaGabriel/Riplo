package br.com.ripplo.ports.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/consumo")
public interface ConsumoInputPort {

    @GetMapping
    ResponseEntity<HistoricoConsumoInputResponse> consultaHistoricoConsumo(
            @AuthenticationPrincipal LoginUser loginUser,
            @RequestParam(value = "filtro-busca", defaultValue = "DIA", required = false) FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum
    );

    @PostMapping
    ResponseEntity<RegistrarConsumoInputResponse> cadastraRegistrarConsumo(
            @AuthenticationPrincipal LoginUser loginUser,
            @Valid @RequestBody RegistrarConsumoInputRequest registrarConsumoInputRequest
    );
}
