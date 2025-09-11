package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Exception: ContaUsuarioInativa")
class ContaUsuarioInativaExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Conta do usuário está inativa.";

        ContaUsuarioInativaException exception =
                new ContaUsuarioInativaException(
                        mensagemEsperada
                );

        assertEquals(mensagemEsperada, exception.getMessage());
    }
}