package br.com.ripplo.intrastructure.exception.handler;

import br.com.ripplo.domain.usuario.exception.*;
import br.com.ripplo.infrastructure.exception.handler.GlobalExceptionHandler;
import br.com.ripplo.infrastructure.exception.models.ErroApi;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.WebRequest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@DisplayName("Handler: GlobalExceptionHandler")
public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @Mock
    private WebRequest webRequest;

    @Mock
    private HttpServletRequest request;

    @Mock
    private ConstraintViolation<Object> constraintViolation;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new GlobalExceptionHandler();
        when(request.getRequestURI()).thenReturn("/api/test");
    }

    @Test
    @DisplayName("Deve tratar CodigoAtivacaoContaUsuarioInvalidoException")
    void deveTratarCodigoAtivacaoContaUsuarioInvalidoException() {
        CodigoAtivacaoContaUsuarioInvalidoException exception = new CodigoAtivacaoContaUsuarioInvalidoException("Código inválido");

        ResponseEntity<ErroApi> response = handler.codigoAtivacaoContaUsuarioInvalidoExceptionHandler(request, exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Código inválido", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar ContaUsuarioAtivaException")
    void deveTratarContaUsuarioAtivaException() {
        ContaUsuarioAtivaException exception = new ContaUsuarioAtivaException("Conta já ativa");

        ResponseEntity<ErroApi> response = handler.contaUsuarioAtivaExceptionHandler(request, exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Conta já ativa", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar ContaUsuarioInativaException")
    void deveTratarContaUsuarioInativaException() {
        ContaUsuarioInativaException exception = new ContaUsuarioInativaException("Conta inativa");

        ResponseEntity<ErroApi> response = handler.contaUsuarioInativaExceptionHandler(request, exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Conta inativa", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar PreferenciasUsuarioJaDefinidasException")
    void deveTratarPreferenciasUsuarioJaDefinidasException() {
        PreferenciasUsuarioJaDefinidasException exception = new PreferenciasUsuarioJaDefinidasException("Preferências já definidas");

        ResponseEntity<ErroApi> response = handler.PreferenciasUsuarioJaDefinidasExceptionHandler(request, exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Preferências já definidas", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar UsuarioJaExisteException")
    void deveTratarUsuarioJaExisteException() {
        UsuarioJaExisteException exception = new UsuarioJaExisteException("Usuário já existe");

        ResponseEntity<ErroApi> response = handler.UsuarioJaExisteExceptionHandler(request, exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Usuário já existe", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar UsuarioNaoEncontradoException")
    void deveTratarUsuarioNaoEncontradoException() {
        UsuarioNaoEncontradoException exception = new UsuarioNaoEncontradoException("Usuário não encontrado");

        ResponseEntity<ErroApi> response = handler.UsuarioNaoEncontradoExceptionHandler(request, exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Usuário não encontrado", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar exceções genéricas")
    void deveTratarExcecoesGenericas() {
        Exception exception = new Exception("Erro genérico");

        ResponseEntity<ErroApi> response = handler.genericExceptionHandler(request, exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Erro genérico", response.getBody().getMensagemErro());
        assertEquals("/api/test", response.getBody().getCaminhoApi());
    }

    @Test
    @DisplayName("Deve tratar MethodArgumentNotValidException")
    void deveTratarMethodArgumentNotValidException() {

        BindingResult bindingResult = mock(BindingResult.class);
        MethodArgumentNotValidException exception = mock(MethodArgumentNotValidException.class);
        WebRequest request = mock(WebRequest.class);

        FieldError fieldError = new FieldError("objectName", "field", "Field cannot be empty");
        when(bindingResult.getFieldErrors()).thenReturn(Collections.singletonList(fieldError));
        when(exception.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<Object> response = handler.handleValidationExceptions(exception, request);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertInstanceOf(Map.class, response.getBody());
        assertEquals("Field cannot be empty", ((Map<?, ?>) response.getBody()).get("field"));
    }

    @Test
    @DisplayName("Deve tratar ConstraintViolationException")
    void deveTratarConstraintViolationException() {

        String fieldName = "testField";
        String errorMessage = "Invalid value";

        Path mockPath = mock(Path.class);
        when(mockPath.toString()).thenReturn(fieldName);
        when(constraintViolation.getPropertyPath()).thenReturn(mockPath);
        when(constraintViolation.getMessage()).thenReturn(errorMessage);

        ConstraintViolationException exception = new ConstraintViolationException(
                new HashSet<>(Collections.singletonList(constraintViolation))
        );

        ResponseEntity<Object> response = handler.handleConstraintViolationException(exception, webRequest);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        @SuppressWarnings("unchecked")
        Map<String, String> errors = (Map<String, String>) response.getBody();
        assert errors != null;
        assertEquals(1, errors.size());
        assertEquals(errorMessage, errors.get(fieldName));
    }
}