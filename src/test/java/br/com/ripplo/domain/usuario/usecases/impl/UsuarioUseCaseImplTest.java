package br.com.ripplo.domain.usuario.usecases.impl;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.domain.email.services.EmailService;
import br.com.ripplo.domain.usuario.exception.*;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.domain.usuario.models.mock.UsuarioMock;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UseCase: UsuarioUseCaseImpl - cadastrarPreferenciasUsuario")
class UsuarioUseCaseImplTest {

    private UsuarioUseCaseImpl usuarioUseCase;

    @Mock
    private EmailService emailService;

    @Mock
    private UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;

    @Mock
    private UsuarioMapper usuarioMapper;

    private PrimeiroAcessoUsuarioInputRequest primeiroAcessoRequest;
    private AtivacaoUsuarioInputRequest ativacaoRequest;
    private LoginUser usuarioSessao;
    private Usuario usuario;

    @BeforeEach
    void setUp() {

        usuario = mock(Usuario.class);

        usuarioSessao =
                new LoginUser(
                        UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                        "user@example.com",
                        "123456",
                        StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS
                );

        primeiroAcessoRequest =
                new PrimeiroAcessoUsuarioInputRequest(
                        SexoEnum.MASCULINO,
                        78.0,
                        27,
                        AtividadeFisicaEnum.LEVE,
                        "08:00",
                        "23:00"
                );

        ativacaoRequest =
                new AtivacaoUsuarioInputRequest(
                        "user@example.com",
                        1234
                );

        usuarioUseCase =
                new UsuarioUseCaseImpl(
                        usuarioRepositoryOutputPort,
                        usuarioMapper,
                        emailService
                );
    }

    @Test
    @DisplayName("Deve cadastrar preferências do usuário com sucesso")
    void deveCadastrarPreferenciasComSucesso() {

        Usuario usuarioMock = UsuarioMock.builder().semPreferencias().build();

        when(usuarioRepositoryOutputPort.obtemUsuarioPorId(any())).thenReturn(usuarioMock);

        PrimeiroAcessoUsuarioInputResponse response =
                usuarioUseCase.cadastrarPreferenciasUsuario(
                        usuarioSessao,
                        primeiroAcessoRequest
                );

        assertNotNull(response);
        assertEquals(3276.0, response.metaDiariaEmMl());
    }

    @Test
    @DisplayName("Deve lançar ContaUsuarioInativaException quando a conta não estiver ativa")
    void deveLancarContaUsuarioInativaException() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorId(usuarioSessao.getId())).thenReturn(usuario);
        when(usuario.isCadastroUsuarioAtivo()).thenReturn(false);

        ContaUsuarioInativaException exception = assertThrows(
                ContaUsuarioInativaException.class,
                () -> usuarioUseCase.cadastrarPreferenciasUsuario(usuarioSessao, primeiroAcessoRequest)
        );

        assertEquals("A conta do usuário não está ativa.", exception.getMessage());
        verify(usuario, never()).definirPreferenciasUsuario(any());
        verify(usuarioRepositoryOutputPort, never()).realizaPersistencia(any());
    }

    @Test
    @DisplayName("Deve lançar PreferenciasUsuarioJaDefinidasException quando preferências já estiverem definidas")
    void deveLancarPreferenciasUsuarioJaDefinidasException() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorId(usuarioSessao.getId())).thenReturn(usuario);
        when(usuario.isCadastroUsuarioAtivo()).thenReturn(true);
        when(usuario.isPreferenciasDefinidas()).thenReturn(true);

        PreferenciasUsuarioJaDefinidasException exception = assertThrows(
                PreferenciasUsuarioJaDefinidasException.class,
                () -> usuarioUseCase.cadastrarPreferenciasUsuario(usuarioSessao, primeiroAcessoRequest)
        );

        assertEquals("As preferências do usuário já foram definidas.", exception.getMessage());
        verify(usuario, never()).definirPreferenciasUsuario(any());
        verify(usuarioRepositoryOutputPort, never()).realizaPersistencia(any());
    }

    @Test
    @DisplayName("Deve ativar a conta do usuário com sucesso")
    void deveAtivarContaComSucesso() {

        Usuario usuarioMock = UsuarioMock.builder().comCadastroInativo().build();

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(any())).thenReturn(usuarioMock);

        usuarioUseCase.ativarContaUsuario(ativacaoRequest);

        assertTrue(usuarioMock.isCadastroUsuarioAtivo(), "A conta do usuário deveria estar ativa.");

        verify(usuarioRepositoryOutputPort).realizaPersistencia(usuarioMock);
    }

    @Test
    @DisplayName("Deve lançar ContaUsuarioAtivaException quando a conta já estiver ativa")
    void deveLancarContaUsuarioAtivaException() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoRequest.email())).thenReturn(usuario);
        when(usuario.isCadastroUsuarioAtivo()).thenReturn(true);

        ContaUsuarioAtivaException exception = assertThrows(
                ContaUsuarioAtivaException.class,
                () -> usuarioUseCase.ativarContaUsuario(ativacaoRequest)
        );

        assertEquals("A conta do usuário já está ativa.", exception.getMessage());
        verify(usuario, never()).validarCodigoDeAtivacaoEnviado(anyInt());
        verify(usuario, never()).ativarConta();
        verify(usuarioRepositoryOutputPort, never()).realizaPersistencia(any());
    }

    @Test
    @DisplayName("Deve lançar CodigoAtivacaoContaUsuarioInvalidoException quando o código de ativação for inválido")
    void deveLancarCodigoAtivacaoContaUsuarioInvalidoException() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoRequest.email())).thenReturn(usuario);
        when(usuario.isCadastroUsuarioAtivo()).thenReturn(false);
        doThrow(new CodigoAtivacaoContaUsuarioInvalidoException("Código de ativação inválido ou expirado."))
                .when(usuario).validarCodigoDeAtivacaoEnviado(ativacaoRequest.codigo());

        CodigoAtivacaoContaUsuarioInvalidoException exception = assertThrows(
                CodigoAtivacaoContaUsuarioInvalidoException.class,
                () -> usuarioUseCase.ativarContaUsuario(ativacaoRequest)
        );

        assertEquals("Código de ativação inválido ou expirado.", exception.getMessage());
    }

    @Test
    @DisplayName("Deve reenviar o e-mail de ativação com sucesso")
    void deveReenviarEmailAtivacaoComSucesso() {

        Usuario usuarioMock = UsuarioMock.builder().comCadastroInativo().build();

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoRequest.email())).thenReturn(usuarioMock);
        doNothing().when(emailService).enviarEmailAtivacaoConta(any(), any(), anyInt());

        Assertions.assertDoesNotThrow(
                () -> usuarioUseCase.reenviarEmailAtivacao(ativacaoRequest.email())
        );
    }

    @Test
    @DisplayName("Deve lançar ContaUsuarioAtivaException quando a conta já estiver ativa")
    void deveLancarContaUsuarioAtivaExceptionAoReenviarEmail() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoRequest.email())).thenReturn(usuario);
        when(usuario.isCadastroUsuarioAtivo()).thenReturn(true);

        ContaUsuarioAtivaException exception = assertThrows(
                ContaUsuarioAtivaException.class,
                () -> usuarioUseCase.reenviarEmailAtivacao(ativacaoRequest.email())
        );

        assertEquals("A conta do usuário já está ativa.", exception.getMessage());
        verify(usuarioRepositoryOutputPort, never()).realizaPersistencia(any());
        verify(emailService, never()).enviarEmailAtivacaoConta(any(), any(), anyInt());
    }

    @Test
    @DisplayName("Deve lançar exceção quando o usuário não for encontrado")
    void deveLancarExcecaoQuandoUsuarioNaoForEncontrado() {

        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoRequest.email()))
                .thenThrow(new IllegalArgumentException("Usuário não encontrado."));

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> usuarioUseCase.reenviarEmailAtivacao(ativacaoRequest.email())
                );

        assertEquals("Usuário não encontrado.", exception.getMessage());
    }

    @Test
    @DisplayName("Deve cadastrar usuário com sucesso")
    void deveCadastrarUsuarioComSucesso() {

        CadastroUsuarioInputRequest request = new CadastroUsuarioInputRequest("João", "joao@example.com", "senha123");

        Usuario usuarioMock = UsuarioMock.builder().build();
        when(usuarioRepositoryOutputPort.verificaSeExiste(request.email())).thenReturn(false);
        when(usuarioMapper.toDomainFromCadastroUsuarioInputRequest(request)).thenReturn(usuarioMock);
        when(usuarioRepositoryOutputPort.realizaPersistencia(usuarioMock)).thenReturn(usuarioMock);
        when(usuarioMapper.toCadastroUsuarioInputResponseFromDomain(usuarioMock))
                .thenReturn(
                        new CadastroUsuarioInputResponse(
                                usuarioMock.getId(),
                                usuarioMock.getNome(),
                                usuarioMock.getEmail(),
                                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL
                        )
                );

        CadastroUsuarioInputResponse response = usuarioUseCase.cadastrarUsuario(request);

        assertNotNull(response);
        assertEquals("João Silva", response.nome());
        assertEquals("joao.silva@example.com", response.email());
        verify(emailService).enviarEmailAtivacaoConta(
                usuarioMock.getNome(),
                usuarioMock.getEmail(),
                usuarioMock.obtemUltimoCodigoDeAtivacaoAtivo()
        );
        verify(usuarioRepositoryOutputPort).realizaPersistencia(usuarioMock);
    }

    @Test
    @DisplayName("Deve lançar UsuarioJaExisteException quando o e-mail já estiver cadastrado")
    void deveLancarUsuarioJaExisteException() {

        CadastroUsuarioInputRequest request = new CadastroUsuarioInputRequest("João", "joao@example.com", "senha123");

        when(usuarioRepositoryOutputPort.verificaSeExiste(request.email())).thenReturn(true);

        UsuarioJaExisteException exception = assertThrows(
                UsuarioJaExisteException.class,
                () -> usuarioUseCase.cadastrarUsuario(request)
        );

        assertEquals("Já existe um usuário cadastrado com o e-mail informado", exception.getMessage());
        verify(usuarioRepositoryOutputPort, never()).realizaPersistencia(any());
        verify(emailService, never()).enviarEmailAtivacaoConta(any(), any(), anyInt());
    }
}