package br.com.ripplo.domain.usuario.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: CodigoAtivacao")
class CodigoAtivacaoTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraEmissaoEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        LocalDateTime dataHoraExpiracaoEsperada = dataHoraEmissaoEsperada.plusHours(1L);
        Integer codigoAtivacaoEsperado = 1234;

        // Ação
        CodigoAtivacao codigoAtivacao =
                new CodigoAtivacao(
                        idEsperado,
                        dataHoraEmissaoEsperada,
                        dataHoraExpiracaoEsperada,
                        codigoAtivacaoEsperado
                );

        // Verificações
        assertNotNull(codigoAtivacao, "CodigoAtivacao não deve ser nulo");
        assertEquals(idEsperado, codigoAtivacao.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraEmissaoEsperada, codigoAtivacao.getDataHoraEmissao(), "Data e hora de emissão devem ser iguais ao esperado");
        assertEquals(dataHoraExpiracaoEsperada, codigoAtivacao.getDataHoraExpiracao(), "Data e hora de expiração devem ser iguais ao esperado");
        assertEquals(codigoAtivacaoEsperado, codigoAtivacao.getCodigoAtivacao(), "Código de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar método popularObjeto")
    void deveTestarMetodoPopularObjeto() {

        // Ação
        CodigoAtivacao codigoAtivacao = new CodigoAtivacao();
        codigoAtivacao.popularObjeto();

        // Verificações
        assertNotNull(codigoAtivacao, "CodigoAtivacao não deve ser nulo");
        assertNotNull(codigoAtivacao.getDataHoraEmissao(), "Data e hora de emissão não devem ser nulas");
        assertNotNull(codigoAtivacao.getDataHoraExpiracao(), "Data e hora de expiração não devem ser nulas");
        assertNotNull(codigoAtivacao.getCodigoAtivacao(), "Código de ativação não deve ser nulo");
        assertEquals(4, codigoAtivacao.getCodigoAtivacao().toString().length(), "Código de ativação deve ter 4 dígitos");
        assertEquals(codigoAtivacao.getDataHoraEmissao().plusHours(1L), codigoAtivacao.getDataHoraExpiracao(), "Data e hora de expiração devem ser uma hora após a emissão");
    }
}