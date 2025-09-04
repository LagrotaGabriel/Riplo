package br.com.ripplo.ports.usuario.output;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.domain.usuario.models.Usuario;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositoryOutputPort {

    UsuarioEntity save(Usuario usuario);

    Boolean existsByEmail(String email);

    Optional<UsuarioEntity> findByEmail(String email);

    Optional<UsuarioEntity> findById(UUID idUsuarioSessao);
}