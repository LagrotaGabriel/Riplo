package br.com.ripplo.adapters.usuario.output.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Entity: CodigoAtivacaoEntity")
class CodigoAtivacaoEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEmissaoEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        LocalDateTime dataHoraExpiracaoEsperada = dataHoraEmissaoEsperada.plusHours(1L);
        Integer codigoAtivacaoEsperado = 1234;

        // Ação
        CodigoAtivacaoEntity codigoAtivacaoEntity = new CodigoAtivacaoEntity(
                idEsperado,
                dataHoraEmissaoEsperada,
                dataHoraExpiracaoEsperada,
                codigoAtivacaoEsperado
        );

        // Verificações
        assertNotNull(codigoAtivacaoEntity, "CodigoAtivacaoEntity não deve ser nulo");
        assertEquals(idEsperado, codigoAtivacaoEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEmissaoEsperada, codigoAtivacaoEntity.getDataHoraEmissao(), "Data e hora de emissão devem ser iguais ao esperado");
        assertEquals(dataHoraExpiracaoEsperada, codigoAtivacaoEntity.getDataHoraExpiracao(), "Data e hora de expiração devem ser iguais ao esperado");
        assertEquals(codigoAtivacaoEsperado, codigoAtivacaoEntity.getCodigoAtivacao(), "Código de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraEmissaoEsperada = LocalDateTime.now();
        LocalDateTime dataHoraExpiracaoEsperada = dataHoraEmissaoEsperada.plusHours(1L);
        Integer codigoAtivacaoEsperado = 5678;

        // Ação
        CodigoAtivacaoEntity codigoAtivacaoEntity = new CodigoAtivacaoEntity();
        codigoAtivacaoEntity.setId(idEsperado);
        codigoAtivacaoEntity.setDataHoraEmissao(dataHoraEmissaoEsperada);
        codigoAtivacaoEntity.setDataHoraExpiracao(dataHoraExpiracaoEsperada);
        codigoAtivacaoEntity.setCodigoAtivacao(codigoAtivacaoEsperado);

        // Verificações
        assertEquals(idEsperado, codigoAtivacaoEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEmissaoEsperada, codigoAtivacaoEntity.getDataHoraEmissao(), "Data e hora de emissão devem ser iguais ao esperado");
        assertEquals(dataHoraExpiracaoEsperada, codigoAtivacaoEntity.getDataHoraExpiracao(), "Data e hora de expiração devem ser iguais ao esperado");
        assertEquals(codigoAtivacaoEsperado, codigoAtivacaoEntity.getCodigoAtivacao(), "Código de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDateTime dataHoraEmissao = LocalDateTime.now();
        LocalDateTime dataHoraExpiracao = dataHoraEmissao.plusHours(1L);
        Integer codigoAtivacao = 4321;

        // Ação
        CodigoAtivacaoEntity codigoAtivacaoEntity = new CodigoAtivacaoEntity(
                id, dataHoraEmissao, dataHoraExpiracao, codigoAtivacao
        );

        String toStringEsperado = "CodigoAtivacaoEntity(id=" + id +
                ", dataHoraEmissao=" + dataHoraEmissao +
                ", dataHoraExpiracao=" + dataHoraExpiracao +
                ", codigoAtivacao=" + codigoAtivacao + ")";

        // Verificação
        assertEquals(toStringEsperado, codigoAtivacaoEntity.toString(), "toString deve ser igual ao esperado");
    }
}