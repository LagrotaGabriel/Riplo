package br.com.ripplo.domain.email.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Utils: GeradorBodyHtmlEmail")
class GeradorBodyHtmlEmailTest {

    private GeradorBodyHtmlEmail geradorBodyHtmlEmail;

    @BeforeEach
    void setUp() {
        geradorBodyHtmlEmail = new GeradorBodyHtmlEmail();
    }

    @Test
    @DisplayName("Deve gerar o body HTML corretamente para ativação de conta")
    void deveGerarBodyHtmlParaAtivacaoDeConta() {
        // Dados de entrada
        String nomeUsuario = "Gabriel";
        Integer codigoRedefinicao = 123456;

        // Ação
        String resultado = geradorBodyHtmlEmail.geraBodyParaAtivacaoDeConta(nomeUsuario, codigoRedefinicao);

        // Verificações
        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertTrue(resultado.contains("Ativação de conta"), "O título deve estar presente no HTML");
        assertTrue(resultado.contains("<p>Olá, <strong>" + nomeUsuario + "</strong> !</p>"), "A saudação deve conter o nome do usuário");
        assertTrue(resultado.contains("<h2 style=\"text-align: center; font-size: 24px; margin-bottom: 20px;\">" + codigoRedefinicao + "</h2>"), "O código de redefinição deve estar presente no HTML");
        assertTrue(resultado.contains(ConstantesEmail.ABERTURA_CONTEUDO), "O conteúdo deve conter a abertura padrão");
        assertTrue(resultado.contains(ConstantesEmail.FECHAMENTO_CONTEUDO), "O conteúdo deve conter o fechamento padrão");
    }

    @Test
    @DisplayName("Deve gerar o body HTML mesmo com nome de usuário vazio")
    void deveGerarBodyHtmlComNomeUsuarioVazio() {
        // Dados de entrada
        String nomeUsuario = "";
        Integer codigoRedefinicao = 123456;

        // Ação
        String resultado = geradorBodyHtmlEmail.geraBodyParaAtivacaoDeConta(nomeUsuario, codigoRedefinicao);

        // Verificações
        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertTrue(resultado.contains("<p>Olá, <strong></strong> !</p>"), "A saudação deve estar presente mesmo com nome vazio");
        assertTrue(resultado.contains("<h2 style=\"text-align: center; font-size: 24px; margin-bottom: 20px;\">" + codigoRedefinicao + "</h2>"), "O código de redefinição deve estar presente no HTML");
    }

    @Test
    @DisplayName("Deve gerar o body HTML mesmo com código de redefinição nulo")
    void deveGerarBodyHtmlComCodigoRedefinicaoNulo() {
        // Dados de entrada
        String nomeUsuario = "Gabriel";
        Integer codigoRedefinicao = null;

        // Ação
        String resultado = geradorBodyHtmlEmail.geraBodyParaAtivacaoDeConta(nomeUsuario, codigoRedefinicao);

        // Verificações
        assertNotNull(resultado, "O resultado não deve ser nulo");
        assertTrue(resultado.contains("<p>Olá, <strong>" + nomeUsuario + "</strong> !</p>"), "A saudação deve conter o nome do usuário");
        assertTrue(resultado.contains("<h2 style=\"text-align: center; font-size: 24px; margin-bottom: 20px;\">null</h2>"), "O código de redefinição deve ser tratado como nulo no HTML");
    }
}