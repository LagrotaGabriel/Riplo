package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class RegistroConsumoMapperImpl implements RegistroConsumoMapper {

    @Override
    public List<RegistroConsumoEntity> toEntityFromDomainList(List<RegistroConsumo> registrosConsumo) {

        if (registrosConsumo == null) return null;

        return registrosConsumo.stream()
                .map(this::toEntityFromDomain)
                .toList();
    }

    @Override
    public RegistroConsumoEntity toEntityFromDomain(RegistroConsumo registroConsumo) {

        if (registroConsumo == null) return null;

        return new RegistroConsumoEntity(
                registroConsumo.getId(),
                registroConsumo.getDataHoraCadastro(),
                registroConsumo.getQuantidadeConsumida()
        );
    }

    @Override
    public List<RegistroConsumo> toDomainListFromEntityList(List<RegistroConsumoEntity> registrosConsumo) {

        if (registrosConsumo == null) return null;

        return registrosConsumo.stream()
                .map(this::toDomainFromEntity)
                .toList();
    }

    @Override
    public RegistroConsumo toDomainFromEntity(RegistroConsumoEntity registroConsumoEntity) {

        if (registroConsumoEntity == null) return null;

        return new RegistroConsumo(
                registroConsumoEntity.getId(),
                registroConsumoEntity.getDataHoraCadastro(),
                registroConsumoEntity.getQuantidadeConsumida()
        );
    }

    @Override
    public RegistroConsumo toDomainFromRegistroConsumoInputRequest(RegistroConsumoInputRequest registroConsumoInputRequest) {

        if (registroConsumoInputRequest == null) return null;

        return new RegistroConsumo(
                null,
                LocalDateTime.now(),
                registroConsumoInputRequest.quantidadeConsumida()
        );
    }

    @Override
    public RegistroConsumoInputResponse toRegistroConsumoInputResponseFromDomain(RegistroConsumo registroConsumo,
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
                registroConsumo.getQuantidadeConsumida(),
                metaDiaria.getQuantidadeAtual(),
                quantidadeRestante,
                percentualAtingido,
                (quantidadeRestante <= 0)
        );
    }
}