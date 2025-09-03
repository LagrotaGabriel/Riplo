package br.com.ripplo.modules.usuario.domain.usecases.impl;

import br.com.ripplo.infrastructure.annotations.LogExecution;
import br.com.ripplo.modules.email.services.EmailService;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.modules.usuario.domain.models.Usuario;
import br.com.ripplo.modules.usuario.domain.usecases.UsuarioUseCase;
import br.com.ripplo.modules.usuario.ports.output.UsuarioRepositoryOutputPort;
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

        if (usuarioRepositoryOutputPort.existsByEmail(request.email())) {
            // TODO LANÇAR CUSTOM EXCEPTION. LANÇAR LOG
            throw new IllegalArgumentException("Já existe um usuário cadastrado com esse e-mail.");
        }

        Usuario usuario = usuarioMapper.toDomainFromCadastroUsuarioInputRequest(request);
        usuario.popularNovoUsuario();

        Integer ultimoCodigoDeAtivacaoAtivo = usuario.obtemUltimoCodigoDeAtivacaoAtivo();

        UsuarioEntity usuarioPersistido = usuarioRepositoryOutputPort.save(usuario);

        emailService.enviarEmailAtivacaoConta(usuario.getNome(), usuario.getEmail(), ultimoCodigoDeAtivacaoAtivo);

        return usuarioMapper.toCadastroUsuarioInputResponseFromEntity(usuarioPersistido);
    }
}