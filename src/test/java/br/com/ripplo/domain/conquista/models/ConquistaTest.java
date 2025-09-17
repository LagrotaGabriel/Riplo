package br.com.ripplo.domain.conquista.models;

import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: Conquista")
public class ConquistaTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        TipoConquistaEnum tipoConquistaEsperado = TipoConquistaEnum.PRIMEIRO_GOLE;

        // Ação
        Conquista conquista = new Conquista(
                idEsperado,
                dataHoraEsperada,
                tipoConquistaEsperado
        );

        // Verificações
        assertNotNull(conquista, "Conquista não deve ser nula");
        assertEquals(idEsperado, conquista.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, conquista.getDataHoraObtencao(), "Data e hora de obtenção devem ser iguais ao esperado");
        assertEquals(tipoConquistaEsperado, conquista.getTipoConquista(), "Tipo de conquista deve ser igual ao esperado");
    }
}