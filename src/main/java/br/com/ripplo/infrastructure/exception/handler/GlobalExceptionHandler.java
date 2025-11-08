package br.com.ripplo.infrastructure.exception.handler;

import br.com.ripplo.domain.usuario.exception.*;
import br.com.ripplo.infrastructure.exception.models.ErroApi;
import jakarta.annotation.Nonnull;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CodigoAtivacaoContaUsuarioInvalidoException.class)
    public ResponseEntity<ErroApi> codigoAtivacaoContaUsuarioInvalidoExceptionHandler(HttpServletRequest req,
                                                                                      CodigoAtivacaoContaUsuarioInvalidoException exception) {

        HttpStatus statusHttp = HttpStatus.BAD_REQUEST;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }

    @ExceptionHandler(ContaUsuarioAtivaException.class)
    public ResponseEntity<ErroApi> contaUsuarioAtivaExceptionHandler(HttpServletRequest req,
                                                                     ContaUsuarioAtivaException exception) {

        HttpStatus statusHttp = HttpStatus.BAD_REQUEST;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }

    @ExceptionHandler(ContaUsuarioInativaException.class)
    public ResponseEntity<ErroApi> contaUsuarioInativaExceptionHandler(HttpServletRequest req,
                                                                       ContaUsuarioInativaException exception) {

        HttpStatus statusHttp = HttpStatus.BAD_REQUEST;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }

    @ExceptionHandler(PreferenciasUsuarioJaDefinidasException.class)
    public ResponseEntity<ErroApi> PreferenciasUsuarioJaDefinidasExceptionHandler(HttpServletRequest req,
                                                                                  PreferenciasUsuarioJaDefinidasException exception) {

        HttpStatus statusHttp = HttpStatus.BAD_REQUEST;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }

    @ExceptionHandler(UsuarioJaExisteException.class)
    public ResponseEntity<ErroApi> UsuarioJaExisteExceptionHandler(HttpServletRequest req,
                                                                   UsuarioJaExisteException exception) {

        HttpStatus statusHttp = HttpStatus.CONFLICT;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<ErroApi> UsuarioNaoEncontradoExceptionHandler(HttpServletRequest req,
                                                                        UsuarioNaoEncontradoException exception) {

        HttpStatus statusHttp = HttpStatus.NOT_FOUND;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro(exception.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroApi> genericExceptionHandler(HttpServletRequest req,
                                                           Exception ex) {

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(HttpStatus.INTERNAL_SERVER_ERROR)
                        .mensagemErro(ex.getMessage())
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erroApi);
    }

    @Nonnull
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex, WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> handleConstraintViolationException(ConstraintViolationException ex, WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
            String fieldName = violation.getPropertyPath().toString();
            String errorMessage = violation.getMessage();
            errors.put(fieldName, errorMessage);
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErroApi> handleAuthorizationDeniedException(HttpServletRequest req,
                                                                     AuthorizationDeniedException forbidden) {

        HttpStatus statusHttp = HttpStatus.FORBIDDEN;

        ErroApi erroApi =
                ErroApi.builder()
                        .dataHora(LocalDateTime.now().toString())
                        .statusHttp(statusHttp)
                        .mensagemErro("Acesso não liberado para este recurso. Verifique suas permissões e tente novamente.")
                        .caminhoApi(req.getRequestURI())
                        .build();

        return ResponseEntity.status(statusHttp).body(erroApi);
    }
}