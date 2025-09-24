package br.com.ripplo.domain.consumo.usecases.impl;


import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.consumo.usecases.RegistrarConsumoUseCase;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.transaction.annotation.Transactional;

public class RegistrarConsumoUseCaseImpl implements RegistrarConsumoUseCase {

    private final UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;
    private final ConsumoMapper consumoMapper;

    public RegistrarConsumoUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                      ConsumoMapper consumoMapper) {

        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.consumoMapper = consumoMapper;
    }

    @Override
    @Transactional
    public RegistrarConsumoInputResponse registrarConsumo(LoginUser usuarioSessao,
                                                         RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        Consumo consumo = consumoMapper.toDomainFromRegistrarConsumoInputRequest(registrarConsumoInputRequest);
        Usuario usuario = usuarioRepositoryOutputPort.obtemUsuarioPorEmail(usuarioSessao.getUsername());

        MetaDiaria metaDiaria = usuario.obtemMetaDiaria();
        if (metaDiaria == null) usuario.geraNovaMetaDiaria();

        usuario.registrarNovoConsumo(consumo);

        usuarioRepositoryOutputPort.realizaPersistencia(usuario);

        return consumoMapper.toRegistrarConsumoInputResponseFromDomain(consumo, metaDiaria);
    }
}