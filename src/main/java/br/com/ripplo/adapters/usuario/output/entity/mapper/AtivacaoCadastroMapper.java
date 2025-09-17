package br.com.ripplo.adapters.usuario.output.entity.mapper;

import br.com.ripplo.adapters.usuario.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.domain.usuario.models.AtivacaoCadastro;

public interface AtivacaoCadastroMapper {

    AtivacaoCadastroEntity toEntityFromDomain(AtivacaoCadastro ativacaoCadastro);

    AtivacaoCadastro toDomainFromEntity(AtivacaoCadastroEntity ativacaoCadastro);
}