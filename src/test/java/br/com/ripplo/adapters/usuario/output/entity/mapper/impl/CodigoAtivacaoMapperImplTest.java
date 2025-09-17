package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.CodigoAtivacaoEntity;
import br.com.ripplo.domain.usuario.models.CodigoAtivacao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mapper: CodigoAtivacaoMapperImpl")
class CodigoAtivacaoMapperImplTest {

    private CodigoAtivacaoMapperImpl mapper;

    @BeforeEach
    void setUp() {
        mapper = new CodigoAtivacaoMapperImpl();
    }

    @Test
    @DisplayName("Deve mapear uma lista de CodigoAtivacao para CodigoAtivacaoEntity")
    void deveMapearListaDeCodigoAtivacaoParaCodigoAtivacaoEntity() {
        // Dados de entrada
        List<CodigoAtivacao> codigosAtivacao = List.of(
                new CodigoAtivacao(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234),
                new CodigoAtivacao(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5678)
        );

        // Ação
        List<CodigoAtivacaoEntity> resultado = mapper.toEntityListFromDomainList(codigosAtivacao);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(codigosAtivacao.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < codigosAtivacao.size(); i++) {
            assertEquals(codigosAtivacao.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(codigosAtivacao.get(i).getCodigoAtivacao(), resultado.get(i).getCodigoAtivacao(), "Códigos de ativação devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar lista vazia ao mapear lista nula de CodigoAtivacao para CodigoAtivacaoEntity")
    void deveRetornarListaVaziaAoMapearListaNulaDeCodigoAtivacaoParaCodigoAtivacaoEntity() {
        List<CodigoAtivacaoEntity> resultado = mapper.toEntityListFromDomainList(null);
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertTrue(resultado.isEmpty(), "Resultado deve ser uma lista vazia");
    }

    @Test
    @DisplayName("Deve mapear um CodigoAtivacao para CodigoAtivacaoEntity")
    void deveMapearCodigoAtivacaoParaCodigoAtivacaoEntity() {
        // Dados de entrada
        CodigoAtivacao codigoAtivacao = new CodigoAtivacao(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234);

        // Ação
        CodigoAtivacaoEntity resultado = mapper.toEntityFromDomain(codigoAtivacao);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(codigoAtivacao.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(codigoAtivacao.getCodigoAtivacao(), resultado.getCodigoAtivacao(), "Códigos de ativação devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear CodigoAtivacao nulo para CodigoAtivacaoEntity")
    void deveRetornarNullAoMapearCodigoAtivacaoNuloParaCodigoAtivacaoEntity() {
        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma lista de CodigoAtivacaoEntity para CodigoAtivacao")
    void deveMapearListaDeCodigoAtivacaoEntityParaCodigoAtivacao() {
        // Dados de entrada
        List<CodigoAtivacaoEntity> codigosAtivacao = List.of(
                new CodigoAtivacaoEntity(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234),
                new CodigoAtivacaoEntity(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5678)
        );

        // Ação
        List<CodigoAtivacao> resultado = mapper.toDomainListFromEntityList(codigosAtivacao);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(codigosAtivacao.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < codigosAtivacao.size(); i++) {
            assertEquals(codigosAtivacao.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(codigosAtivacao.get(i).getCodigoAtivacao(), resultado.get(i).getCodigoAtivacao(), "Códigos de ativação devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar lista vazia ao mapear lista nula de CodigoAtivacaoEntity para CodigoAtivacao")
    void deveRetornarListaVaziaAoMapearListaNulaDeCodigoAtivacaoEntityParaCodigoAtivacao() {
        List<CodigoAtivacao> resultado = mapper.toDomainListFromEntityList(null);
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertTrue(resultado.isEmpty(), "Resultado deve ser uma lista vazia");
    }

    @Test
    @DisplayName("Deve mapear um CodigoAtivacaoEntity para CodigoAtivacao")
    void deveMapearCodigoAtivacaoEntityParaCodigoAtivacao() {
        // Dados de entrada
        CodigoAtivacaoEntity codigoAtivacaoEntity = new CodigoAtivacaoEntity(UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now().plusHours(1), 1234);

        // Ação
        CodigoAtivacao resultado = mapper.toDomainFromEntity(codigoAtivacaoEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(codigoAtivacaoEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(codigoAtivacaoEntity.getCodigoAtivacao(), resultado.getCodigoAtivacao(), "Códigos de ativação devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear CodigoAtivacaoEntity nulo para CodigoAtivacao")
    void deveRetornarNullAoMapearCodigoAtivacaoEntityNuloParaCodigoAtivacao() {
        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}