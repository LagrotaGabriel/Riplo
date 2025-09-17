package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.domain.usuario.models.mock.CodigoAtivacaoMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Domain: AtivacaoCadastro")
class AtivacaoCadastroTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        LocalDateTime dataHoraAtivacaoEsperada = LocalDateTime.of(2025, 9, 11, 9, 41, 0);
        Boolean isAtivadoEsperado = true;
        List<CodigoAtivacao> codigosAtivacaoEsperados = List.of(CodigoAtivacaoMock.builder().build());

        // Ação
        AtivacaoCadastro ativacaoCadastro =
                new AtivacaoCadastro(
                        idEsperado,
                        dataHoraAtivacaoEsperada,
                        isAtivadoEsperado,
                        codigosAtivacaoEsperados
                );

        // Verificações
        assertNotNull(ativacaoCadastro, "CodigoAtivacao não deve ser nulo");
        assertEquals(idEsperado, ativacaoCadastro.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraAtivacaoEsperada, ativacaoCadastro.getDataHoraAtivacao(), "Data e hora de ativação devem ser iguais ao esperado");
        assertEquals(isAtivadoEsperado, ativacaoCadastro.getAtivado(), "Status de ativação deve ser igual ao esperado");
        assertEquals(codigosAtivacaoEsperados, ativacaoCadastro.getCodigosAtivacao(), "Lista de códigos de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar método popularNovaAtivacaoCadastro")
    void deveTestarMetodoPopularNovaAtivacaoCadastro() {

        // Ação
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro();
        ativacaoCadastro.popularNovaAtivacaoCadastro();

        // Verificações
        assertNotNull(ativacaoCadastro, "AtivacaoCadastro não deve ser nulo");
        assertNull(ativacaoCadastro.getDataHoraAtivacao(), "Data e hora de ativação devem ser nulas");
        assertFalse(ativacaoCadastro.getAtivado(), "Status de ativação deve ser falso");
        assertNotNull(ativacaoCadastro.getCodigosAtivacao(), "Lista de códigos de ativação não deve ser nula");
        assertEquals(1, ativacaoCadastro.getCodigosAtivacao().size(), "Lista de códigos de ativação deve conter um código");
    }

    @Test
    @DisplayName("Deve testar método obtemUltimoCodigoDeAtivacaoAtivo")
    void deveTestarMetodoObtemUltimoCodigoDeAtivacaoAtivo() {

        // Dados de entrada
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro();
        AtivacaoCadastro ativacaoCadastroSemCodigoAtivacao = new AtivacaoCadastro();

        // Ação
        CodigoAtivacao novoCodigo = ativacaoCadastro.geraNovoCodigoAtivacao();
        Integer codigoObtido = ativacaoCadastro.obtemUltimoCodigoDeAtivacaoAtivo();
        Integer codigoObtidoSemCodigo = ativacaoCadastroSemCodigoAtivacao.obtemUltimoCodigoDeAtivacaoAtivo();

        // Verificações
        assertNotNull(ativacaoCadastro, "AtivacaoCadastro não deve ser nulo");
        assertNotNull(novoCodigo, "Novo código de ativação não deve ser nulo");
        assertNotNull(codigoObtido, "Código obtido não deve ser nulo");
        assertEquals(novoCodigo.getCodigoAtivacao(), codigoObtido, "Código obtido deve ser igual ao código gerado");

        assertNotNull(ativacaoCadastroSemCodigoAtivacao, "AtivacaoCadastro sem código não deve ser nulo");
        assertNotNull(codigoObtidoSemCodigo, "Código obtido sem código não deve ser nulo");
    }

    @Test
    @DisplayName("Deve testar método geraNovoCodigoAtivacao")
    void deveTestarMetodoGeraNovoCodigoAtivacao() {

        // Dados de entrada
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro();

        // Ação
        CodigoAtivacao novoCodigo = ativacaoCadastro.geraNovoCodigoAtivacao();

        // Verificações
        assertNotNull(ativacaoCadastro, "AtivacaoCadastro não deve ser nulo");
        assertNotNull(novoCodigo, "Novo código de ativação não deve ser nulo");
        assertNotNull(ativacaoCadastro.getCodigosAtivacao(), "Lista de códigos de ativação não deve ser nula");
        assertEquals(1, ativacaoCadastro.getCodigosAtivacao().size(), "Lista de códigos de ativação deve conter um código");
        assertEquals(novoCodigo, ativacaoCadastro.getCodigosAtivacao().get(0), "O código na lista deve ser o mesmo que o gerado");
    }

    @Test
    @DisplayName("Deve testar método isCodigoAtivacaoEnviadoValido")
    void deveTestarIsCodigoAtivacaoEnviadoValido() {

        // Ação
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro();
        CodigoAtivacao novoCodigo = ativacaoCadastro.geraNovoCodigoAtivacao();
        Integer codigoValido = novoCodigo.getCodigoAtivacao();
        Integer codigoInvalido = codigoValido + 1;

        // Verificações
        assertNotNull(ativacaoCadastro, "AtivacaoCadastro não deve ser nulo");
        assertTrue(ativacaoCadastro.isCodigoAtivacaoEnviadoValido(codigoValido), "Código válido deve ser reconhecido como válido");
        assertFalse(ativacaoCadastro.isCodigoAtivacaoEnviadoValido(codigoInvalido), "Código inválido deve ser reconhecido como inválido");
    }

    @Test
    @DisplayName("Deve testar método ativarCadastro")
    void deveTestarMetodoAtivarCadastro() {

        // Ação
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro();
        ativacaoCadastro.ativarCadastro();

        // Verificações
        assertNotNull(ativacaoCadastro, "AtivacaoCadastro não deve ser nulo");
        assertNotNull(ativacaoCadastro.getDataHoraAtivacao(), "Data e hora de ativação não devem ser nulas");
        assertEquals(true, ativacaoCadastro.getAtivado(), "Status de ativação deve ser verdadeiro");
    }
}