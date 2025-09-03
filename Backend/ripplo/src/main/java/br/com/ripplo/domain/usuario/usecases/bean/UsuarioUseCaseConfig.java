package br.com.ripplo.domain.usuario.usecases.bean;

import br.com.ripplo.domain.email.services.EmailService;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.domain.usuario.usecases.impl.UsuarioUseCaseImpl;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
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