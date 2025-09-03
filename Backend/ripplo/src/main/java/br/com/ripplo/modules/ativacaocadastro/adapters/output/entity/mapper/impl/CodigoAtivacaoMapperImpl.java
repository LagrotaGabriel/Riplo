package br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.mapper.CodigoAtivacaoMapper;
import br.com.ripplo.modules.ativacaocadastro.domain.models.CodigoAtivacao;
import org.springframework.stereotype.Component;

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

        return new CodigoAtivacaoEntity(
                codigoAtivacao.getId(),
                codigoAtivacao.getDataHoraEmissao(),
                codigoAtivacao.getDataHoraExpiracao(),
                codigoAtivacao.getCodigoAtivacao()
        );
    }
}