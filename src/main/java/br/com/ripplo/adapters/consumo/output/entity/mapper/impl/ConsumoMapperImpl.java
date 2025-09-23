package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ConsumoMapperImpl implements ConsumoMapper {

    @Override
    public List<ConsumoEntity> toEntityFromDomainList(List<Consumo> consumos) {

        if (consumos == null) return null;

        return consumos.stream()
                .map(this::toEntityFromDomain)
                .toList();
    }

    @Override
    public ConsumoEntity toEntityFromDomain(Consumo consumo) {

        if (consumo == null) return null;

        return new ConsumoEntity(
                consumo.getId(),
                consumo.getDataHoraCadastro(),
                consumo.getQuantidadeConsumida()
        );
    }

    @Override
    public List<Consumo> toDomainListFromEntityList(List<ConsumoEntity> consumos) {

        if (consumos == null) return null;

        return consumos.stream()
                .map(this::toDomainFromEntity)
                .toList();
    }

    @Override
    public Consumo toDomainFromEntity(ConsumoEntity consumoEntity) {

        if (consumoEntity == null) return null;

        return new Consumo(
                consumoEntity.getId(),
                consumoEntity.getDataHoraCadastro(),
                consumoEntity.getQuantidadeConsumida()
        );
    }

    @Override
    public Consumo toDomainFromRegistrarConsumoInputRequest(RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        if (registrarConsumoInputRequest == null) return null;

        return new Consumo(
                null,
                LocalDateTime.now(),
                registrarConsumoInputRequest.quantidadeConsumida()
        );
    }

    @Override
    public RegistrarConsumoInputResponse toRegistrarConsumoInputResponseFromDomain(Consumo consumo,
                                                                                 MetaDiaria metaDiaria) {

        if (metaDiaria == null) return null;

        double quantidadeRestante =
                (metaDiaria.getQuantidadeAlvo() - metaDiaria.getQuantidadeAtual()) < 0
                        ? 0
                        : (metaDiaria.getQuantidadeAlvo() - metaDiaria.getQuantidadeAtual());

        Double percentualAtingido =
                (((metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100) > 100)
                        ? 100
                        : ((metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100);

        return new RegistrarConsumoInputResponse(
                consumo.getQuantidadeConsumida(),
                metaDiaria.getQuantidadeAtual(),
                quantidadeRestante,
                percentualAtingido,
                (quantidadeRestante <= 0)
        );
    }
}