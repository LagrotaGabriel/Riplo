package br.com.ripplo.adapters.consumo.output.entity.mapper;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;

import java.util.List;

public interface ConsumoMapper {

    List<ConsumoEntity> toEntityFromDomainList(List<Consumo> registrosConsumo);

    ConsumoEntity toEntityFromDomain(Consumo consumo);

    List<Consumo> toDomainListFromEntityList(List<ConsumoEntity> registrosConsumo);

    Consumo toDomainFromEntity(ConsumoEntity consumoEntity);

    Consumo toDomainFromRegistroConsumoInputRequest(RegistroConsumoInputRequest registroConsumoInputRequest);

    RegistroConsumoInputResponse toRegistroConsumoInputResponseFromDomain(Consumo consumo, MetaDiaria metaDiaria);
}
