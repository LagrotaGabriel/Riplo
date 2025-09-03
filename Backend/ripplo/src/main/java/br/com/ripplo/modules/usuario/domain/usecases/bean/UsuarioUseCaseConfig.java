package br.com.ripplo.modules.usuario.domain.usecases.bean;

import br.com.ripplo.modules.email.services.EmailService;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.modules.usuario.domain.usecases.impl.UsuarioUseCaseImpl;
import br.com.ripplo.modules.usuario.ports.output.UsuarioRepositoryOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UsuarioUseCaseConfig {

    @Bean
    public UsuarioUseCaseImpl usuarioUseCase(UsuarioRepositoryOutputPort usuarioRepositoryOutputPort,
                                             UsuarioMapper usuarioMapper,
                                             EmailService emailService) {

        return new UsuarioUseCaseImpl(usuarioRepositoryOutputPort, usuarioMapper, emailService);
    }
}