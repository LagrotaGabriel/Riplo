package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.adapters.usuario.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.CodigoAtivacaoMapper;
import br.com.ripplo.domain.usuario.models.AtivacaoCadastro;
import br.com.ripplo.domain.usuario.models.CodigoAtivacao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Mapper: AtivacaoCadastroMapperImpl")
class AtivacaoCadastroMapperImplTest {

    private AtivacaoCadastroMapperImpl mapper;
    private CodigoAtivacaoMapper codigoAtivacaoMapper;

    @BeforeEach
    void setUp() {
        codigoAtivacaoMapper = mock(CodigoAtivacaoMapper.class);
        mapper = new AtivacaoCadastroMapperImpl(codigoAtivacaoMapper);
    }

    @Test
    @DisplayName("Deve mapear AtivacaoCadastro para AtivacaoCadastroEntity")
    void deveMapearAtivacaoCadastroParaAtivacaoCadastroEntity() {
        // Dados de entrada
        List<CodigoAtivacao> codigosAtivacao = List.of(
                new CodigoAtivacao(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234)
        );
        AtivacaoCadastro ativacaoCadastro = new AtivacaoCadastro(
                UUID.randomUUID(),
                LocalDateTime.now(),
                true,
                codigosAtivacao
        );

        when(codigoAtivacaoMapper.toEntityListFromDomainList(codigosAtivacao))
                .thenReturn(List.of(new CodigoAtivacaoEntity(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234)));

        // Ação
        AtivacaoCadastroEntity resultado = mapper.toEntityFromDomain(ativacaoCadastro);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(ativacaoCadastro.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(ativacaoCadastro.getDataHoraAtivacao(), resultado.getDataHoraAtivacao(), "Datas devem ser iguais");
        assertEquals(ativacaoCadastro.getAtivado(), resultado.getIsAtivado(), "Status de ativação deve ser igual");
        verify(codigoAtivacaoMapper).toEntityListFromDomainList(codigosAtivacao);
    }

    @Test
    @DisplayName("Deve retornar null ao mapear AtivacaoCadastro nulo para AtivacaoCadastroEntity")
    void deveRetornarNullAoMapearAtivacaoCadastroNuloParaAtivacaoCadastroEntity() {
        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear AtivacaoCadastroEntity para AtivacaoCadastro")
    void deveMapearAtivacaoCadastroEntityParaAtivacaoCadastro() {
        // Dados de entrada
        List<CodigoAtivacaoEntity> codigosAtivacaoEntity = List.of(
                new CodigoAtivacaoEntity(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234)
        );
        AtivacaoCadastroEntity ativacaoCadastroEntity = new AtivacaoCadastroEntity(
                UUID.randomUUID(),
                LocalDateTime.now(),
                true,
                codigosAtivacaoEntity
        );

        when(codigoAtivacaoMapper.toDomainListFromEntityList(codigosAtivacaoEntity))
                .thenReturn(List.of(new CodigoAtivacao(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234)));

        // Ação
        AtivacaoCadastro resultado = mapper.toDomainFromEntity(ativacaoCadastroEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(ativacaoCadastroEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(ativacaoCadastroEntity.getDataHoraAtivacao(), resultado.getDataHoraAtivacao(), "Datas devem ser iguais");
        assertEquals(ativacaoCadastroEntity.getIsAtivado(), resultado.getAtivado(), "Status de ativação deve ser igual");
        verify(codigoAtivacaoMapper).toDomainListFromEntityList(codigosAtivacaoEntity);
    }

    @Test
    @DisplayName("Deve retornar null ao mapear AtivacaoCadastroEntity nulo para AtivacaoCadastro")
    void deveRetornarNullAoMapearAtivacaoCadastroEntityNuloParaAtivacaoCadastro() {
        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}