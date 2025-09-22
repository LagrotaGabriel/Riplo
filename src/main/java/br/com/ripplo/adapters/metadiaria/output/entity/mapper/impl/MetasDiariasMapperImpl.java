package br.com.ripplo.adapters.metadiaria.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.adapters.metadiaria.output.entity.MetaDiariaEntity;
import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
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

    @Override
    public List<MetaDiaria> toDomainListFromEntityList(List<MetaDiariaEntity> metasDiarias) {

        if (metasDiarias == null) return new ArrayList<>();

        return metasDiarias.stream()
                .map(this::toDomainFromEntity)
                .toList();
    }

    @Override
    public MetaDiaria toDomainFromEntity(MetaDiariaEntity metaDiaria) {

        if (metaDiaria == null) return null;

        return new MetaDiaria(
                metaDiaria.getId(),
                metaDiaria.getData(),
                metaDiaria.getQuantidadeAlvo(),
                metaDiaria.getQuantidadeAtual(),
                registroConsumoMapper.toDomainListFromEntityList(metaDiaria.getRegistrosConsumo())
        );
    }

    @Override
    public MetaDiariaInputResponse toMetaDiariaInputResponseFromDomain(MetaDiaria metaDiaria) {

        if (metaDiaria == null) return null;

        Double percentualAtingido = (metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100;

        return new MetaDiariaInputResponse(
                metaDiaria.getQuantidadeAlvo(),
                metaDiaria.getQuantidadeAtual(),
                percentualAtingido
        );
    }
}