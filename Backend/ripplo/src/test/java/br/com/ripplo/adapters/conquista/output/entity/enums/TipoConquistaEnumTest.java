package br.com.ripplo.adapters.conquista.output.entity.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: TipoConquista")
class TipoConquistaEnumTest {

    @Test
    @DisplayName("Deve testar todos os valores do enum TipoConquistaEnum")
    void deveTestarTodosOsValoresDoEnumTipoConquistaEnum() {

        TipoConquistaEnum[] valores = TipoConquistaEnum.values();

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(6, valores.length, "O enum deve ter exatamente 6 valores");

        for (TipoConquistaEnum valor : valores) {
            assertNotNull(valor.name(), "O nome do valor do enum não deve ser nulo");
            assertNotNull(valor.getNome(), "O nome da conquista não deve ser nulo");
            assertNotNull(valor.getDescricao(), "A descrição da conquista não deve ser nula");

            switch (valor) {
                case PRIMEIRO_GOLE -> {
                    assertEquals("Primeiro Gole", valor.getNome());
                    assertEquals("Registre o primeiro consumo de água", valor.getDescricao());
                }
                case NOVATO -> {
                    assertEquals("Novato", valor.getNome());
                    assertEquals("Cumpra a sua meta de consumo de água pela primeira vez", valor.getDescricao());
                }
                case UM_NOVO_HABITO -> {
                    assertEquals("Um Novo Hábito", valor.getNome());
                    assertEquals("Atinja sua meta diária por 3 dias seguidos", valor.getDescricao());
                }
                case FLEXIONANDO_OS_MUSCULOS -> {
                    assertEquals("Flexionando os Músculos", valor.getNome());
                    assertEquals("Atinja sua meta diária por 7 dias seguidos", valor.getDescricao());
                }
                case TORRE_DE_FORCA -> {
                    assertEquals("Torre de Força", valor.getNome());
                    assertEquals("Atinja sua meta diária por 15 dias seguidos", valor.getDescricao());
                }
                case HABITO_FORMADO -> {
                    assertEquals("Hábito formado", valor.getNome());
                    assertEquals("Atinja sua meta diária por 30 dias seguidos", valor.getDescricao());
                }
                default -> throw new IllegalArgumentException("Valor inesperado: " + valor);
            }
        }
    }
}