package br.com.ripplo.adapters.consumo.input.dto.request;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: RegistroConsumoInputRequest")
public class RegistroConsumoInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        Double quantidadeConsumidaEsperada = 600.0;

        // Ação
        RegistroConsumoInputRequest request =
                new RegistroConsumoInputRequest(
                        quantidadeConsumidaEsperada
                );

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(quantidadeConsumidaEsperada, request.quantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }
}