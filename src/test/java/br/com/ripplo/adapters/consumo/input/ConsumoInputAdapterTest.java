package br.com.ripplo.adapters.consumo.input;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.mock.RegistrarConsumoInputRequestMock;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.mock.RegistrarConsumoInputResponseMock;
import br.com.ripplo.domain.consumo.usecases.RegistrarConsumoUseCase;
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
@DisplayName("Adapter: RegistrarConsumoInputAdapter")
class ConsumoInputAdapterTest {

    @InjectMocks
    ConsumoInputAdapter registrarConsumoInputAdapter;

    @Mock
    RegistrarConsumoUseCase registrarConsumoUseCase;

    @Test
    @DisplayName("Deve testar método cadastrarUsuario")
    void deveTestarMetodoCadastrarUsuario() {

        LoginUser loginUserMock = LoginUserMock.builder().build();
        RegistrarConsumoInputRequest registrarConsumoInputRequestMock = RegistrarConsumoInputRequestMock.builder().build();
        RegistrarConsumoInputResponse registrarConsumoInputResponseMock = RegistrarConsumoInputResponseMock.builder().build();

        when(registrarConsumoUseCase.registrarConsumo(loginUserMock, registrarConsumoInputRequestMock)).thenReturn(registrarConsumoInputResponseMock);

        ResponseEntity<RegistrarConsumoInputResponse> responseEntity =
                registrarConsumoInputAdapter.cadastraRegistrarConsumo(
                        loginUserMock,
                        registrarConsumoInputRequestMock
                );

        assertNotNull(responseEntity, "ResponseEntity não deveria ser nulo");
        assertNotNull(responseEntity.getBody(), "Body não deveria ser nulo");
        assertEquals(responseEntity.getBody(), registrarConsumoInputResponseMock, "Body deveria ser igual ao mock");
        assertEquals(responseEntity.getStatusCode(), HttpStatusCode.valueOf(201), "Deveria ser 201");
    }
}