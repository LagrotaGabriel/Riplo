package br.com.ripplo.domain.consumo.usecases.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.consumo.usecases.HistoricoConsumoUseCase;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class HistoricoConsumoUseCaseImpl implements HistoricoConsumoUseCase {

    private final UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;
    private final ConsumoMapper consumoMapper;

    public HistoricoConsumoUseCaseImpl(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                       ConsumoMapper consumoMapper) {

        this.usuarioRepositoryOutputPort = usuarioRepositoryOutputPort;
        this.consumoMapper = consumoMapper;
    }

    @Override
    @Transactional
    public HistoricoConsumoInputResponse consultarHistoricoConsumo(LoginUser loginUser,
                                                                   FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum) {

        List<Consumo> consumos =
                usuarioRepositoryOutputPort.obtemConsumosDoUsuario(
                        loginUser.getId(),
                        filtroHistoricoConsumoEnum
                );

        return consumoMapper.toHistoricoConsumoInputResponseFromDomain(consumos);
    }
}