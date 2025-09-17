package br.com.ripplo.adapters.usuario.output.entity.mapper;

import br.com.ripplo.adapters.usuario.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.domain.usuario.models.CodigoAtivacao;

import java.util.List;

public interface CodigoAtivacaoMapper {

    List<CodigoAtivacaoEntity> toEntityListFromDomainList(List<CodigoAtivacao> codigosAtivacao);

    CodigoAtivacaoEntity toEntityFromDomain(CodigoAtivacao codigoAtivacao);

    List<CodigoAtivacao> toDomainListFromEntityList(List<CodigoAtivacaoEntity> codigosAtivacao);

    CodigoAtivacao toDomainFromEntity(CodigoAtivacaoEntity codigoAtivacaoEntity);
}
