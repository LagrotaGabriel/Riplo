package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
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

    @Test
    @DisplayName("Deve mapear RegistroConsumoInputRequest para RegistroConsumo")
    void deveMapearRegistroConsumoInputRequestParaRegistroConsumo() {

        // Dados de entrada
        RegistroConsumoInputRequest inputRequest = new RegistroConsumoInputRequest(500.0);

        // Ação
        RegistroConsumo resultado = mapper.toDomainFromRegistroConsumoInputRequest(inputRequest);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertNull(resultado.getId(), "ID deve ser nulo");
        assertNotNull(resultado.getDataHoraCadastro(), "Data de cadastro não deve ser nula");
        assertEquals(inputRequest.quantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear RegistroConsumoInputRequest nulo para RegistroConsumo")
    void deveRetornarNullAoMapearRegistroConsumoInputRequestNuloParaRegistroConsumo() {

        // Ação
        RegistroConsumo resultado = mapper.toDomainFromRegistroConsumoInputRequest(null);

        // Verificações
        assertNull(resultado, "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear RegistroConsumo e MetaDiaria para RegistroConsumoInputResponse")
    void deveMapearRegistroConsumoEMetaDiariaParaRegistroConsumoInputResponse() {

        // Dados de entrada
        RegistroConsumo registroConsumo = new RegistroConsumo(UUID.randomUUID(), null, 300.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 700.0, new ArrayList<>());

        // Ação
        RegistroConsumoInputResponse resultado = mapper.toRegistroConsumoInputResponseFromDomain(registroConsumo, metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(300.0, resultado.quantidadeConsumidaAgora(), "Quantidade consumida agora deve ser igual ao esperado");
        assertEquals(700.0, resultado.quantidadeConsumidaNoDia(), "Quantidade consumida no dia deve ser igual ao esperado");
        assertEquals(300.0, resultado.quantidadeRestante(), "Quantidade restante deve ser igual ao esperado");
        assertEquals(70.0, resultado.porcentagemConsumida(), "Porcentagem consumida deve ser igual ao esperado");
        assertFalse(resultado.atingiuMetaDiaria(), "Meta diária não deve ter sido atingida");
    }

    @Test
    @DisplayName("Deve retornar valores corretos quando meta diária for atingida")
    void deveRetornarValoresCorretosQuandoMetaDiariaForAtingida() {

        // Dados de entrada
        RegistroConsumo registroConsumo = new RegistroConsumo(UUID.randomUUID(), null, 500.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 1000.0, new ArrayList<>());

        // Ação
        RegistroConsumoInputResponse resultado = mapper.toRegistroConsumoInputResponseFromDomain(registroConsumo, metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(500.0, resultado.quantidadeConsumidaAgora(), "Quantidade consumida agora deve ser igual ao esperado");
        assertEquals(1000.0, resultado.quantidadeConsumidaNoDia(), "Quantidade consumida no dia deve ser igual ao esperado");
        assertEquals(0.0, resultado.quantidadeRestante(), "Quantidade restante deve ser igual a zero");
        assertEquals(100.0, resultado.porcentagemConsumida(), "Porcentagem consumida deve ser igual a 100%");
        assertTrue(resultado.atingiuMetaDiaria(), "Meta diária deve ter sido atingida");
    }

    @Test
    @DisplayName("Deve retornar valores corretos quando quantidade atual exceder a meta")
    void deveRetornarValoresCorretosQuandoQuantidadeAtualExcederMeta() {

        // Dados de entrada
        RegistroConsumo registroConsumo = new RegistroConsumo(UUID.randomUUID(), null, 200.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 1200.0, new ArrayList<>());

        // Ação
        RegistroConsumoInputResponse resultado = mapper.toRegistroConsumoInputResponseFromDomain(registroConsumo, metaDiaria);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(200.0, resultado.quantidadeConsumidaAgora(), "Quantidade consumida agora deve ser igual ao esperado");
        assertEquals(1200.0, resultado.quantidadeConsumidaNoDia(), "Quantidade consumida no dia deve ser igual ao esperado");
        assertEquals(0.0, resultado.quantidadeRestante(), "Quantidade restante deve ser igual a zero");
        assertEquals(100.0, resultado.porcentagemConsumida(), "Porcentagem consumida deve ser igual a 100%");
        assertTrue(resultado.atingiuMetaDiaria(), "Meta diária deve ter sido atingida");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear MetaDiaria nula")
    void deveRetornarNullAoMapearMetaDiariaNula() {

        // Dados de entrada
        RegistroConsumo registroConsumo = new RegistroConsumo(UUID.randomUUID(), null, 300.0);

        // Ação
        RegistroConsumoInputResponse resultado = mapper.toRegistroConsumoInputResponseFromDomain(registroConsumo, null);

        // Verificações
        assertNull(resultado, "Resultado deve ser nulo");
    }
}