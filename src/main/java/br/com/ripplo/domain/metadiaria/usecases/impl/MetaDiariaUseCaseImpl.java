package br.com.ripplo.domain.metadiaria.usecases.impl;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.metadiaria.usecases.MetaDiariaUseCase;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.transaction.annotation.Transactional;

public class MetaDiariaUseCaseImpl implements MetaDiariaUseCase {

    UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;
    MetasDiariasMapper metasDiariasMapper;

    public MetaDiariaUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                 MetasDiariasMapper metasDiariasMapper) {

        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.metasDiariasMapper = metasDiariasMapper;
    }

    @Override
    @Transactional
    public MetaDiariaInputResponse obterMetaDiaria(LoginUser loginUser) {

        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorEmail(loginUser.getUsername());

        MetaDiaria metaDiaria = usuario.obtemMetaDiaria();

        if (metaDiaria == null) {
            usuario.geraNovaMetaDiaria();
            usuarioRepositoryOutputPort.realizaPersistencia(usuario);
            metaDiaria = usuario.obtemMetaDiaria();
        }

        return metasDiariasMapper.toMetaDiariaInputResponseFromDomain(metaDiaria);
    }
}