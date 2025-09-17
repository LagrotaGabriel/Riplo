package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: PrimeiroAcessoUsuarioInputResponse")
public class PrimeiroAcessoUsuarioInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dado de entrada
        Double metaDiariaEmMlEsperada = 2000.0;

        // Ação
        PrimeiroAcessoUsuarioInputResponse response =
                new PrimeiroAcessoUsuarioInputResponse(metaDiariaEmMlEsperada);

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(metaDiariaEmMlEsperada, response.metaDiariaEmMl(), "Meta diária em ml deve ser igual ao esperado");
    }
}