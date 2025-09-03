package br.com.ripplo.modules.usuario.adapters.output.repository;

import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.modules.usuario.adapters.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.modules.usuario.domain.models.Usuario;
import br.com.ripplo.modules.usuario.ports.output.UsuarioRepositoryOutputPort;
import org.springframework.stereotype.Repository;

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
}