package br.com.ripplo.domain.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST, reason = "A conta do usuário não está ativa.")
public class ContaUsuarioInativaException extends RuntimeException {

    public ContaUsuarioInativaException(String message) {
        super(message);
    }
}