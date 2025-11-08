package br.com.ripplo.adapters.usuario.input.primeiroacesso;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.mock.PrimeiroAcessoUsuarioInputRequestMock;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.mock.PrimeiroAcessoUsuarioInputResponseMock;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Adapter: PrimeiroAcessoUsuarioInputAdapter")
class PrimeiroAcessoUsuarioInputAdapterTest {

    @InjectMocks
    PrimeiroAcessoUsuarioInputAdapter primeiroAcessoUsuarioInputAdapter;

    @Mock
    UsuarioUseCase usuarioUseCase;

    @Test
    @DisplayName("Deve testar cadastrarPreferenciasUsuario")
    void deveTestarCadastrarPreferenciasUsuario() {

        LoginUser usuarioSessao =
                new LoginUser(
                        UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92"),
                        "gabriellagrota@gmail.com",
                        "123",
                        StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS
                );

        PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest = PrimeiroAcessoUsuarioInputRequestMock.builder().build();
        PrimeiroAcessoUsuarioInputResponse primeiroAcessoUsuarioInputResponse = PrimeiroAcessoUsuarioInputResponseMock.builder().build();

        when(usuarioUseCase.cadastrarPreferenciasUsuario(usuarioSessao, primeiroAcessoUsuarioInputRequest)).thenReturn(primeiroAcessoUsuarioInputResponse);

        ResponseEntity<PrimeiroAcessoUsuarioInputResponse> response =
                primeiroAcessoUsuarioInputAdapter.cadastrarPreferenciasUsuario(
                        usuarioSessao,
                        primeiroAcessoUsuarioInputRequest
                );

        assertNotNull(response, "ResponseEntity não deveria ser nulo");
        assertNotNull(response.getBody(), "Body não deveria ser nulo");
        assertEquals(ResponseEntity.ok().body(primeiroAcessoUsuarioInputResponse), response, "Response deveria ser igual ao esperado");
        assertEquals(response.getStatusCode(), HttpStatusCode.valueOf(HttpStatus.OK.value()), "Status code deveria ser 200");
    }
}