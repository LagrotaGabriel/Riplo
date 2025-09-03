package br.com.ripplo.modules.consumo.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.consumo.adapters.output.entity.RegistroConsumoEntity;
import br.com.ripplo.modules.consumo.adapters.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.modules.consumo.domain.models.RegistroConsumo;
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
}