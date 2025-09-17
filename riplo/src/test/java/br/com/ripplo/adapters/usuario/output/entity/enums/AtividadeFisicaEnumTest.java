package br.com.ripplo.adapters.usuario.output.entity.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: AtividadeFisica")
class AtividadeFisicaEnumTest {

    @Test
    @DisplayName("Deve testar todos os valores do enum AtividadeFisicaEnum")
    void deveTestarTodosOsValoresDoEnumAtividadeFisicaEnum() {

        AtividadeFisicaEnum[] valores = AtividadeFisicaEnum.values();

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(4, valores.length, "O enum deve ter exatamente 4 valores");

        for (AtividadeFisicaEnum valor : valores) {
            assertNotNull(valor.name(), "O nome do valor do enum não deve ser nulo");
            assertNotNull(valor.getDescricao(), "A descrição do valor do enum não deve ser nula");
            assertNotNull(valor.getQuantidadeMinimaExerciciosPorSemana(), "A quantidade mínima de exercícios não deve ser nula");
            assertNotNull(valor.getQuantidadeMaximaExerciciosPorSemana(), "A quantidade máxima de exercícios não deve ser nula");
            assertNotNull(valor.getFatorAjuste(), "O fator de ajuste não deve ser nulo");

            switch (valor) {
                case SEDENTARIO -> {
                    assertEquals("Sedentário", valor.getDescricao());
                    assertEquals(0, valor.getQuantidadeMinimaExerciciosPorSemana());
                    assertEquals(1, valor.getQuantidadeMaximaExerciciosPorSemana());
                    assertEquals(1.0, valor.getFatorAjuste());
                }
                case LEVE -> {
                    assertEquals("Leve", valor.getDescricao());
                    assertEquals(2, valor.getQuantidadeMinimaExerciciosPorSemana());
                    assertEquals(3, valor.getQuantidadeMaximaExerciciosPorSemana());
                    assertEquals(1.2, valor.getFatorAjuste());
                }
                case MODERADO -> {
                    assertEquals("Moderado", valor.getDescricao());
                    assertEquals(3, valor.getQuantidadeMinimaExerciciosPorSemana());
                    assertEquals(5, valor.getQuantidadeMaximaExerciciosPorSemana());
                    assertEquals(1.4, valor.getFatorAjuste());
                }
                case INTENSO -> {
                    assertEquals("Intenso", valor.getDescricao());
                    assertEquals(5, valor.getQuantidadeMinimaExerciciosPorSemana());
                    assertEquals(5, valor.getQuantidadeMaximaExerciciosPorSemana());
                    assertEquals(1.6, valor.getFatorAjuste());
                }
                default -> throw new IllegalArgumentException("Valor inesperado: " + valor);
            }
        }
    }
}