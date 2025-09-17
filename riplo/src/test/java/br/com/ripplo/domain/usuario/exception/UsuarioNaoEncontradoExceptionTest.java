package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;

@DisplayName("Exception: UsuarioNaoEncontrado")
class UsuarioNaoEncontradoExceptionTest {

    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Usuário não encontrado.";

        UsuarioNaoEncontradoException exception =
                new UsuarioNaoEncontradoException(
                        mensagemEsperada
                );

        assert mensagemEsperada.equals(exception.getMessage());
    }
}