package br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.mapper;

import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.modules.ativacaocadastro.domain.models.AtivacaoCadastro;

public interface AtivacaoCadastroMapper {
    AtivacaoCadastroEntity toEntityFromDomain(AtivacaoCadastro ativacaoCadastro);
}