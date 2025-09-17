package br.com.ripplo.adapters.usuario.output.entity.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: Sexo")
class SexoEnumTest {

    @Test
    @DisplayName("Deve testar todos os valores do enum SexoEnum")
    void deveTestarTodosOsValoresDoEnumSexoEnum() {

        SexoEnum[] valores = SexoEnum.values();

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(2, valores.length, "O enum deve ter exatamente 2 valores");

        for (SexoEnum valor : valores) {
            assertNotNull(valor.name(), "O nome do valor do enum não deve ser nulo");
            assertNotNull(valor.getDescricao(), "A descrição do valor do enum não deve ser nula");
            assertNotNull(valor.getFatorAjuste(), "O fator de ajuste do valor do enum não deve ser nulo");

            switch (valor) {
                case MASCULINO -> {
                    assertEquals("Masculino", valor.getDescricao());
                    assertEquals(1.0, valor.getFatorAjuste());
                }
                case FEMININO -> {
                    assertEquals("Feminino", valor.getDescricao());
                    assertEquals(0.9, valor.getFatorAjuste());
                }
                default -> throw new IllegalArgumentException("Valor inesperado: " + valor);
            }
        }
    }
}