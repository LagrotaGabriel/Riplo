package br.com.ripplo.modules.usuario.domain.usecases.impl;

import br.com.ripplo.infrastructure.annotations.LogExecution;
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

    public UsuarioUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                              UsuarioMapper usuarioMapper) {
        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    @Transactional
    public CadastroUsuarioInputResponse cadastrarUsuario(CadastroUsuarioInputRequest request) {

        if (usuarioRepositoryOutputPort.existsByEmail(request.email())) {
            // TODO LANÇAR CUSTOM EXCEPTION
            throw new IllegalArgumentException("Já existe um usuário cadastrado com esse e-mail.");
        }

        Usuario usuario = usuarioMapper.toDomainFromCadastroUsuarioInputRequest(request);
        usuario.populaNovoUsuario();

        UsuarioEntity usuarioPersistido = usuarioRepositoryOutputPort.save(usuario);

        // TODO ENVIA E-MAIL ASSINCRONO

        return usuarioMapper.toCadastroUsuarioInputResponseFromEntity(usuarioPersistido);
    }
}