package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Exception: ContaUsuarioAtiva")
class ContaUsuarioAtivaExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Conta do usuário já está ativa.";

        ContaUsuarioAtivaException exception =
                new ContaUsuarioAtivaException(
                        mensagemEsperada
                );

        assertEquals(mensagemEsperada, exception.getMessage());
    }
}