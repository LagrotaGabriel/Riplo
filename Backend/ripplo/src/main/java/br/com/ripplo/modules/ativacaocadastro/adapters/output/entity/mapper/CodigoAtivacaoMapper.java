package br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.mapper;

import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.modules.ativacaocadastro.domain.models.CodigoAtivacao;

import java.util.List;

public interface CodigoAtivacaoMapper {
    List<CodigoAtivacaoEntity> toEntityListFromDomainList(List<CodigoAtivacao> codigosAtivacao);
    CodigoAtivacaoEntity toEntityFromDomain(CodigoAtivacao codigoAtivacao);
}
