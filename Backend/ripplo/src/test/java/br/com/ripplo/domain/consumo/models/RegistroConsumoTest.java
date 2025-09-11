package br.com.ripplo.domain.consumo.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: RegistroConsumo")
public class RegistroConsumoTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        Double quantidadeConsumidaEsperada = 500.0;

        RegistroConsumo registroConsumo =
                new RegistroConsumo(
                        idEsperado,
                        dataHoraEsperada,
                        quantidadeConsumidaEsperada
                );

        assertNotNull(registroConsumo);
        assertEquals(idEsperado, registroConsumo.getId());
        assertEquals(dataHoraEsperada, registroConsumo.getDataHoraCadastro());
        assertEquals(quantidadeConsumidaEsperada, registroConsumo.getQuantidadeConsumida());
    }
}