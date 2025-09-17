package br.com.ripplo.adapters.usuario.input.cadastro.dto.request;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: AtivacaoUsuarioInputRequest")
public class AtivacaoUsuarioInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        String emailEsperado = "gabriellagrota23@gmail.com";
        Integer codigoEsperado = 9202;

        // Ação
        AtivacaoUsuarioInputRequest request =
                new AtivacaoUsuarioInputRequest(
                        emailEsperado,
                        codigoEsperado
                );

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(emailEsperado, request.email(), "E-mail deve ser igual ao esperado");
        assertEquals(codigoEsperado, request.codigo(), "Código deve ser igual ao esperado");
    }
}