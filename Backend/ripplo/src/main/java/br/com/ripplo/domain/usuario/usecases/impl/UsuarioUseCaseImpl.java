package br.com.ripplo.domain.usuario.usecases.impl;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.AtivacaoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.enums.StatusCadastroUsuarioEnum;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.response.PrimeiroAcessoUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.domain.email.services.EmailService;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.domain.usuario.usecases.UsuarioUseCase;
import br.com.ripplo.infrastructure.annotations.LogExecution;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.transaction.annotation.Transactional;

@LogExecution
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

        // TODO SE EMAIL JÁ EXISTE E CONTA NÃO FOI ATIVADA, REENVIAR CÓDIGO DE ATIVAÇÃO E RETORNAR RESPONSE COM DADOS DO USUARIO
        if (usuarioRepositoryOutputPort.existsByEmail(request.email())) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("Já existe um usuário cadastrado com esse e-mail.");
        }

        Usuario usuario = usuarioMapper.toDomainFromCadastroUsuarioInputRequest(request);
        usuario.popularNovoUsuario();

        Integer ultimoCodigoDeAtivacaoAtivo = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        UsuarioEntity usuarioPersistido = usuarioRepositoryOutputPort.save(usuario);

        emailService.enviarEmailAtivacaoConta(usuario.getNome(), usuario.getEmail(), ultimoCodigoDeAtivacaoAtivo);

        return usuarioMapper.toCadastroUsuarioInputResponseFromEntity(usuarioPersistido, StatusCadastroUsuarioEnum.CRIADO_COM_SUCESSO);
    }

    @Override
    @Transactional
    public void reenviarEmailAtivacao(String email) {

        // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
        UsuarioEntity usuarioEntity =
                usuarioRepositoryOutputPort.findByEmail(email)
                        .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado para o e-mail fornecido."));

        Usuario usuario = usuarioMapper.toDomainFromEntity(usuarioEntity);

        if (usuario.isCadastroUsuarioAtivo()) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("A conta do usuário já está ativa.");
        }

        Integer ultimoCodigoDeAtivacaoAtivo = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        usuarioRepositoryOutputPort.save(usuario);

        emailService.enviarEmailAtivacaoConta(usuario.getNome(), usuario.getEmail(), ultimoCodigoDeAtivacaoAtivo);
    }

    @Override
    @Transactional
    public void ativarContaUsuario(AtivacaoUsuarioInputRequest ativacaoUsuarioInputRequest) {

        // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
        UsuarioEntity usuarioEntity =
                usuarioRepositoryOutputPort.findByEmail(ativacaoUsuarioInputRequest.email())
                        .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado para o e-mail fornecido."));

        Usuario usuario = usuarioMapper.toDomainFromEntity(usuarioEntity);

        if (usuario.isCadastroUsuarioAtivo()) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("A conta do usuário já está ativa.");
        }

        usuario.validarCodigoDeAtivacaoEnviado(ativacaoUsuarioInputRequest.codigo());
        usuario.ativarConta();

        usuarioRepositoryOutputPort.save(usuario);
    }

    @Override
    @Transactional
    public PrimeiroAcessoUsuarioInputResponse cadastrarPreferenciasUsuario(LoginUser usuarioSessao,
                                                                           PrimeiroAcessoUsuarioInputRequest primeiroAcessoUsuarioInputRequest) {

        // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
        UsuarioEntity usuarioEntity =
                usuarioRepositoryOutputPort.findById(usuarioSessao.getId())
                        .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado para o id fornecido"));

        Usuario usuario = usuarioMapper.toDomainFromEntity(usuarioEntity);

        if (!usuario.isCadastroUsuarioAtivo()) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("A conta do usuário não está ativa.");
        }

        if (usuario.isPreferenciasDefinidas()) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("As preferências do usuário já foram definidas.");
        }

        usuario.definirPreferenciasUsuario(
                primeiroAcessoUsuarioInputRequest
        );

        usuarioRepositoryOutputPort.save(usuario);

        return new PrimeiroAcessoUsuarioInputResponse(usuario.getPreferencias().getMetaDiariaSugerida());
    }
}