package br.com.ripplo.adapters.usuario.input.cadastro.dto.request;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: ReenvioEmailInputRequest")
public class ReenvioEmailInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        String emailEsperado = "gabriellagrota@gmail.com";

        // Ação
        ReenvioEmailInputRequest request = new ReenvioEmailInputRequest(emailEsperado);

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(emailEsperado, request.email(), "E-mail deve ser igual ao esperado");
    }
}