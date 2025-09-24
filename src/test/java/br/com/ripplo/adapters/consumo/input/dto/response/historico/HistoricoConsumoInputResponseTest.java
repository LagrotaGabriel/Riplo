package br.com.ripplo.adapters.consumo.input.dto.response.historico;

import br.com.ripplo.adapters.consumo.input.dto.response.historico.mock.ConsumoInputResponseMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: HistoricoConsumoInputResponse")
public class HistoricoConsumoInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        Integer diasConsecutivosHidratacaoEsperados = 5;
        List<ConsumoInputResponse> consumosEsperados = List.of(
                ConsumoInputResponseMock.builder().build(),
                ConsumoInputResponseMock.builder().build()
        );

        // Ação
        HistoricoConsumoInputResponse response = new HistoricoConsumoInputResponse(
                diasConsecutivosHidratacaoEsperados,
                consumosEsperados
        );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(diasConsecutivosHidratacaoEsperados, response.diasConsecutivosHidratacao(), "Dias consecutivos de hidratação devem ser iguais ao esperado");
        assertEquals(consumosEsperados, response.consumos(), "Lista de consumos deve ser igual à esperada");
    }
}