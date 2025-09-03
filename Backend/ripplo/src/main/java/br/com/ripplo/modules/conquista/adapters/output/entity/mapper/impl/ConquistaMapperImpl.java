package br.com.ripplo.modules.conquista.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.conquista.adapters.output.entity.ConquistaEntity;
import br.com.ripplo.modules.conquista.adapters.output.entity.mapper.ConquistaMapper;
import br.com.ripplo.modules.conquista.domain.models.Conquista;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConquistaMapperImpl implements ConquistaMapper {

    @Override
    public List<ConquistaEntity> toEntityListFromDomainList(List<Conquista> conquistas) {

        if (conquistas == null) return null;

        return conquistas.stream().map(this::toEntityFromDomain).toList();
    }

    @Override
    public ConquistaEntity toEntityFromDomain(Conquista conquista) {

        if (conquista == null) return null;

        return new ConquistaEntity(
                conquista.getId(),
                conquista.getDataHoraObtencao(),
                conquista.getTipoConquista()
        );
    }
}