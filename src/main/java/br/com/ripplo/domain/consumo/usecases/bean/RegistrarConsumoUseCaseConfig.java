package br.com.ripplo.domain.consumo.usecases.bean;

import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.usecases.impl.RegistrarConsumoUseCaseImpl;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RegistrarConsumoUseCaseConfig {

    @Bean
    public RegistrarConsumoUseCaseImpl registrarConsumoUseCase(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                                             ConsumoMapper consumoMapper) {

        return new RegistrarConsumoUseCaseImpl(usuarioRepositoryOutputPort, consumoMapper);
    }
}