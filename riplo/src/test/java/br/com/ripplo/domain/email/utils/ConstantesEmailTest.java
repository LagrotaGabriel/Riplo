package br.com.ripplo.domain.email.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Utils: ConstantesEmail")
class ConstantesEmailTest {

    @Test
    @DisplayName("Deve retornar o cabeçalho HTML corretamente formatado")
    void deveRetornarCabecalhoHtmlCorretamenteFormatado() {
        String tituloHead = "Teste de Título";
        String resultado = ConstantesEmail.geraHeadHtmEmail(tituloHead);

        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertTrue(resultado.contains("<title>" + tituloHead + "</title>"), "O título deve estar presente no cabeçalho");
        assertTrue(resultado.contains("<style>"), "O estilo deve estar presente no cabeçalho");
        assertTrue(resultado.contains("font-family: Arial, sans-serif;"), "O estilo deve conter a fonte correta");
    }

    @Test
    @DisplayName("Deve retornar o título do email corretamente formatado")
    void deveRetornarTituloEmailCorretamenteFormatado() {
        String tituloEmail = "Bem-vindo!";
        String resultado = ConstantesEmail.geraTituloEmail(tituloEmail);

        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertEquals("<h1>" + tituloEmail + "</h1>", resultado, "O título deve estar corretamente formatado");
    }

    @Test
    @DisplayName("Deve retornar a saudação com o nome do cliente corretamente formatada")
    void deveRetornarSaudacaoComNomeDoClienteCorretamenteFormatada() {
        String nomeDoCliente = "Gabriel";
        String resultado = ConstantesEmail.geraSaudacoesEmailComNomeDoCliente(nomeDoCliente);

        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertEquals("<p>Olá, <strong>" + nomeDoCliente + "</strong> !</p>", resultado, "A saudação deve estar corretamente formatada");
    }

    @Test
    @DisplayName("Deve verificar as constantes UTF_8, ABERTURA_CONTEUDO e FECHAMENTO_CONTEUDO")
    void deveVerificarConstantes() {
        assertEquals("UTF-8", ConstantesEmail.UTF_8, "A constante UTF_8 deve ser 'UTF-8'");
        assertEquals("<body> <div class=\"container\">", ConstantesEmail.ABERTURA_CONTEUDO, "A constante ABERTURA_CONTEUDO deve estar correta");
        assertEquals("</div> </body> </html>", ConstantesEmail.FECHAMENTO_CONTEUDO, "A constante FECHAMENTO_CONTEUDO deve estar correta");
    }
}