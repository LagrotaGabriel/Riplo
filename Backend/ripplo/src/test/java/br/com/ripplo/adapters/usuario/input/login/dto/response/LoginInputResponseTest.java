package br.com.ripplo.adapters.usuario.input.login.dto.response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: LoginInputResponse")
public class LoginInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        Date dataHoraLoginEsperada = new Date();
        Date dataHoraFimSessaoEsperada = new Date(System.currentTimeMillis() + 3600000);
        String tokenJwtEsperado = "tokenJwtExemplo123";

        // Ação
        LoginInputResponse response =
                new LoginInputResponse(
                        dataHoraLoginEsperada,
                        dataHoraFimSessaoEsperada,
                        tokenJwtEsperado
                );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(dataHoraLoginEsperada, response.dataHoraLogin(), "Data e hora do login devem ser iguais ao esperado");
        assertEquals(dataHoraFimSessaoEsperada, response.dataHoraFimSessao(), "Data e hora do fim da sessão devem ser iguais ao esperado");
        assertEquals(tokenJwtEsperado, response.tokenJwt(), "Token JWT deve ser igual ao esperado");
    }
}