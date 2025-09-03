package br.com.ripplo.modules.usuario.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.usuario.adapters.output.entity.PreferenciasUsuarioEntity;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.PreferenciasUsuarioMapper;
import br.com.ripplo.modules.usuario.domain.models.PreferenciasUsuario;
import org.springframework.stereotype.Component;

@Component
public class PreferenciasUsuarioMapperImpl implements PreferenciasUsuarioMapper {

    @Override
    public PreferenciasUsuarioEntity toEntityFromDomain(PreferenciasUsuario preferencias) {

        if (preferencias == null) return null;

        return new PreferenciasUsuarioEntity(
                preferencias.getId(),
                preferencias.getHoraInicioDia(),
                preferencias.getHoraTerminoDia(),
                preferencias.getSexo(),
                preferencias.getAtividadeFisica(),
                preferencias.getUnidadeMedidaLiquido()
        );
    }
}