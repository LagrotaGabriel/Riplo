package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Exception: CodigoAtivacaoContaUsuarioInvalido")
class CodigoAtivacaoContaUsuarioInvalidoExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Código de ativação da conta do usuário é inválido.";

        CodigoAtivacaoContaUsuarioInvalidoException exception =
                new CodigoAtivacaoContaUsuarioInvalidoException(
                        mensagemEsperada
                );

        assertEquals(mensagemEsperada, exception.getMessage());
    }
}