package br.com.ripplo.modules.usuario.adapters.output.entity.mapper;

import br.com.ripplo.modules.usuario.adapters.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.modules.usuario.domain.models.CodigoAtivacao;

import java.util.List;

public interface CodigoAtivacaoMapper {
    List<CodigoAtivacaoEntity> toEntityListFromDomainList(List<CodigoAtivacao> codigosAtivacao);
    CodigoAtivacaoEntity toEntityFromDomain(CodigoAtivacao codigoAtivacao);
}
