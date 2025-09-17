package br.com.ripplo.adapters.usuario.input.cadastro;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.ReenvioEmailInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock.AtivacaoUsuarioInputRequestMock;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock.CadastroUsuarioInputRequestMock;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.mock.ReenvioEmailInputRequestMock;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.mock.CadastroUsuarioInputResponseMock;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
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
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Adapter: CadastroUsuarioInputAdapter")
class CadastroUsuarioInputAdapterTest {

    @InjectMocks
    CadastroUsuarioInputAdapter cadastroUsuarioInputAdapter;

    @Mock
    UsuarioUseCase usuarioUseCase;

    @Test
    @DisplayName("Deve testar método cadastrarUsuario")
    void deveTestarMetodoCadastrarUsuario() {

        CadastroUsuarioInputRequest cadastroUsuarioInputRequest = CadastroUsuarioInputRequestMock.builder().build();
        CadastroUsuarioInputResponse cadastroUsuarioInputResponse = CadastroUsuarioInputResponseMock.builder().build();

        when(usuarioUseCase.cadastrarUsuario(cadastroUsuarioInputRequest)).thenReturn(cadastroUsuarioInputResponse);

        ResponseEntity<CadastroUsuarioInputResponse> cadastroUsuarioInputResponseResponseEntity =
                cadastroUsuarioInputAdapter.cadastrarUsuario(
                        cadastroUsuarioInputRequest
                );

        assertNotNull(cadastroUsuarioInputResponseResponseEntity, () -> "ResponseEntity não deveria ser nulo");
        assertNotNull(cadastroUsuarioInputResponseResponseEntity.getBody(), () -> "Body não deveria ser nulo");
        assertNotNull(cadastroUsuarioInputResponseResponseEntity.getBody().id(), () -> "Id não deveria ser nulo");
        assertEquals(cadastroUsuarioInputResponseResponseEntity.getStatusCode(), HttpStatusCode.valueOf(201), () -> "Deveria ser 201");
    }

    @Test
    @DisplayName("Deve testar método reenviarEmailAtivacao")
    void deveTestarMetodoReenviarEmailAtivacao() {

        ReenvioEmailInputRequest reenvioEmailInputRequest = ReenvioEmailInputRequestMock.builder().build();

        doNothing().when(usuarioUseCase).reenviarEmailAtivacao(reenvioEmailInputRequest.email());

        ResponseEntity<Void> responseEntity = cadastroUsuarioInputAdapter.reenviarEmailAtivacao(reenvioEmailInputRequest);

        assertNotNull(responseEntity, () -> "ResponseEntity não deveria ser nulo");
        assertEquals(responseEntity.getStatusCode(), HttpStatusCode.valueOf(204), () -> "Deveria ser 204");
    }

    @Test
    @DisplayName("Deve testar método ativarContaUsuario")
    void deveTestarMetodoAtivarContaUsuario() {

        AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest = AtivacaoUsuarioInputRequestMock.builder().build();

        doNothing().when(usuarioUseCase).ativarContaUsuario(ativacaoUsuarioInputRequest);

        ResponseEntity<Void> responseEntity = cadastroUsuarioInputAdapter.ativarContaUsuario(ativacaoUsuarioInputRequest);

        assertNotNull(responseEntity, () -> "ResponseEntity não deveria ser nulo");
        assertEquals(responseEntity.getStatusCode(), HttpStatusCode.valueOf(204), () -> "Deveria ser 204");
    }
}