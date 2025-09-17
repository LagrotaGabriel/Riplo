package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mapper: RegistroConsumoMapperImpl")
class RegistroConsumoMapperImplTest {

    private final RegistroConsumoMapperImpl mapper = new RegistroConsumoMapperImpl();

    @Test
    @DisplayName("Deve mapear uma lista de RegistroConsumo para RegistroConsumoEntity")
    void deveMapearListaDeRegistroConsumoParaRegistroConsumoEntity() {

        // Dados de entrada
        List<RegistroConsumo> registros = List.of(
                new RegistroConsumo(UUID.randomUUID(), LocalDateTime.now(), 500.0),
                new RegistroConsumo(UUID.randomUUID(), LocalDateTime.now(), 300.0)
        );

        // Ação
        List<RegistroConsumoEntity> resultado = mapper.toEntityFromDomainList(registros);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registros.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < registros.size(); i++) {
            assertEquals(registros.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(registros.get(i).getDataHoraCadastro(), resultado.get(i).getDataHoraCadastro(), "Datas devem ser iguais");
            assertEquals(registros.get(i).getQuantidadeConsumida(), resultado.get(i).getQuantidadeConsumida(), "Quantidades devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de RegistroConsumo para RegistroConsumoEntity")
    void deveRetornarNullAoMapearListaNulaDeRegistroConsumoParaRegistroConsumoEntity() {

        assertNull(mapper.toEntityFromDomainList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear um RegistroConsumo para RegistroConsumoEntity")
    void deveMapearRegistroConsumoParaRegistroConsumoEntity() {

        // Dados de entrada
        RegistroConsumo registro = new RegistroConsumo(UUID.randomUUID(), LocalDateTime.now(), 750.0);

        // Ação
        RegistroConsumoEntity resultado = mapper.toEntityFromDomain(registro);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registro.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(registro.getDataHoraCadastro(), resultado.getDataHoraCadastro(), "Datas devem ser iguais");
        assertEquals(registro.getQuantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidades devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear RegistroConsumo nulo para RegistroConsumoEntity")
    void deveRetornarNullAoMapearRegistroConsumoNuloParaRegistroConsumoEntity() {

        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma lista de RegistroConsumoEntity para RegistroConsumo")
    void deveMapearListaDeRegistroConsumoEntityParaRegistroConsumo() {

        // Dados de entrada
        List<RegistroConsumoEntity> registros = List.of(
                new RegistroConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 200.0),
                new RegistroConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 100.0)
        );

        // Ação
        List<RegistroConsumo> resultado = mapper.toDomainListFromEntityList(registros);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registros.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < registros.size(); i++) {
            assertEquals(registros.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(registros.get(i).getDataHoraCadastro(), resultado.get(i).getDataHoraCadastro(), "Datas devem ser iguais");
            assertEquals(registros.get(i).getQuantidadeConsumida(), resultado.get(i).getQuantidadeConsumida(), "Quantidades devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de RegistroConsumoEntity para RegistroConsumo")
    void deveRetornarNullAoMapearListaNulaDeRegistroConsumoEntityParaRegistroConsumo() {

        assertNull(mapper.toDomainListFromEntityList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear um RegistroConsumoEntity para RegistroConsumo")
    void deveMapearRegistroConsumoEntityParaRegistroConsumo() {

        // Dados de entrada
        RegistroConsumoEntity registroEntity = new RegistroConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 600.0);

        // Ação
        RegistroConsumo resultado = mapper.toDomainFromEntity(registroEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registroEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(registroEntity.getDataHoraCadastro(), resultado.getDataHoraCadastro(), "Datas devem ser iguais");
        assertEquals(registroEntity.getQuantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidades devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear RegistroConsumoEntity nulo para RegistroConsumo")
    void deveRetornarNullAoMapearRegistroConsumoEntityNuloParaRegistroConsumo() {
        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}