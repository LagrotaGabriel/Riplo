package br.com.ripplo.domain.usuario.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exception: PreferenciasUsuarioJaDefinidas")
class PreferenciasUsuarioJaDefinidasExceptionTest {

    @Test
    @DisplayName("Deve criar a excecao com a mensagem correta")
    void deveCriarExcecaoComMensagemCorreta() {

        String mensagemEsperada = "Preferências do usuário já estão definidas.";

        PreferenciasUsuarioJaDefinidasException exception =
                new PreferenciasUsuarioJaDefinidasException(
                        mensagemEsperada
                );

        assert mensagemEsperada.equals(exception.getMessage());
    }
}