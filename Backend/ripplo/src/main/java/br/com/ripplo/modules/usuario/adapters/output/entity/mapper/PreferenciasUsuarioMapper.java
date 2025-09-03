package br.com.ripplo.modules.usuario.adapters.output.entity.mapper;

import br.com.ripplo.modules.usuario.adapters.output.entity.PreferenciasUsuarioEntity;
import br.com.ripplo.modules.usuario.domain.models.PreferenciasUsuario;

public interface PreferenciasUsuarioMapper {

    PreferenciasUsuarioEntity toEntityFromDomain(PreferenciasUsuario preferencias);
}