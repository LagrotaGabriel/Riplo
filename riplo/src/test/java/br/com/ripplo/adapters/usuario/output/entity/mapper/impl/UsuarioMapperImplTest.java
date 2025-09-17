package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.conquista.output.entity.mapper.ConquistaMapper;
import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.request.CadastroUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.input.cadastro.dto.response.CadastroUsuarioInputResponse;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.adapters.usuario.output.entity.mapper.AtivacaoCadastroMapper;
import br.com.ripplo.adapters.usuario.output.entity.mapper.PreferenciasUsuarioMapper;
import br.com.ripplo.domain.usuario.models.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Mapper: UsuarioMapperImpl")
class UsuarioMapperImplTest {

    private UsuarioMapperImpl mapper;
    private PreferenciasUsuarioMapper preferenciasUsuarioMapper;
    private AtivacaoCadastroMapper ativacaoCadastroMapper;
    private MetasDiariasMapper metasDiariasMapper;
    private ConquistaMapper conquistaMapper;

    @BeforeEach
    void setUp() {
        preferenciasUsuarioMapper = mock(PreferenciasUsuarioMapper.class);
        ativacaoCadastroMapper = mock(AtivacaoCadastroMapper.class);
        metasDiariasMapper = mock(MetasDiariasMapper.class);
        conquistaMapper = mock(ConquistaMapper.class);
        mapper = new UsuarioMapperImpl(preferenciasUsuarioMapper, ativacaoCadastroMapper, metasDiariasMapper, conquistaMapper);
    }

    @Test
    @DisplayName("Deve mapear Usuario para UsuarioEntity")
    void deveMapearUsuarioParaUsuarioEntity() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "Nome Teste",
                "email@teste.com",
                "senha123",
                StatusContaEnum.ATIVA,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        when(preferenciasUsuarioMapper.toEntityFromDomain(null)).thenReturn(null);
        when(ativacaoCadastroMapper.toEntityFromDomain(null)).thenReturn(null);
        when(metasDiariasMapper.toEntityListFromDomainList(anyList())).thenReturn(new ArrayList<>());
        when(conquistaMapper.toEntityListFromDomainList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        UsuarioEntity resultado = mapper.toEntityFromDomain(usuario);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(usuario.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(usuario.getNome(), resultado.getNome(), "Nomes devem ser iguais");
        assertEquals(usuario.getEmail(), resultado.getEmail(), "Emails devem ser iguais");
        assertEquals(usuario.getSenha(), resultado.getSenha(), "Senhas devem ser iguais");
        assertEquals(usuario.getStatusConta(), resultado.getStatusConta(), "Status da conta deve ser igual");
        verify(preferenciasUsuarioMapper).toEntityFromDomain(null);
        verify(ativacaoCadastroMapper).toEntityFromDomain(null);
        verify(metasDiariasMapper).toEntityListFromDomainList(anyList());
        verify(conquistaMapper).toEntityListFromDomainList(anyList());
    }

    @Test
    @DisplayName("Deve mapear UsuarioEntity para Usuario")
    void deveMapearUsuarioEntityParaUsuario() {

        // Dados de entrada
        UsuarioEntity entity = new UsuarioEntity(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "Nome Teste",
                "email@teste.com",
                "senha123",
                StatusContaEnum.ATIVA,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        when(preferenciasUsuarioMapper.toDomainFromEntity(null)).thenReturn(null);
        when(ativacaoCadastroMapper.toDomainFromEntity(null)).thenReturn(null);
        when(metasDiariasMapper.toDomainListFromEntityList(anyList())).thenReturn(new ArrayList<>());
        when(conquistaMapper.toDomainListFromEntityList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        Usuario resultado = mapper.toDomainFromEntity(entity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(entity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(entity.getNome(), resultado.getNome(), "Nomes devem ser iguais");
        assertEquals(entity.getEmail(), resultado.getEmail(), "Emails devem ser iguais");
        assertEquals(entity.getSenha(), resultado.getSenha(), "Senhas devem ser iguais");
        assertEquals(entity.getStatusConta(), resultado.getStatusConta(), "Status da conta deve ser igual");
        verify(preferenciasUsuarioMapper).toDomainFromEntity(null);
        verify(ativacaoCadastroMapper).toDomainFromEntity(null);
        verify(metasDiariasMapper).toDomainListFromEntityList(anyList());
        verify(conquistaMapper).toDomainListFromEntityList(anyList());
    }

    @Test
    @DisplayName("Deve mapear CadastroUsuarioInputRequest para Usuario")
    void deveMapearCadastroUsuarioInputRequestParaUsuario() {

        // Dados de entrada
        CadastroUsuarioInputRequest request = new CadastroUsuarioInputRequest(
                "Nome Teste",
                "email@teste.com",
                "senha123"
        );

        // Ação
        Usuario resultado = mapper.toDomainFromCadastroUsuarioInputRequest(request);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(request.nome(), resultado.getNome(), "Nomes devem ser iguais");
        assertEquals(request.email(), resultado.getEmail(), "Emails devem ser iguais");
        assertEquals(request.senha(), resultado.getSenha(), "Senhas devem ser iguais");
        assertEquals(StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL, resultado.getStatusConta(), "Status da conta deve ser igual");
    }

    @Test
    @DisplayName("Deve mapear Usuario para CadastroUsuarioInputResponse")
    void deveMapearUsuarioParaCadastroUsuarioInputResponse() {

        // Dados de entrada
        Usuario usuario = new Usuario(
                UUID.randomUUID(),
                LocalDateTime.now(),
                "Nome Teste",
                "email@teste.com",
                "senha123",
                StatusContaEnum.ATIVA,
                null,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        // Ação
        CadastroUsuarioInputResponse resultado = mapper.toCadastroUsuarioInputResponseFromDomain(usuario);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(usuario.getId(), resultado.id(), "IDs devem ser iguais");
        assertEquals(usuario.getNome(), resultado.nome(), "Nomes devem ser iguais");
        assertEquals(usuario.getEmail(), resultado.email(), "Emails devem ser iguais");
        assertEquals(usuario.getStatusConta(), resultado.statusConta(), "Status da conta deve ser igual");
    }
}