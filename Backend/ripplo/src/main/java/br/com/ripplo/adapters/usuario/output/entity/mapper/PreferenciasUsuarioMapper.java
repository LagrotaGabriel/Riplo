package br.com.ripplo.adapters.usuario.output.entity.mapper;

import br.com.ripplo.adapters.usuario.output.entity.PreferenciasUsuarioEntity;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;

public interface PreferenciasUsuarioMapper {

    PreferenciasUsuarioEntity toEntityFromDomain(PreferenciasUsuario preferencias);

    PreferenciasUsuario toDomainFromEntity(PreferenciasUsuarioEntity preferencias);
}