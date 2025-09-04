package br.com.ripplo.adapters.usuario.output.entity.mapper;

import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.enums.StatusCadastroUsuarioEnum;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.domain.usuario.models.Usuario;

public interface UsuarioMapper {

    UsuarioEntity toEntityFromDomain(Usuario usuario);

    Usuario toDomainFromEntity(UsuarioEntity entity);

    Usuario toDomainFromCadastroUsuarioInputRequest(CadastroUsuarioInputRequest request);

    CadastroUsuarioInputResponse toCadastroUsuarioInputResponseFromEntity(
            UsuarioEntity usuarioPersistido,
            StatusCadastroUsuarioEnum statusCadastroUsuario
    );
}