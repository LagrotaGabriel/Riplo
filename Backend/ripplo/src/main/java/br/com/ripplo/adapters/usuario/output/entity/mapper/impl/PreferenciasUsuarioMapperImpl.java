package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.PreferenciasUsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.PreferenciasUsuarioMapper;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;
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
                preferencias.getPeso(),
                preferencias.getIdade(),
                preferencias.getMetaDiariaSugerida(),
                preferencias.getSexo(),
                preferencias.getAtividadeFisica(),
                preferencias.getUnidadeMedidaLiquido()
        );
    }

    @Override
    public PreferenciasUsuario toDomainFromEntity(PreferenciasUsuarioEntity preferencias) {

        if (preferencias == null) return null;

        return new PreferenciasUsuario(
                preferencias.getId(),
                preferencias.getHoraInicioDia(),
                preferencias.getHoraTerminoDia(),
                preferencias.getPeso(),
                preferencias.getIdade(),
                preferencias.getMetaDiariaSugerida(),
                preferencias.getSexo(),
                preferencias.getAtividadeFisica(),
                preferencias.getUnidadeMedidaLiquido()
        );
    }
}