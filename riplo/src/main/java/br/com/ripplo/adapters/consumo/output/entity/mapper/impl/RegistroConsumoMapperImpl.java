package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import org.springframework.stereotype.Component;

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
}