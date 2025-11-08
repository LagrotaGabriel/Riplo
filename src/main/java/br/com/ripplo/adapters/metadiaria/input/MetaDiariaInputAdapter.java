package br.com.ripplo.adapters.metadiaria.input;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.domain.metadiaria.usecases.MetaDiariaUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.metadiaria.input.MetaDiariaInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/meta-diaria")
public class MetaDiariaInputAdapter implements MetaDiariaInputPort {

    private final MetaDiariaUseCase metaDiariaUseCase;

    @Override
    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ATIVA')")
    public ResponseEntity<MetaDiariaInputResponse> obtemMetaDiaria(@AuthenticationPrincipal LoginUser loginUser) {

        return ResponseEntity.ok(metaDiariaUseCase.obterMetaDiaria(loginUser));
    }
}