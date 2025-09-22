package br.com.ripplo.adapters.metadiaria.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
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

    @Test
    @DisplayName("Deve mapear MetaDiaria para MetaDiariaInputResponse com valores válidos")
    void deveMapearMetaDiariaParaMetaDiariaInputResponseComValoresValidos() {

        // Dados de entrada
        MetaDiaria metaDiaria = new MetaDiaria(UUID.randomUUID(), null, 1000.0, 700.0, null);

        // Ação
        MetaDiariaInputResponse resultado = mapper.toMetaDiariaInputResponseFromDomain(metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(1000.0, resultado.metaDoDia(), "Meta do dia deve ser igual ao esperado");
        assertEquals(700.0, resultado.quantidadeIngerida(), "Quantidade ingerida deve ser igual ao esperado");
        assertEquals(70.0, resultado.percentualAtingido(), "Percentual atingido deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear MetaDiaria nula para MetaDiariaInputResponse")
    void deveRetornarNullAoMapearMetaDiariaNulaParaMetaDiariaInputResponse() {

        // Ação
        MetaDiariaInputResponse resultado = mapper.toMetaDiariaInputResponseFromDomain(null);

        // Verificações
        assertNull(resultado, "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve calcular percentual atingido como 0 quando quantidade atual for 0")
    void deveCalcularPercentualAtingidoComoZeroQuandoQuantidadeAtualForZero() {

        // Dados de entrada
        MetaDiaria metaDiaria = new MetaDiaria(UUID.randomUUID(), null, 1000.0, 0.0, null);

        // Ação
        MetaDiariaInputResponse resultado = mapper.toMetaDiariaInputResponseFromDomain(metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(0.0, resultado.percentualAtingido(), "Percentual atingido deve ser igual a 0");
    }

    @Test
    @DisplayName("Deve calcular percentual atingido como 100 quando quantidade atual for igual à meta")
    void deveCalcularPercentualAtingidoComoCemQuandoQuantidadeAtualForIgualAMeta() {

        // Dados de entrada
        MetaDiaria metaDiaria = new MetaDiaria(UUID.randomUUID(), null, 1000.0, 1000.0, null);

        // Ação
        MetaDiariaInputResponse resultado = mapper.toMetaDiariaInputResponseFromDomain(metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(100.0, resultado.percentualAtingido(), "Percentual atingido deve ser igual a 100");
    }

    @Test
    @DisplayName("Deve calcular percentual atingido corretamente quando quantidade atual exceder a meta")
    void deveCalcularPercentualAtingidoCorretamenteQuandoQuantidadeAtualExcederMeta() {

        // Dados de entrada
        MetaDiaria metaDiaria = new MetaDiaria(UUID.randomUUID(), null, 1000.0, 1200.0, null);

        // Ação
        MetaDiariaInputResponse resultado = mapper.toMetaDiariaInputResponseFromDomain(metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(120.0, resultado.percentualAtingido(), "Percentual atingido deve ser igual a 120");
    }
}