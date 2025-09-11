package br.com.ripplo.adapters.usuario.output.entity.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: UnidadeMedidaLiquido")
class UnidadeMedidaLiquidoEnumTest {

    @Test
    @DisplayName("Deve testar os valores do enum UnidadeMedidaLiquidoEnum")
    void deveTestarOsValoresDoEnumUnidadeMedidaLiquidoEnum() {

        UnidadeMedidaLiquidoEnum[] valores = UnidadeMedidaLiquidoEnum.values();
        UnidadeMedidaLiquidoEnum valorML = valores[0];
        UnidadeMedidaLiquidoEnum valorLitro = valores[1];

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(2, valores.length, "O enum deve ter exatamente 2 valores");

        assertEquals("ML", valorML.name(), "O nome do primeiro valor deve ser 'ML'");
        assertEquals(valorML.getDescricao(), "Mililitro", "A descrição de ML deve ser 'Mililitro'");

        assertEquals("LITRO", valorLitro.name(), "O nome do segundo valor deve ser 'LITRO'");
        assertEquals(valorLitro.getDescricao(), "Litro", "A descrição de LITRO deve ser 'Litro'");
    }
}