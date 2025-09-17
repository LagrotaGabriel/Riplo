package br.com.ripplo.adapters.usuario.input.login.dto.request;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: LoginInputRequest")
public class LoginInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        String emailEsperado = "gabriellagrota@gmail.com";
        String senhaEsperada = "123";

        // Ação
        LoginInputRequest request =
                new LoginInputRequest(
                        emailEsperado,
                        senhaEsperada
                );

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(emailEsperado, request.email(), "E-mail deve ser igual ao esperado");
        assertEquals(senhaEsperada, request.senha(), "Senha deve ser igual ao esperado");
    }
}