package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.conquista.output.entity.mapper.ConquistaMapper;
import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.enums.StatusCadastroUsuarioEnum;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.AtivacaoCadastroMapper;
import br.com.ripplo.adapters.usuario.output.entity.mapper.PreferenciasUsuarioMapper;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.domain.usuario.models.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@RequiredArgsConstructor
public class UsuarioMapperImpl implements UsuarioMapper {

    private final PreferenciasUsuarioMapper preferenciasUsuarioMapper;
    private final AtivacaoCadastroMapper ativacaoCadastroMapper;
    private final MetasDiariasMapper metasDiariasMapper;
    private final ConquistaMapper conquistaMapper;

    @Override
    public UsuarioEntity toEntityFromDomain(Usuario usuario) {

        return new UsuarioEntity(
                usuario.getId(),
                usuario.getDataHoraCadastro(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getSenha(),
                usuario.getPeso(),
                usuario.getIdade(),
                usuario.getStatusConta(),
                preferenciasUsuarioMapper.toEntityFromDomain(usuario.getPreferencias()),
                ativacaoCadastroMapper.toEntityFromDomain(usuario.getAtivacaoCadastro()),
                metasDiariasMapper.toEntityListFromDomainList(usuario.getMetasDiarias()),
                conquistaMapper.toEntityListFromDomainList(usuario.getConquistas())
        );
    }

    @Override
    public Usuario toDomainFromEntity(UsuarioEntity entity) {

        return new Usuario(
                entity.getId(),
                entity.getDataHoraCadastro(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenha(),
                entity.getPeso(),
                entity.getIdade(),
                entity.getStatusConta(),
                preferenciasUsuarioMapper.toDomainFromEntity(entity.getPreferencias()),
                ativacaoCadastroMapper.toDomainFromEntity(entity.getAtivacaoCadastro()),
                metasDiariasMapper.toDomainListFromEntityList(entity.getMetasDiarias()),
                conquistaMapper.toDomainListFromEntityList(entity.getConquistas())
        );
    }

    @Override
    public Usuario toDomainFromCadastroUsuarioInputRequest(CadastroUsuarioInputRequest request) {

        return new Usuario(
                null,
                null,
                request.nome(),
                request.email(),
                request.senha(),
                null,
                null,
                null,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );
    }

    @Override
    public CadastroUsuarioInputResponse toCadastroUsuarioInputResponseFromEntity(UsuarioEntity usuarioPersistido,
                                                                                 StatusCadastroUsuarioEnum statusCadastroUsuario) {

        return new CadastroUsuarioInputResponse(
                usuarioPersistido.getId(),
                usuarioPersistido.getNome(),
                usuarioPersistido.getEmail(),
                statusCadastroUsuario
        );
    }
}