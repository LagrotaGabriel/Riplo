package br.com.ripplo.domain.email.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Erro no envio do e-mail")
public class EmailException extends RuntimeException {

    public EmailException(String message) {
        super(message);
    }
}