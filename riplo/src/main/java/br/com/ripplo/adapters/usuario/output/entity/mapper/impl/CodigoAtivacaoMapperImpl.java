package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.CodigoAtivacaoMapper;
import br.com.ripplo.domain.usuario.models.CodigoAtivacao;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class CodigoAtivacaoMapperImpl implements CodigoAtivacaoMapper {

    @Override
    public List<CodigoAtivacaoEntity> toEntityListFromDomainList(List<CodigoAtivacao> codigosAtivacao) {

        if (codigosAtivacao == null) return new ArrayList<>();

        return codigosAtivacao.stream()
                .map(this::toEntityFromDomain)
                .toList();
    }

    @Override
    public CodigoAtivacaoEntity toEntityFromDomain(CodigoAtivacao codigoAtivacao) {

        if (codigoAtivacao == null) return null;

        LocalDateTime dataHoraEmissao = LocalDateTime.now();
        LocalDateTime dataHoraExpiracao = dataHoraEmissao.plusHours(1); // Exemplo: expira em 1 hora

        return new CodigoAtivacaoEntity(
                codigoAtivacao.getId(),
                dataHoraEmissao,
                dataHoraExpiracao,
                codigoAtivacao.getCodigoAtivacao()
        );
    }

    @Override
    public List<CodigoAtivacao> toDomainListFromEntityList(List<CodigoAtivacaoEntity> codigosAtivacao) {

        if (codigosAtivacao == null) return new ArrayList<>();

        return codigosAtivacao.stream()
                .map(this::toDomainFromEntity)
                .toList();
    }

    @Override
    public CodigoAtivacao toDomainFromEntity(CodigoAtivacaoEntity codigoAtivacaoEntity) {

        if (codigoAtivacaoEntity == null) return null;

        return new CodigoAtivacao(
                codigoAtivacaoEntity.getId(),
                codigoAtivacaoEntity.getDataHoraEmissao(),
                codigoAtivacaoEntity.getDataHoraExpiracao(),
                codigoAtivacaoEntity.getCodigoAtivacao()
        );
    }
}