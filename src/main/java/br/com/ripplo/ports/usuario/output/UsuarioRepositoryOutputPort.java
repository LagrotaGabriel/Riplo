package br.com.ripplo.ports.usuario.output;

import br.com.ripplo.domain.usuario.models.Usuario;

import java.util.UUID;

public interface UsuarioRepositoryOutputPort {

    Usuario realizaPersistencia(Usuario usuario);

    Boolean verificaSeExiste(String email);

    Usuario obtemUsuarioPorEmail(String email);

    Usuario obtemUsuarioPorId(UUID id);
}