package br.com.ripplo.modules.consumo.adapters.output.entity.mapper;

import br.com.ripplo.modules.consumo.adapters.output.entity.RegistroConsumoEntity;
import br.com.ripplo.modules.consumo.domain.models.RegistroConsumo;

import java.util.List;

public interface RegistroConsumoMapper {

    List<RegistroConsumoEntity> toEntityFromDomainList(List<RegistroConsumo> registrosConsumo);

    RegistroConsumoEntity toEntityFromDomain(RegistroConsumo registroConsumo);
}
