package br.com.ripplo.adapters.metadiaria.input.dto.response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: MetaDiariaInputResponse")
public class MetaDiariaInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        Double metaDoDiaEsperada = 1000.0;
        Double quantidadeIngeridaEsperada = 700.0;
        Double percentualAtingidoEsperado = 70.0;

        // Ação
        MetaDiariaInputResponse response =
                new MetaDiariaInputResponse(
                        metaDoDiaEsperada,
                        quantidadeIngeridaEsperada,
                        percentualAtingidoEsperado
                );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(metaDoDiaEsperada, response.metaDoDia(), "Meta do dia deve ser igual ao esperado");
        assertEquals(quantidadeIngeridaEsperada, response.quantidadeIngerida(), "Quantidade ingerida deve ser igual ao esperado");
        assertEquals(percentualAtingidoEsperado, response.percentualAtingido(), "Percentual atingido deve ser igual ao esperado");
    }
}