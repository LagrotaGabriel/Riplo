package br.com.ripplo.modules.metadiaria.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.consumo.adapters.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.modules.metadiaria.adapters.output.entity.MetaDiariaEntity;
import br.com.ripplo.modules.metadiaria.adapters.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.modules.metadiaria.domain.models.MetaDiaria;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MetasDiariasMapperImpl implements MetasDiariasMapper {

    private final RegistroConsumoMapper registroConsumoMapper;

    @Override
    public List<MetaDiariaEntity> toEntityListFromDomainList(List<MetaDiaria> metasDiarias) {

        if (metasDiarias == null) return new ArrayList<>();

        return metasDiarias.stream()
                .map(this::toEntityFromDomain)
                .toList();
    }

    @Override
    public MetaDiariaEntity toEntityFromDomain(MetaDiaria metaDiaria) {

        if (metaDiaria == null) return null;

        return new MetaDiariaEntity(
                metaDiaria.getId(),
                metaDiaria.getData(),
                metaDiaria.getQuantidadeAlvo(),
                metaDiaria.getQuantidadeAtual(),
                registroConsumoMapper.toEntityFromDomainList(metaDiaria.getRegistrosConsumo())
        );
    }
}