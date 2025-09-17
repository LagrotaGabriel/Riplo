package br.com.ripplo.adapters.usuario.output.entity.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Enum: StatusConta")
class StatusContaEnumTest {

    @Test
    @DisplayName("Deve testar todos os valores do enum StatusContaEnum")
    void deveTestarTodosOsValoresDoEnumStatusContaEnum() {

        StatusContaEnum[] valores = StatusContaEnum.values();

        assertNotNull(valores, "O array de valores do enum não deve ser nulo");
        assertEquals(4, valores.length, "O enum deve ter exatamente 4 valores");

        for (StatusContaEnum valor : valores) {
            assertNotNull(valor.name(), "O nome do valor do enum não deve ser nulo");
            assertNotNull(valor.getDescricao(), "A descrição do valor do enum não deve ser nula");

            switch (valor) {
                case CRIADA_SEM_VERIFICACAO_EMAIL ->
                        assertEquals("Conta criada sem verificação de email", valor.getDescricao());
                case VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS ->
                        assertEquals("Conta verificada sem preenchimento de preferências", valor.getDescricao());
                case ATIVA -> assertEquals("Conta ativa", valor.getDescricao());
                case INATIVA -> assertEquals("Conta inativa", valor.getDescricao());
                default -> throw new IllegalArgumentException("Valor inesperado: " + valor);
            }
        }
    }
}