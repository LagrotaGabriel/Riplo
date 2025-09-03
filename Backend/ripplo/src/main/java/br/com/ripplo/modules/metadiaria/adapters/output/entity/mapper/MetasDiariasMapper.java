package br.com.ripplo.modules.metadiaria.adapters.output.entity.mapper;

import br.com.ripplo.modules.metadiaria.adapters.output.entity.MetaDiariaEntity;
import br.com.ripplo.modules.metadiaria.domain.models.MetaDiaria;

import java.util.List;

public interface MetasDiariasMapper {

    List<MetaDiariaEntity> toEntityListFromDomainList(List<MetaDiaria> metasDiarias);

    MetaDiariaEntity toEntityFromDomain(MetaDiaria metaDiaria);
}