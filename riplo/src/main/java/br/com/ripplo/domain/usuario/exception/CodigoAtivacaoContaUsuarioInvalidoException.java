package br.com.ripplo.domain.usuario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Código de ativação da conta de usuário inválido.")
public class CodigoAtivacaoContaUsuarioInvalidoException extends RuntimeException {

    public CodigoAtivacaoContaUsuarioInvalidoException(String message) {
        super(message);
    }
}