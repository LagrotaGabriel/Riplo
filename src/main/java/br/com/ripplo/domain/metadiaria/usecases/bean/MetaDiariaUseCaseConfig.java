package br.com.ripplo.domain.metadiaria.usecases.bean;

import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.domain.metadiaria.usecases.impl.MetaDiariaUseCaseImpl;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetaDiariaUseCaseConfig {

    @Bean
    public MetaDiariaUseCaseImpl metaDiariaUseCaseBean(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                                       MetasDiariasMapper metasDiariasMapper) {

        return new MetaDiariaUseCaseImpl(usuarioRepositoryOutputPort, metasDiariasMapper);
    }
}