package br.com.ripplo.modules.usuario.ports.output;

import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.domain.models.Usuario;

public interface UsuarioRepositoryOutputPort {

    UsuarioEntity save(Usuario usuario);

    Boolean existsByEmail(String email);
}