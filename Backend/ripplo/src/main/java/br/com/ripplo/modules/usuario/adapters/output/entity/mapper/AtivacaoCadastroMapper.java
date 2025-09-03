package br.com.ripplo.modules.usuario.adapters.output.entity.mapper;

import br.com.ripplo.modules.usuario.adapters.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.modules.usuario.domain.models.AtivacaoCadastro;

public interface AtivacaoCadastroMapper {
    AtivacaoCadastroEntity toEntityFromDomain(AtivacaoCadastro ativacaoCadastro);
}