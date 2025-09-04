package br.com.ripplo.adapters.usuario.output.repository;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UsuarioRepositoryOutputAdapter implements UsuarioRepositoryOutputPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioRepositoryOutputAdapter(UsuarioJpaRepository usuarioJpaRepository, UsuarioMapper usuarioMapper) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public UsuarioEntity save(Usuario usuario) {
        UsuarioEntity usuarioEntity = usuarioMapper.toEntityFromDomain(usuario);
        return usuarioJpaRepository.save(usuarioEntity);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return usuarioJpaRepository.existsByEmail(
                email
        );
    }

    @Override
    public Optional<UsuarioEntity> findByEmail(String email) {
        return usuarioJpaRepository.findByEmail(email);
    }

    @Override
    public Optional<UsuarioEntity> findById(UUID idUsuarioSessao) {
        return usuarioJpaRepository.findById(idUsuarioSessao);
    }
}