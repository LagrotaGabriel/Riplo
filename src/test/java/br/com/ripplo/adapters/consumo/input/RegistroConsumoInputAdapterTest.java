package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.mock.RegistroConsumoInputRequestMock;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.mock.RegistroConsumoInputResponseMock;
import br.com.ripplo.domain.consumo.usecases.RegistroConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.intrastructure.security.user.models.mock.LoginUserMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Adapter: RegistroConsumoInputAdapter")
class RegistroConsumoInputAdapterTest {

    @InjectMocks
    RegistroConsumoInputAdapter registroConsumoInputAdapter;

    @Mock
    RegistroConsumoUseCase registroConsumoUseCase;

    @Test
    @DisplayName("Deve testar método cadastrarUsuario")
    void deveTestarMetodoCadastrarUsuario() {

        LoginUser loginUserMock = LoginUserMock.builder().build();
        RegistroConsumoInputRequest registroConsumoInputRequestMock = RegistroConsumoInputRequestMock.builder().build();
        RegistroConsumoInputResponse registroConsumoInputResponseMock = RegistroConsumoInputResponseMock.builder().build();

        when(registroConsumoUseCase.registrarConsumo(loginUserMock, registroConsumoInputRequestMock)).thenReturn(registroConsumoInputResponseMock);

        ResponseEntity<RegistroConsumoInputResponse> responseEntity =
                registroConsumoInputAdapter.cadastraRegistroConsumo(
                        loginUserMock,
                        registroConsumoInputRequestMock
                );

        assertNotNull(responseEntity, "ResponseEntity não deveria ser nulo");
        assertNotNull(responseEntity.getBody(), "Body não deveria ser nulo");
        assertEquals(responseEntity.getBody(), registroConsumoInputResponseMock, "Body deveria ser igual ao mock");
        assertEquals(responseEntity.getStatusCode(), HttpStatusCode.valueOf(201), "Deveria ser 201");
    }
}