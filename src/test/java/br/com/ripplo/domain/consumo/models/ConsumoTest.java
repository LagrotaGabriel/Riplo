package br.com.ripplo.domain.consumo.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: Consumo")
public class ConsumoTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        Double quantidadeConsumidaEsperada = 500.0;

        // Ação
        Consumo consumo =
                new Consumo(
                        idEsperado,
                        dataHoraEsperada,
                        quantidadeConsumidaEsperada
                );

        // Verificações
        assertNotNull(consumo, "RegistroConsumo não deve ser nulo");
        assertEquals(idEsperado, consumo.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, consumo.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(quantidadeConsumidaEsperada, consumo.getQuantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }
}