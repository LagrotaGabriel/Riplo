package br.com.ripplo.domain.email.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Exception: Email")
class EmailExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarAExcecaoComAMensagemCorreta() {

        String mensagemEsperada = "Erro ao enviar o e-mail";

        EmailException exception =
                new EmailException(
                        mensagemEsperada
                );

        assertEquals(mensagemEsperada, exception.getMessage());
    }
}