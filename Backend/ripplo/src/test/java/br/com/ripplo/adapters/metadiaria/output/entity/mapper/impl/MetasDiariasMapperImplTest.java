package br.com.ripplo.adapters.metadiaria.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.adapters.metadiaria.output.entity.MetaDiariaEntity;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@DisplayName("Mapper: MetasDiariasMapperImpl")
class MetasDiariasMapperImplTest {

    private MetasDiariasMapperImpl mapper;
    private RegistroConsumoMapper registroConsumoMapper;

    @BeforeEach
    void setUp() {
        registroConsumoMapper = mock(RegistroConsumoMapper.class);
        mapper = new MetasDiariasMapperImpl(registroConsumoMapper);
    }

    @Test
    @DisplayName("Deve mapear uma lista de MetaDiaria para MetaDiariaEntity")
    void deveMapearListaDeMetaDiariaParaMetaDiariaEntity() {

        // Dados de entrada
        List<MetaDiaria> metasDiarias = List.of(
                new MetaDiaria(UUID.randomUUID(), LocalDate.now(), 2000.0, 1500.0, new ArrayList<>()),
                new MetaDiaria(UUID.randomUUID(), LocalDate.now(), 2500.0, 1800.0, new ArrayList<>())
        );

        when(registroConsumoMapper.toEntityFromDomainList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        List<MetaDiariaEntity> resultado = mapper.toEntityListFromDomainList(metasDiarias);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(metasDiarias.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        verify(registroConsumoMapper, times(metasDiarias.size())).toEntityFromDomainList(anyList());
    }

    @Test
    @DisplayName("Deve retornar lista vazia ao mapear lista nula de MetaDiaria para MetaDiariaEntity")
    void deveRetornarListaVaziaAoMapearListaNulaDeMetaDiariaParaMetaDiariaEntity() {

        List<MetaDiariaEntity> resultado = mapper.toEntityListFromDomainList(null);
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertTrue(resultado.isEmpty(), "Resultado deve ser uma lista vazia");
    }

    @Test
    @DisplayName("Deve mapear uma MetaDiaria para MetaDiariaEntity")
    void deveMapearMetaDiariaParaMetaDiariaEntity() {

        // Dados de entrada
        MetaDiaria metaDiaria = new MetaDiaria(UUID.randomUUID(), LocalDate.now(), 2000.0, 1500.0, new ArrayList<>());

        when(registroConsumoMapper.toEntityFromDomainList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        MetaDiariaEntity resultado = mapper.toEntityFromDomain(metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(metaDiaria.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(metaDiaria.getData(), resultado.getData(), "Datas devem ser iguais");
        assertEquals(metaDiaria.getQuantidadeAlvo(), resultado.getQuantidadeAlvo(), "Quantidade alvo deve ser igual");
        assertEquals(metaDiaria.getQuantidadeAtual(), resultado.getQuantidadeAtual(), "Quantidade atual deve ser igual");
        verify(registroConsumoMapper).toEntityFromDomainList(anyList());
    }

    @Test
    @DisplayName("Deve retornar null ao mapear MetaDiaria nula para MetaDiariaEntity")
    void deveRetornarNullAoMapearMetaDiariaNulaParaMetaDiariaEntity() {

        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma lista de MetaDiariaEntity para MetaDiaria")
    void deveMapearListaDeMetaDiariaEntityParaMetaDiaria() {

        // Dados de entrada
        List<MetaDiariaEntity> metasDiarias = List.of(
                new MetaDiariaEntity(UUID.randomUUID(), LocalDate.now(), 2000.0, 1500.0, new ArrayList<>()),
                new MetaDiariaEntity(UUID.randomUUID(), LocalDate.now(), 2500.0, 1800.0, new ArrayList<>())
        );

        when(registroConsumoMapper.toDomainListFromEntityList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        List<MetaDiaria> resultado = mapper.toDomainListFromEntityList(metasDiarias);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(metasDiarias.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        verify(registroConsumoMapper, times(metasDiarias.size())).toDomainListFromEntityList(anyList());
    }

    @Test
    @DisplayName("Deve retornar lista vazia ao mapear lista nula de MetaDiariaEntity para MetaDiaria")
    void deveRetornarListaVaziaAoMapearListaNulaDeMetaDiariaEntityParaMetaDiaria() {

        List<MetaDiaria> resultado = mapper.toDomainListFromEntityList(null);
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertTrue(resultado.isEmpty(), "Resultado deve ser uma lista vazia");
    }

    @Test
    @DisplayName("Deve mapear uma MetaDiariaEntity para MetaDiaria")
    void deveMapearMetaDiariaEntityParaMetaDiaria() {

        // Dados de entrada
        MetaDiariaEntity metaDiariaEntity = new MetaDiariaEntity(UUID.randomUUID(), LocalDate.now(), 2000.0, 1500.0, new ArrayList<>());

        when(registroConsumoMapper.toDomainListFromEntityList(anyList())).thenReturn(new ArrayList<>());

        // Ação
        MetaDiaria resultado = mapper.toDomainFromEntity(metaDiariaEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(metaDiariaEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(metaDiariaEntity.getData(), resultado.getData(), "Datas devem ser iguais");
        assertEquals(metaDiariaEntity.getQuantidadeAlvo(), resultado.getQuantidadeAlvo(), "Quantidade alvo deve ser igual");
        assertEquals(metaDiariaEntity.getQuantidadeAtual(), resultado.getQuantidadeAtual(), "Quantidade atual deve ser igual");
        verify(registroConsumoMapper).toDomainListFromEntityList(anyList());
    }

    @Test
    @DisplayName("Deve retornar null ao mapear MetaDiariaEntity nula para MetaDiaria")
    void deveRetornarNullAoMapearMetaDiariaEntityNulaParaMetaDiaria() {

        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}