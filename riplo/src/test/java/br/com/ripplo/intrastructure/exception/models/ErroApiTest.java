package br.com.ripplo.intrastructure.exception.models;

import br.com.ripplo.infrastructure.exception.models.ErroApi;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Model: ErroApi")
class ErroApiTest {

    @Test
    @DisplayName("Deve criar um objeto ErroApi com todos os atributos preenchidos corretamente")
    void deveCriarErroApiComAtributosCorretos() {
        // Configuração
        String dataHora = "2023-10-01T10:00:00";
        HttpStatus statusHttp = HttpStatus.BAD_REQUEST;
        String mensagemErro = "Erro de validação";
        String caminhoApi = "/api/test";

        // Execução
        ErroApi erroApi = ErroApi.builder()
                .dataHora(dataHora)
                .statusHttp(statusHttp)
                .mensagemErro(mensagemErro)
                .caminhoApi(caminhoApi)
                .build();

        // Verificação
        assertNotNull(erroApi, "O objeto ErroApi não deve ser nulo");
        assertEquals(dataHora, erroApi.getDataHora(), "A data e hora devem ser iguais");
        assertEquals(statusHttp, erroApi.getStatusHttp(), "O status HTTP deve ser igual");
        assertEquals(mensagemErro, erroApi.getMensagemErro(), "A mensagem de erro deve ser igual");
        assertEquals(caminhoApi, erroApi.getCaminhoApi(), "O caminho da API deve ser igual");
    }

    @Test
    @DisplayName("Deve permitir a modificação dos atributos do objeto ErroApi")
    void devePermitirModificacaoDosAtributos() {
        // Configuração
        ErroApi erroApi = ErroApi.builder().build();

        // Execução
        erroApi.setDataHora("2023-10-01T10:00:00");
        erroApi.setStatusHttp(HttpStatus.INTERNAL_SERVER_ERROR);
        erroApi.setMensagemErro("Erro interno");
        erroApi.setCaminhoApi("/api/error");

        // Verificação
        assertEquals("2023-10-01T10:00:00", erroApi.getDataHora(), "A data e hora devem ser iguais");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, erroApi.getStatusHttp(), "O status HTTP deve ser igual");
        assertEquals("Erro interno", erroApi.getMensagemErro(), "A mensagem de erro deve ser igual");
        assertEquals("/api/error", erroApi.getCaminhoApi(), "O caminho da API deve ser igual");
    }

    @Test
    @DisplayName("Deve gerar uma representação em string correta do objeto ErroApi")
    void deveGerarRepresentacaoStringCorreta() {
        // Configuração
        ErroApi erroApi = ErroApi.builder()
                .dataHora("2023-10-01T10:00:00")
                .statusHttp(HttpStatus.NOT_FOUND)
                .mensagemErro("Recurso não encontrado")
                .caminhoApi("/api/not-found")
                .build();

        // Execução
        String representacaoString = erroApi.toString();

        // Verificação
        assertTrue(representacaoString.contains("2023-10-01T10:00:00"), "A representação deve conter a data e hora");
        assertTrue(representacaoString.contains("NOT_FOUND"), "A representação deve conter o status HTTP");
        assertTrue(representacaoString.contains("Recurso não encontrado"), "A representação deve conter a mensagem de erro");
        assertTrue(representacaoString.contains("/api/not-found"), "A representação deve conter o caminho da API");
    }
}