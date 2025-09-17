package br.com.ripplo.adapters.conquista.output.entity.mapper;

import br.com.ripplo.adapters.conquista.output.entity.ConquistaEntity;
import br.com.ripplo.adapters.conquista.output.entity.enums.TipoConquistaEnum;
import br.com.ripplo.adapters.conquista.output.entity.mapper.impl.ConquistaMapperImpl;
import br.com.ripplo.domain.conquista.models.Conquista;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mapper: ConquistaMapperImpl")
class ConquistaMapperImplTest {

    private final ConquistaMapperImpl mapper = new ConquistaMapperImpl();

    @Test
    @DisplayName("Deve mapear uma lista de Conquista para ConquistaEntity")
    void deveMapearListaDeConquistaParaConquistaEntity() {
        // Dados de entrada
        List<Conquista> conquistas = List.of(
                new Conquista(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.PRIMEIRO_GOLE),
                new Conquista(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.TORRE_DE_FORCA)
        );

        // Ação
        List<ConquistaEntity> resultado = mapper.toEntityListFromDomainList(conquistas);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(conquistas.size(), resultado.size(), "Tamanhos das listas devem ser iguais");

        for (int i = 0; i < conquistas.size(); i++) {
            assertEquals(conquistas.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(conquistas.get(i).getDataHoraObtencao(), resultado.get(i).getDataHoraObtencao(), "Datas devem ser iguais");
            assertEquals(conquistas.get(i).getTipoConquista(), resultado.get(i).getTipoConquista(), "Tipos de conquista devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de Conquista para ConquistaEntity")
    void deveRetornarNullAoMapearListaNulaDeConquistaParaConquistaEntity() {

        assertNull(mapper.toEntityListFromDomainList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma Conquista para ConquistaEntity")
    void deveMapearConquistaParaConquistaEntity() {

        // Dados de entrada
        Conquista conquista = new Conquista(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.NOVATO);

        // Ação
        ConquistaEntity resultado = mapper.toEntityFromDomain(conquista);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(conquista.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(conquista.getDataHoraObtencao(), resultado.getDataHoraObtencao(), "Datas devem ser iguais");
        assertEquals(conquista.getTipoConquista(), resultado.getTipoConquista(), "Tipos de conquista devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear Conquista nula para ConquistaEntity")
    void deveRetornarNullAoMapearConquistaNulaParaConquistaEntity() {

        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma lista de ConquistaEntity para Conquista")
    void deveMapearListaDeConquistaEntityParaConquista() {

        // Dados de entrada
        List<ConquistaEntity> conquistas = List.of(
                new ConquistaEntity(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.PRIMEIRO_GOLE),
                new ConquistaEntity(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.FLEXIONANDO_OS_MUSCULOS)
        );

        // Ação
        List<Conquista> resultado = mapper.toDomainListFromEntityList(conquistas);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(conquistas.size(), resultado.size(), "Tamanhos das listas devem ser iguais");

        for (int i = 0; i < conquistas.size(); i++) {
            assertEquals(conquistas.get(i).getId(), resultado.get(i).getId(), "IDs devem ser iguais");
            assertEquals(conquistas.get(i).getDataHoraObtencao(), resultado.get(i).getDataHoraObtencao(), "Datas devem ser iguais");
            assertEquals(conquistas.get(i).getTipoConquista(), resultado.get(i).getTipoConquista(), "Tipos de conquista devem ser iguais");
        }
    }

    @Test
    @DisplayName("Deve retornar null ao mapear lista nula de ConquistaEntity para Conquista")
    void deveRetornarNullAoMapearListaNulaDeConquistaEntityParaConquista() {

        assertNull(mapper.toDomainListFromEntityList(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear uma ConquistaEntity para Conquista")
    void deveMapearConquistaEntityParaConquista() {

        // Dados de entrada
        ConquistaEntity conquistaEntity = new ConquistaEntity(UUID.randomUUID(), LocalDateTime.now(), TipoConquistaEnum.PRIMEIRO_GOLE);

        // Ação
        Conquista resultado = mapper.toDomainFromEntity(conquistaEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(conquistaEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(conquistaEntity.getDataHoraObtencao(), resultado.getDataHoraObtencao(), "Datas devem ser iguais");
        assertEquals(conquistaEntity.getTipoConquista(), resultado.getTipoConquista(), "Tipos de conquista devem ser iguais");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear ConquistaEntity nula para Conquista")
    void deveRetornarNullAoMapearConquistaEntityNulaParaConquista() {
        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}