package br.com.ripplo.domain.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST, reason = "As preferências do usuário já foram definidas.")
public class PreferenciasUsuarioJaDefinidasException extends RuntimeException {

    public PreferenciasUsuarioJaDefinidasException(String message) {
        super(message);
    }
}