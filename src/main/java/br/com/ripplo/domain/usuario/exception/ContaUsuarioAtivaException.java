package br.com.ripplo.domain.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST, reason = "A conta do usuário já está ativa.")
public class ContaUsuarioAtivaException extends RuntimeException {

    public ContaUsuarioAtivaException(String message) {
        super(message);
    }
}