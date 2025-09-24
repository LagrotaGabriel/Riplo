package br.com.ripplo.domain.consumo.usecases.bean;

import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.usecases.HistoricoConsumoUseCase;
import br.com.ripplo.domain.consumo.usecases.impl.HistoricoConsumoUseCaseImpl;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HistoricoConsumoUseCaseConfig {

    @Bean
    public HistoricoConsumoUseCase historicoConsumoUseCase(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                                           ConsumoMapper consumoMapper) {

        return new HistoricoConsumoUseCaseImpl(usuarioRepositoryOutputPort, consumoMapper);
    }
}