package br.com.ripplo.adapters.conquista.output.entity;

import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Entity: ConquistaEntity")
public class ConquistaEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        TipoConquistaEnum tipoConquistaEsperado = TipoConquistaEnum.PRIMEIRO_GOLE;

        // Ação
        ConquistaEntity conquistaEntity = new ConquistaEntity(
                idEsperado,
                dataHoraEsperada,
                tipoConquistaEsperado
        );

        // Verificações
        assertNotNull(conquistaEntity, "ConquistaEntity não deve ser nula");
        assertEquals(idEsperado, conquistaEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, conquistaEntity.getDataHoraObtencao(), "Data e hora de obtenção devem ser iguais ao esperado");
        assertEquals(tipoConquistaEsperado, conquistaEntity.getTipoConquista(), "Tipo de conquista deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraEsperada = LocalDateTime.now();
        TipoConquistaEnum tipoConquistaEsperado = TipoConquistaEnum.PRIMEIRO_GOLE;

        // Ação
        ConquistaEntity conquistaEntity = new ConquistaEntity();
        conquistaEntity.setId(idEsperado);
        conquistaEntity.setDataHoraObtencao(dataHoraEsperada);
        conquistaEntity.setTipoConquista(tipoConquistaEsperado);

        // Verificações
        assertEquals(idEsperado, conquistaEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEsperada, conquistaEntity.getDataHoraObtencao(), "Data e hora de obtenção devem ser iguais ao esperado");
        assertEquals(tipoConquistaEsperado, conquistaEntity.getTipoConquista(), "Tipo de conquista deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDateTime dataHoraObtencao = LocalDateTime.now();
        TipoConquistaEnum tipoConquista = TipoConquistaEnum.PRIMEIRO_GOLE;

        // Ação
        ConquistaEntity conquistaEntity = new ConquistaEntity(
                id, dataHoraObtencao, tipoConquista
        );

        String toStringEsperado = "ConquistaEntity(id=" + id +
                ", dataHoraObtencao=" + dataHoraObtencao +
                ", tipoConquista=" + tipoConquista + ")";

        // Verificação
        assertEquals(toStringEsperado, conquistaEntity.toString(), "toString deve ser igual ao esperado");
    }
}