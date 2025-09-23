package br.com.ripplo.adapters.consumo.output.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Entity: ConsumoEntity")
public class ConsumoEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        Double quantidadeConsumidaEsperada = 500.0;

        // Ação
        ConsumoEntity consumoEntity =
                new ConsumoEntity(
                        idEsperado,
                        dataHoraEsperada,
                        quantidadeConsumidaEsperada
                );

        // Verificações
        assertNotNull(consumoEntity, "ConsumoEntity não deve ser nulo");
        assertEquals(idEsperado, consumoEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, consumoEntity.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(quantidadeConsumidaEsperada, consumoEntity.getQuantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraEsperada = LocalDateTime.now();
        Double quantidadeConsumidaEsperada = 750.0;

        // Ação
        ConsumoEntity consumoEntity = new ConsumoEntity();
        consumoEntity.setId(idEsperado);
        consumoEntity.setDataHoraCadastro(dataHoraEsperada);
        consumoEntity.setQuantidadeConsumida(quantidadeConsumidaEsperada);

        // Verificações
        assertEquals(idEsperado, consumoEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, consumoEntity.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(quantidadeConsumidaEsperada, consumoEntity.getQuantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDateTime dataHoraCadastro = LocalDateTime.now();
        Double quantidadeConsumida = 1000.0;

        // Ação
        ConsumoEntity consumoEntity =
                new ConsumoEntity(id, dataHoraCadastro, quantidadeConsumida);

        String toStringEsperado = "ConsumoEntity(id=" + id +
                ", dataHoraCadastro=" + dataHoraCadastro +
                ", quantidadeConsumida=" + quantidadeConsumida + ")";

        // Verificação
        assertEquals(toStringEsperado, consumoEntity.toString(), "toString deve ser igual ao esperado");
    }
}