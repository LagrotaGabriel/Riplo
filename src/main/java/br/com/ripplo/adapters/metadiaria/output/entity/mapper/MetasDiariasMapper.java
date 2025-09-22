package br.com.ripplo.adapters.metadiaria.output.entity.mapper;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.adapters.metadiaria.output.entity.MetaDiariaEntity;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;

import java.util.List;

public interface MetasDiariasMapper {

    List<MetaDiariaEntity> toEntityListFromDomainList(List<MetaDiaria> metasDiarias);

    MetaDiariaEntity toEntityFromDomain(MetaDiaria metaDiaria);

    List<MetaDiaria> toDomainListFromEntityList(List<MetaDiariaEntity> metasDiarias);

    MetaDiaria toDomainFromEntity(MetaDiariaEntity metaDiaria);

    MetaDiariaInputResponse toMetaDiariaInputResponseFromDomain(MetaDiaria metaDiaria);
}