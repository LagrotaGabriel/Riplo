package br.com.ripplo.adapters.consumo.input.dto.request.historico;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: FiltroHistoricoConsumoEnum")
class FiltroHistoricoConsumoEnumTest {

    @Test
    @DisplayName("Deve testar todos os valores do enum FiltroHistoricoConsumoEnum")
    void deveTestarTodosOsValoresDoEnumFiltroHistoricoConsumoEnum() {

        FiltroHistoricoConsumoEnum[] valores = FiltroHistoricoConsumoEnum.values();

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(3, valores.length, "O enum deve ter exatamente 3 valores");

        for (FiltroHistoricoConsumoEnum valor : valores) {

            assertNotNull(valor.name(), "O nome do valor do enum não deve ser nulo");
            assertNotNull(valor.getCodigo(), "O código do enum não deve ser nulo");
            assertNotNull(valor.getDescricao(), "A descrição do enum não deve ser nula");

            switch (valor) {
                case DIA -> {
                    assertEquals(0, valor.getCodigo());
                    assertEquals("Dia", valor.getDescricao());
                }
                case SEMANA -> {
                    assertEquals(1, valor.getCodigo());
                    assertEquals("Semana", valor.getDescricao());
                }
                case MES -> {
                    assertEquals(2, valor.getCodigo());
                    assertEquals("Mês", valor.getDescricao());
                }
                default -> throw new IllegalArgumentException("Valor inesperado: " + valor);
            }
        }
    }
}