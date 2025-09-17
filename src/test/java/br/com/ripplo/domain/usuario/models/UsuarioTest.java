package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.domain.usuario.exception.CodigoAtivacaoContaUsuarioInvalidoException;
import br.com.ripplo.domain.usuario.models.mock.AtivacaoCadastroMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Domain: Usuario")
class UsuarioTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraCadastroEsperada = LocalDateTime.now();
        String nomeEsperado = "João Silva";
        String emailEsperado = "joao.silva@example.com";
        String senhaEsperada = "senha123";
        StatusContaEnum statusContaEsperado = StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL;

        // Ação
        Usuario usuario = new Usuario(
                idEsperado,
                dataHoraCadastroEsperada,
                nomeEsperado,
                emailEsperado,
                senhaEsperada,
                statusContaEsperado,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Verificações
        assertNotNull(usuario, "Usuario não deve ser nulo");
        assertEquals(idEsperado, usuario.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraCadastroEsperada, usuario.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(nomeEsperado, usuario.getNome(), "Nome deve ser igual ao esperado");
        assertEquals(emailEsperado, usuario.getEmail(), "Email deve ser igual ao esperado");
        assertEquals(senhaEsperada, usuario.getSenha(), "Senha deve ser igual ao esperado");
        assertEquals(statusContaEsperado, usuario.getStatusConta(), "Status da conta deve ser igual ao esperado");
        assertNotNull(usuario.getMetasDiarias(), "Metas diárias não devem ser nulas");
        assertNotNull(usuario.getConquistas(), "Conquistas não devem ser nulas");
    }

    @Test
    @DisplayName("Deve testar método popularNovoUsuario")
    void deveTestarMetodoPopularNovoUsuario() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                null,
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                null,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação
        usuario.popularNovoUsuario();

        // Verificações
        assertNotNull(usuario.getDataHoraCadastro(), "Data e hora de cadastro não devem ser nulas");
        assertNotNull(usuario.getSenha(), "Senha não deve ser nula");
        assertEquals(StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL, usuario.getStatusConta(), "Status da conta deve ser CRIADA_SEM_VERIFICACAO_EMAIL");
        assertNotNull(usuario.getAtivacaoCadastro(), "Ativação de cadastro não deve ser nula");
    }

    @Test
    @DisplayName("Deve testar método obtemUltimoCodigoDeAtivacaoAtivo")
    void deveTestarMetodoObtemUltimoCodigoDeAtivacaoAtivo() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação
        Integer codigoObtido = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        // Verificações
        assertNotNull(codigoObtido, "Código obtido não deve ser nulo");
    }

    @Test
    @DisplayName("Deve criar nova ativação de cadastro quando ativacaoCadastro for nula")
    void deveCriarNovaAtivacaoCadastroQuandoNula() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                null, // Ativação de cadastro nula
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação
        Integer codigoObtido = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        // Verificações
        assertNotNull(usuario.getAtivacaoCadastro(), "Ativação de cadastro deve ser criada quando nula");
        assertNotNull(codigoObtido, "Código de ativação obtido não deve ser nulo");
    }

    @Test
    @DisplayName("Deve testar método isCadastroUsuarioAtivo")
    void deveTestarMetodoIsCadastroUsuarioAtivo() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação e Verificações
        assertTrue(usuario.isCadastroUsuarioAtivo(), "Cadastro do usuário deve estar ativo");
    }

    @Test
    @DisplayName("Deve testar método validarCodigoDeAtivacaoEnviado")
    void deveTestarMetodoValidarCodigoDeAtivacaoEnviado() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        Integer codigoValido = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        // Ação e Verificações
        assertDoesNotThrow(() -> usuario.validarCodigoDeAtivacaoEnviado(codigoValido), "Código válido não deve lançar exceção");
    }

    @Test
    @DisplayName("Deve testar método ativarConta")
    void deveTestarMetodoAtivarConta() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação
        usuario.ativarConta();

        // Verificações
        assertEquals(StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS, usuario.getStatusConta(), "Status da conta deve ser VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS");
        assertTrue(usuario.isCadastroUsuarioAtivo(), "Cadastro do usuário deve estar ativo");
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar ativar conta sem código de ativação")
    void deveLancarExcecaoAoAtivarContaSemCodigoDeAtivacao() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                null, // Ativação de cadastro nula
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação e Verificação
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                usuario::ativarConta,
                "Deveria lançar exceção ao tentar ativar conta sem código de ativação"
        );

        assertEquals("Não é possível ativar uma conta sem um código de ativação.", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao validar código de ativação inválido ou expirado")
    void deveLancarExcecaoAoValidarCodigoDeAtivacaoInvalidoOuExpirado() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        Integer codigoInvalido = 999999; // Código inválido ou expirado

        // Ação e Verificação
        CodigoAtivacaoContaUsuarioInvalidoException exception =
                assertThrows(
                        CodigoAtivacaoContaUsuarioInvalidoException.class,
                        () -> usuario.validarCodigoDeAtivacaoEnviado(codigoInvalido),
                        "Deveria lançar exceção ao validar código de ativação inválido ou expirado"
                );

        assertEquals("Código de ativação inválido ou expirado.", exception.getMessage());
    }

    @Test
    @DisplayName("Deve testar o método isPreferenciasDefinidas")
    void deveTestarIsPreferenciasDefinidas() {

        // Cenário 1: Preferências definidas
        Usuario usuarioComPreferencias = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.ATIVA,
                new PreferenciasUsuario(),
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        assertTrue(usuarioComPreferencias.isPreferenciasDefinidas(), "Deve retornar true quando as preferências estão definidas");

        // Cenário 2: Preferências não definidas e status diferente de ATIVA
        Usuario usuarioSemPreferencias = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        assertFalse(usuarioSemPreferencias.isPreferenciasDefinidas(), "Deve retornar false quando as preferências não estão definidas e o status não é ATIVA");

        // Cenário 3: Preferências não definidas, mas status é ATIVA
        Usuario usuarioAtivoSemPreferencias = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.ATIVA,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        assertTrue(usuarioAtivoSemPreferencias.isPreferenciasDefinidas(), "Deve retornar true quando o status é ATIVA, mesmo sem preferências definidas");
    }

    @Test
    @DisplayName("Deve testar método definirPreferenciasUsuario")
    void deveTestarMetodoDefinirPreferenciasUsuario() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        PrimeiroAcessoUsuarioInputRequest preferencias =
                new PrimeiroAcessoUsuarioInputRequest(
                        SexoEnum.MASCULINO,
                        78.0,
                        27,
                        AtividadeFisicaEnum.MODERADO,
                        "08:00",
                        "23:00"
                );

        // Ação
        usuario.definirPreferenciasUsuario(preferencias);

        // Verificações
        assertNotNull(usuario.getPreferencias(), "Preferências do usuário não devem ser nulas");
        assertEquals(StatusContaEnum.ATIVA, usuario.getStatusConta(), "Status da conta deve ser ATIVA");
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar definir preferências nulas")
    void deveLancarExcecaoAoDefinirPreferenciasNulas() {
        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS,
                null,
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação e Verificação
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> usuario.definirPreferenciasUsuario(null),
                "Deveria lançar exceção ao definir preferências nulas"
        );

        assertEquals("Preferências do usuário não podem ser nulas.", exception.getMessage());
    }
}