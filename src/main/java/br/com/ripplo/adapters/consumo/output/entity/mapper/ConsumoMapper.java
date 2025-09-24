package br.com.ripplo.adapters.consumo.output.entity.mapper;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;

import java.util.List;

public interface ConsumoMapper {

    List<ConsumoEntity> toEntityFromDomainList(List<Consumo> consumos);

    ConsumoEntity toEntityFromDomain(Consumo consumo);

    List<Consumo> toDomainListFromEntityList(List<ConsumoEntity> consumos);

    Consumo toDomainFromEntity(ConsumoEntity consumoEntity);

    Consumo toDomainFromRegistrarConsumoInputRequest(RegistrarConsumoInputRequest registrarConsumoInputRequest);

    RegistrarConsumoInputResponse toRegistrarConsumoInputResponseFromDomain(Consumo consumo, MetaDiaria metaDiaria);

    HistoricoConsumoInputResponse toHistoricoConsumoInputResponseFromDomain(List<Consumo> consumos);
}
