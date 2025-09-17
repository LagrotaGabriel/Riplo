package br.com.ripplo.adapters.consumo.output.entity.mapper;

import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;

import java.util.List;

public interface RegistroConsumoMapper {

    List<RegistroConsumoEntity> toEntityFromDomainList(List<RegistroConsumo> registrosConsumo);

    RegistroConsumoEntity toEntityFromDomain(RegistroConsumo registroConsumo);

    List<RegistroConsumo> toDomainListFromEntityList(List<RegistroConsumoEntity> registrosConsumo);

    RegistroConsumo toDomainFromEntity(RegistroConsumoEntity registroConsumoEntity);
}
