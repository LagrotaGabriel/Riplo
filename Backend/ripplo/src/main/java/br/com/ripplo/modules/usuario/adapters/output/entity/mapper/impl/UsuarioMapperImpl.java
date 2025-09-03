package br.com.ripplo.modules.usuario.adapters.output.entity.mapper.impl;

import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.mapper.AtivacaoCadastroMapper;
import br.com.ripplo.modules.conquista.adapters.output.entity.mapper.ConquistaMapper;
import br.com.ripplo.modules.metadiaria.adapters.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.modules.usuario.adapters.output.entity.UsuarioEntity;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.PreferenciasUsuarioMapper;
import br.com.ripplo.modules.usuario.adapters.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.modules.usuario.domain.models.Usuario;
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
                preferenciasUsuarioMapper.toEntityFromDomain(usuario.getPreferencias()),
                ativacaoCadastroMapper.toEntityFromDomain(usuario.getAtivacaoCadastro()),
                metasDiariasMapper.toEntityListFromDomainList(usuario.getMetasDiarias()),
                conquistaMapper.toEntityListFromDomainList(usuario.getConquistas())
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
                new ArrayList<>(),
                new ArrayList<>()
        );
    }

    @Override
    public CadastroUsuarioInputResponse toCadastroUsuarioInputResponseFromEntity(UsuarioEntity usuarioPersistido) {

        return new CadastroUsuarioInputResponse(
                usuarioPersistido.getId(),
                usuarioPersistido.getNome(),
                usuarioPersistido.getEmail()
        );
    }
}