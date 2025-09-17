package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exception: UsuarioJaExiste")
class UsuarioJaExisteExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Usuário já existe.";

        UsuarioJaExisteException exception =
                new UsuarioJaExisteException(
                        mensagemEsperada
                );

        assert mensagemEsperada.equals(exception.getMessage());
    }
}