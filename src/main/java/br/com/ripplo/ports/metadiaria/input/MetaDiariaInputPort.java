package br.com.ripplo.ports.metadiaria.input;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/meta-diaria")
public interface MetaDiariaInputPort {

    @GetMapping
    ResponseEntity<MetaDiariaInputResponse> obtemMetaDiaria(
            @AuthenticationPrincipal LoginUser loginUser
    );
}
