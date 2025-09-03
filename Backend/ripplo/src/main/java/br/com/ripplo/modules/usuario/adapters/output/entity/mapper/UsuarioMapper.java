package br.com.ripplo.modules.usuario.adapters.output.entity.mapper;

import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.domain.models.Usuario;

public interface UsuarioMapper {

    UsuarioEntity toEntityFromDomain(Usuario usuario);

    Usuario toDomainFromCadastroUsuarioInputRequest(CadastroUsuarioInputRequest request);

    CadastroUsuarioInputResponse toCadastroUsuarioInputResponseFromEntity(UsuarioEntity usuarioPersistido);
}