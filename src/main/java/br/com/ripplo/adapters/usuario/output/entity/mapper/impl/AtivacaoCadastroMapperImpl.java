package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.CodigoAtivacaoMapper;
import br.com.ripplo.adapters.usuario.output.entity.mapper.AtivacaoCadastroMapper;
import br.com.ripplo.domain.usuario.models.AtivacaoCadastro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AtivacaoCadastroMapperImpl implements AtivacaoCadastroMapper {

    private final CodigoAtivacaoMapper codigoAtivacaoMapper;

    @Override
    public AtivacaoCadastroEntity toEntityFromDomain(AtivacaoCadastro ativacaoCadastro) {

        if (ativacaoCadastro == null) return null;

        return new AtivacaoCadastroEntity(
                ativacaoCadastro.getId(),
                ativacaoCadastro.getDataHoraAtivacao(),
                ativacaoCadastro.getAtivado(),
                codigoAtivacaoMapper.toEntityListFromDomainList(ativacaoCadastro.getCodigosAtivacao())
        );
    }

    @Override
    public AtivacaoCadastro toDomainFromEntity(AtivacaoCadastroEntity ativacaoCadastro) {

        if (ativacaoCadastro == null) return null;

        return new AtivacaoCadastro(
                ativacaoCadastro.getId(),
                ativacaoCadastro.getDataHoraAtivacao(),
                ativacaoCadastro.getIsAtivado(),
                codigoAtivacaoMapper.toDomainListFromEntityList(ativacaoCadastro.getCodigosAtivacao())
        );
    }
}