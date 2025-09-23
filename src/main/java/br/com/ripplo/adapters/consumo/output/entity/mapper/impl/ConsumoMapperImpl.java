package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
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
    public List<ConsumoEntity> toEntityFromDomainList(List<Consumo> registrosConsumo) {

        if (registrosConsumo == null) return null;

        return registrosConsumo.stream()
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
    public List<Consumo> toDomainListFromEntityList(List<ConsumoEntity> registrosConsumo) {

        if (registrosConsumo == null) return null;

        return registrosConsumo.stream()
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
    public Consumo toDomainFromRegistroConsumoInputRequest(RegistroConsumoInputRequest registroConsumoInputRequest) {

        if (registroConsumoInputRequest == null) return null;

        return new Consumo(
                null,
                LocalDateTime.now(),
                registroConsumoInputRequest.quantidadeConsumida()
        );
    }

    @Override
    public RegistroConsumoInputResponse toRegistroConsumoInputResponseFromDomain(Consumo consumo,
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

        return new RegistroConsumoInputResponse(
                consumo.getQuantidadeConsumida(),
                metaDiaria.getQuantidadeAtual(),
                quantidadeRestante,
                percentualAtingido,
                (quantidadeRestante <= 0)
        );
    }
}