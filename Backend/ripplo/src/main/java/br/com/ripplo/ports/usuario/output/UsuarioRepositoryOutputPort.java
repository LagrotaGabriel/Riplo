package br.com.ripplo.ports.usuario.output;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.domain.usuario.models.Usuario;

import java.util.Optional;

public interface UsuarioRepositoryOutputPort {

    UsuarioEntity save(Usuario usuario);

    Boolean existsByEmail(String email);

    Optional<UsuarioEntity> findByEmail(String email);
}