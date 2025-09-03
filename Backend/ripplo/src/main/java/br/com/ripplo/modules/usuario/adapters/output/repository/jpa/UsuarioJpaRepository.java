package br.com.ripplo.modules.usuario.adapters.output.repository.jpa;

import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, UUID> {

    Optional<UsuarioEntity> findByEmail(String email);

    Boolean existsByEmail(String email);
}
