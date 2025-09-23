package br.com.ripplo.domain.consumo.usecases.impl;


import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.consumo.usecases.RegistroConsumoUseCase;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.transaction.annotation.Transactional;

public class RegistroConsumoUseCaseImpl implements RegistroConsumoUseCase {

    private final UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;
    private final ConsumoMapper consumoMapper;

    public RegistroConsumoUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                      ConsumoMapper consumoMapper) {

        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.consumoMapper = consumoMapper;
    }

    @Override
    @Transactional
    public RegistroConsumoInputResponse registrarConsumo(LoginUser usuarioSessao,
                                                         RegistroConsumoInputRequest registroConsumoInputRequest) {

        Consumo consumo = consumoMapper.toDomainFromRegistroConsumoInputRequest(registroConsumoInputRequest);
        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorEmail(usuarioSessao.getUsername());

        MetaDiaria metaDiaria = usuario.obtemMetaDiaria();
        if (metaDiaria == null) usuario.geraNovaMetaDiaria();

        usuario.adicionaRegistroConsumo(consumo);

        usuarioRepositoryOutputPort.realizaPersistencia(usuario);

        return consumoMapper.toRegistroConsumoInputResponseFromDomain(consumo, metaDiaria);
    }
}