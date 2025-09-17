package br.com.ripplo.adapters.usuario.input.login;

import br.com.ripplo.adapters.usuario.input.login.dto.request.LoginInputRequest;
import br.com.ripplo.adapters.usuario.input.login.dto.request.mock.LoginInputRequestMock;
import br.com.ripplo.adapters.usuario.input.login.dto.response.LoginInputResponse;
import br.com.ripplo.adapters.usuario.input.login.dto.response.mock.LoginInputResponseMock;
import br.com.ripplo.infrastructure.security.jwt.JwtService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Adapter: LoginInput")
class LoginInputAdapterTest {

    @InjectMocks
    LoginInputAdapter loginInputAdapter;

    @Mock
    AuthenticationManager authenticationManager;

    @Mock
    JwtService jwtService;

    @Test
    @DisplayName("Deve testar login")
    void deveTestarLogin() {

        LoginInputRequest loginInputRequest = LoginInputRequestMock.builder().build();
        LoginInputResponse loginInputResponse = LoginInputResponseMock.builder().build();

        when(jwtService.geraTokenJwt(loginInputRequest)).thenReturn(loginInputResponse);

        ResponseEntity<LoginInputResponse> response = loginInputAdapter.login(loginInputRequest);

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(ResponseEntity.ok().body(loginInputResponse), response);
        assertEquals(response.getStatusCode(), HttpStatusCode.valueOf(HttpStatus.OK.value()));
    }
}