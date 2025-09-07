package br.com.ripplo.adapters.usuario.output.repository;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.domain.usuario.exception.UsuarioNaoEncontradoException;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Slf4j
@Repository
public class UsuarioRepositoryOutputAdapter implements UsuarioRepositoryOutputPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioRepositoryOutputAdapter(UsuarioJpaRepository usuarioJpaRepository, UsuarioMapper usuarioMapper) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public Usuario realizaPersistencia(Usuario usuario) {
        UsuarioEntity usuarioEntity = usuarioMapper.toEntityFromDomain(usuario);
        return usuarioMapper.toDomainFromEntity(usuarioJpaRepository.save(usuarioEntity));
    }

    @Override
    public Boolean verificaSeExiste(String email) {
        return usuarioJpaRepository.existsByEmail(
                email
        );
    }

    @Override
    public Usuario obtemUsuarioPorEmail(String email) {

        UsuarioEntity usuarioEntity =
                usuarioJpaRepository.findByEmail(email)
                        .orElseThrow(() -> {
                            log.error("Usuário não encontrado para o e-mail: {}", email);
                            return new UsuarioNaoEncontradoException("Usuário não encontrado para o e-mail fornecido.");
                        });

        return usuarioMapper.toDomainFromEntity(usuarioEntity);
    }

    @Override
    public Usuario obtemUsuarioPorId(UUID id) {

        UsuarioEntity usuarioEntity =
                usuarioJpaRepository.findById(id)
                        .orElseThrow(() -> {
                            log.error("Usuário não encontrado para o id: {}", id);
                            return new UsuarioNaoEncontradoException("Usuário não encontrado para o id fornecido.");
                        });

        return usuarioMapper.toDomainFromEntity(usuarioEntity);
    }
}