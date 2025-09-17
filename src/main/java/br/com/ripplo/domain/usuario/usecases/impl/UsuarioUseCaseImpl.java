package br.com.ripplo.domain.usuario.usecases.impl;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.domain.email.services.EmailService;
import br.com.ripplo.domain.usuario.exception.ContaUsuarioAtivaException;
import br.com.ripplo.domain.usuario.exception.ContaUsuarioInativaException;
import br.com.ripplo.domain.usuario.exception.PreferenciasUsuarioJaDefinidasException;
import br.com.ripplo.domain.usuario.exception.UsuarioJaExisteException;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
public class UsuarioUseCaseImpl implements UsuarioUseCase {

    private final UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;
    private final UsuarioMapper usuarioMapper;
    private final EmailService emailService;

    public UsuarioUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                              UsuarioMapper usuarioMapper,
                              EmailService emailService) {

        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.usuarioMapper = usuarioMapper;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public CadastroUsuarioInputResponse cadastrarUsuario(CadastroUsuarioInputRequest request) {

        if (usuarioRepositoryOutputPort.verificaSeExiste(request.email())) {
            log.error("Já existe um usuário cadastrado com o e-mail: {}", request.email());
            throw new UsuarioJaExisteException("Já existe um usuário cadastrado com o e-mail informado");
        }

        Usuario usuario = usuarioMapper.toDomainFromCadastroUsuarioInputRequest(request);
        usuario.popularNovoUsuario();

        Integer ultimoCodigoDeAtivacaoAtivo = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        emailService.enviarEmailAtivacaoConta(
                usuario.getNome(),
                usuario.getEmail(),
                ultimoCodigoDeAtivacaoAtivo
        );

        return usuarioMapper.toCadastroUsuarioInputResponseFromDomain(usuarioRepositoryOutputPort.realizaPersistencia(usuario));
    }

    @Override
    @Transactional
    public void reenviarEmailAtivacao(String email) {

        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorEmail(email);

        if (usuario.isCadastroUsuarioAtivo()) {
            log.error("Reenvio de e-mail de ativação - A conta do usuário já está ativa para o e-mail: {}", email);
            throw new ContaUsuarioAtivaException("A conta do usuário já está ativa.");
        }

        Integer ultimoCodigoDeAtivacaoAtivo = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        usuarioRepositoryOutputPort.realizaPersistencia(usuario);

        emailService.enviarEmailAtivacaoConta(usuario.getNome(), usuario.getEmail(), ultimoCodigoDeAtivacaoAtivo);
    }

    @Override
    @Transactional
    public void ativarContaUsuario(AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest) {

        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorEmail(ativacaoUsuarioInputRequest.email());

        if (usuario.isCadastroUsuarioAtivo()) {
            log.error("Ativação de conta de usuário - A conta do usuário já está ativa para o e-mail: {}", ativacaoUsuarioInputRequest.email());
            throw new ContaUsuarioAtivaException("A conta do usuário já está ativa.");
        }

        usuario.validarCodigoDeAtivacaoEnviado(ativacaoUsuarioInputRequest.codigo());
        usuario.ativarConta();

        usuarioRepositoryOutputPort.realizaPersistencia(usuario);
    }

    @Override
    @Transactional
    public PrimeiroAcessoUsuarioInputResponse cadastrarPreferenciasUsuario(LoginUser usuarioSessao,
                                                                           PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest) {

        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorId(usuarioSessao.getId());

        if (!usuario.isCadastroUsuarioAtivo()) {
            log.error("A conta do usuário não está ativa para o id: {}", usuarioSessao.getId());
            throw new ContaUsuarioInativaException("A conta do usuário não está ativa.");
        }

        if (usuario.isPreferenciasDefinidas()) {
            log.error("As preferências do usuário já foram definidas para o id: {}", usuarioSessao.getId());
            throw new PreferenciasUsuarioJaDefinidasException("As preferências do usuário já foram definidas.");
        }

        usuario.definirPreferenciasUsuario(
                primeiroAcessoUsuarioInputRequest
        );

        usuarioRepositoryOutputPort.realizaPersistencia(usuario);

        return new PrimeiroAcessoUsuarioInputResponse(usuario.getPreferencias().getMetaDiariaSugerida());
    }
}