package br.com.ripplo.adapters.metadiaria.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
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

    private final ConsumoMapper consumoMapper;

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
                consumoMapper.toEntityFromDomainList(metaDiaria.getConsumos())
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
                consumoMapper.toDomainListFromEntityList(metaDiaria.getConsumos())
        );
    }

    @Override
    public MetaDiariaInputResponse toMetaDiariaInputResponseFromDomain(MetaDiaria metaDiaria) {

        if (metaDiaria == null) return null;

        double percentualAtingido = (metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100;
        long percentualAtingidoSemCasasDecimais = Math.round(percentualAtingido);
        double percentualFinal = Math.min(percentualAtingidoSemCasasDecimais, 100);

        return new MetaDiariaInputResponse(
                metaDiaria.getQuantidadeAlvo(),
                metaDiaria.getQuantidadeAtual(),
                percentualFinal
        );
    }
}