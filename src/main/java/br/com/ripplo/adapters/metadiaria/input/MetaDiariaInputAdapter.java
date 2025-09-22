package br.com.ripplo.adapters.metadiaria.input;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.domain.metadiaria.usecases.MetaDiariaUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.metadiaria.input.MetaDiariaInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MetaDiariaInputAdapter implements MetaDiariaInputPort {

    private final MetaDiariaUseCase metaDiariaUseCase;

    @Override
    public ResponseEntity<MetaDiariaInputResponse> obtemMetaDiaria(LoginUser loginUser) {
        return ResponseEntity.ok(metaDiariaUseCase.obterMetaDiaria(loginUser));
    }
}