package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.consumo.models.mock.ConsumoMock;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mapper: ConsumoMapperImpl")
class ConsumoMapperImplTest {

    private final ConsumoMapperImpl mapper = new ConsumoMapperImpl();

    @Test
    @DisplayName("Deve mapear uma lista de Consumo para ConsumoEntity")
    void deveMapearListaDeConsumoParaConsumoEntity() {

        // Dados de entrada
        List<Consumo> consumos = List.of(
                new Consumo(UUID.randomUUID(), LocalDateTime.now(), 500.0),
                new Consumo(UUID.randomUUID(), LocalDateTime.now(), 300.0)
        );

        // Ação
        List<ConsumoEntity> resultado = mapper.toEntityFromDomainList(consumos);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(consumos.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < consumos.size(); i++) {
            assertEquals(consumos.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(consumos.get(i).getDataHoraCadastro(), resultado.get(i).getDataHoraCadastro(), "Datas devem ser iguais");
            assertEquals(consumos.get(i).getQuantidadeConsumida(), resultado.get(i).getQuantidadeConsumida(), "Quantidades devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de Consumo para ConsumoEntity")
    void deveRetornarNullAoMapearListaNulaDeConsumoParaConsumoEntity() {

        assertNull(mapper.toEntityFromDomainList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear um Consumo para ConsumoEntity")
    void deveMapearConsumoParaConsumoEntity() {

        // Dados de entrada
        Consumo registro = new Consumo(UUID.randomUUID(), LocalDateTime.now(), 750.0);

        // Ação
        ConsumoEntity resultado = mapper.toEntityFromDomain(registro);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registro.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(registro.getDataHoraCadastro(), resultado.getDataHoraCadastro(), "Datas devem ser iguais");
        assertEquals(registro.getQuantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidades devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear Consumo nulo para ConsumoEntity")
    void deveRetornarNullAoMapearConsumoNuloParaConsumoEntity() {

        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma lista de ConsumoEntity para Consumo")
    void deveMapearListaDeConsumoEntityParaConsumo() {

        // Dados de entrada
        List<ConsumoEntity> consumos = List.of(
                new ConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 200.0),
                new ConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 100.0)
        );

        // Ação
        List<Consumo> resultado = mapper.toDomainListFromEntityList(consumos);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(consumos.size(), resultado.size(), "Tamanhos das listas devem ser iguais");
        for (int i = 0; i < consumos.size(); i++) {
            assertEquals(consumos.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(consumos.get(i).getDataHoraCadastro(), resultado.get(i).getDataHoraCadastro(), "Datas devem ser iguais");
            assertEquals(consumos.get(i).getQuantidadeConsumida(), resultado.get(i).getQuantidadeConsumida(), "Quantidades devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de ConsumoEntity para Consumo")
    void deveRetornarNullAoMapearListaNulaDeConsumoEntityParaConsumo() {

        assertNull(mapper.toDomainListFromEntityList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear um ConsumoEntity para Consumo")
    void deveMapearConsumoEntityParaConsumo() {

        // Dados de entrada
        ConsumoEntity registroEntity = new ConsumoEntity(UUID.randomUUID(), LocalDateTime.now(), 600.0);

        // Ação
        Consumo resultado = mapper.toDomainFromEntity(registroEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(registroEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(registroEntity.getDataHoraCadastro(), resultado.getDataHoraCadastro(), "Datas devem ser iguais");
        assertEquals(registroEntity.getQuantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidades devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear ConsumoEntity nulo para Consumo")
    void deveRetornarNullAoMapearConsumoEntityNuloParaConsumo() {
        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear ConsumoInputRequest para Consumo")
    void deveMapearConsumoInputRequestParaConsumo() {

        // Dados de entrada
        RegistrarConsumoInputRequest inputRequest = new RegistrarConsumoInputRequest(500.0);

        // Ação
        Consumo resultado = mapper.toDomainFromRegistrarConsumoInputRequest(inputRequest);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertNull(resultado.getId(), "ID deve ser nulo");
        assertNotNull(resultado.getDataHoraCadastro(), "Data de cadastro não deve ser nula");
        assertEquals(inputRequest.quantidadeConsumida(), resultado.getQuantidadeConsumida(), "Quantidade consumida deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear RegistrarConsumoInputRequest nulo para Consumo")
    void deveRetornarNullAoMapearRegistrarConsumoInputRequestNuloParaConsumo() {

        // Ação
        Consumo resultado = mapper.toDomainFromRegistrarConsumoInputRequest(null);

        // Verificações
        assertNull(resultado, "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear Consumo e MetaDiaria para RegistrarConsumoInputResponse")
    void deveMapearConsumoEMetaDiariaParaRegistrarConsumoInputResponse() {

        // Dados de entrada
        Consumo consumo = new Consumo(UUID.randomUUID(), null, 300.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 700.0, new ArrayList<>());

        // Ação
        RegistrarConsumoInputResponse resultado = mapper.toRegistrarConsumoInputResponseFromDomain(consumo, metaDiaria);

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
        Consumo consumo = new Consumo(UUID.randomUUID(), null, 500.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 1000.0, new ArrayList<>());

        // Ação
        RegistrarConsumoInputResponse resultado = mapper.toRegistrarConsumoInputResponseFromDomain(consumo, metaDiaria);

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
        Consumo consumo = new Consumo(UUID.randomUUID(), null, 200.0);
        MetaDiaria metaDiaria = new MetaDiaria(UUID.fromString("123e4567-e89b-12d3-a456-426614174000"), LocalDate.now(), 1000.0, 1200.0, new ArrayList<>());

        // Ação
        RegistrarConsumoInputResponse resultado = mapper.toRegistrarConsumoInputResponseFromDomain(consumo, metaDiaria);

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
        Consumo consumo = new Consumo(UUID.randomUUID(), null, 300.0);

        // Ação
        RegistrarConsumoInputResponse resultado = mapper.toRegistrarConsumoInputResponseFromDomain(consumo, null);

        // Verificações
        assertNull(resultado, "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve testar conversão para HistoricoResponse a partir do domínio com sucesso")
    void deveTestarConversaoParaHistoricoResponseAPartirDoDominioComSucesso() {

        // Dados de entrada
        LocalDate dataAtual = LocalDate.now();

        Consumo consumoMock1 =
                ConsumoMock.builder()
                        .comDataCustomizada(LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0))
                        .build();

        Consumo consumoMock2 =
                ConsumoMock.builder()
                        .comDataCustomizada(LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0).plusDays(1L))
                        .build();

        Consumo consumoMock3 =
                ConsumoMock.builder()
                        .comDataCustomizada(LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0).plusDays(2L))
                        .build();

        Consumo consumoMock4 =
                ConsumoMock.builder()
                        .comDataCustomizada(LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0).plusDays(5L))
                        .build();

        List<Consumo> consumosMock = List.of(consumoMock3, consumoMock1, consumoMock4, consumoMock2);

        // Ação
        HistoricoConsumoInputResponse historicoConsumoInputResponse = mapper.toHistoricoConsumoInputResponseFromDomain(consumosMock);

        // Verificações
        assertNotNull(historicoConsumoInputResponse);
        assertNotNull(historicoConsumoInputResponse.consumos());
        assertEquals(4, historicoConsumoInputResponse.consumos().size());

        assertEquals(
                LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0).plusDays(2L).toString(),
                historicoConsumoInputResponse.consumos().get(0).dataHoraConsumo()
        );

        assertEquals(
                LocalDateTime.of(dataAtual.getYear(), dataAtual.getMonth(), dataAtual.getDayOfMonth(), 0, 0).toString(),
                historicoConsumoInputResponse.consumos().get(1).dataHoraConsumo()
        );
    }

    @Test
    @DisplayName("Deve testar conversão para HistoricoResponse a partir do domínio com parâmetro nulo")
    void deveTestarConversaoParaHistoricoResponseAPartirDoDominioComParametroNulo() {

        // Dados de entrada
        HistoricoConsumoInputResponse historicoConsumoInputResponseEsperado =
                new HistoricoConsumoInputResponse(
                        0,
                        List.of()
                );

        // Ação
        HistoricoConsumoInputResponse historicoConsumoInputResponse = mapper.toHistoricoConsumoInputResponseFromDomain(null);

        // Verificações
        assertEquals(historicoConsumoInputResponseEsperado, historicoConsumoInputResponse);
    }
}