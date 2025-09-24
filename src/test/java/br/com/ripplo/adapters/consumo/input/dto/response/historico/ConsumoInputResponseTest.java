package br.com.ripplo.adapters.consumo.input.dto.response.historico;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: ConsumoInputResponse")
public class ConsumoInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        String dataHoraConsumoEsperada = "2023-10-01T10:00:00";
        Double quantidadeConsumoEsperada = 150.0;

        // Ação
        ConsumoInputResponse response =
                new ConsumoInputResponse(
                        dataHoraConsumoEsperada,
                        quantidadeConsumoEsperada
                );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(dataHoraConsumoEsperada, response.dataHoraConsumo(), "Data e hora do consumo devem ser iguais ao esperado");
        assertEquals(quantidadeConsumoEsperada, response.quantidadeConsumo(), "Quantidade de consumo deve ser igual ao esperado");
    }
}