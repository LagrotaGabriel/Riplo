package br.com.ripplo.adapters.usuario.output.entity.mapper.impl;

import br.com.ripplo.adapters.usuario.output.entity.PreferenciasUsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Mapper: PreferenciasUsuarioMapperImpl")
class PreferenciasUsuarioMapperImplTest {

    private PreferenciasUsuarioMapperImpl mapper;

    @BeforeEach
    void setUp() {
        mapper = new PreferenciasUsuarioMapperImpl();
    }

    @Test
    @DisplayName("Deve mapear PreferenciasUsuario para PreferenciasUsuarioEntity")
    void deveMapearPreferenciasUsuarioParaPreferenciasUsuarioEntity() {

        // Dados de entrada
        PreferenciasUsuario preferencias = new PreferenciasUsuario(
                UUID.randomUUID(),
                "06:00",
                "22:00",
                70.5,
                25,
                2000.0,
                SexoEnum.MASCULINO,
                AtividadeFisicaEnum.INTENSO,
                UnidadeMedidaLiquidoEnum.ML
        );

        // Ação
        PreferenciasUsuarioEntity resultado = mapper.toEntityFromDomain(preferencias);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(preferencias.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(preferencias.getHoraInicioDia(), resultado.getHoraInicioDia(), "Hora de início deve ser igual");
        assertEquals(preferencias.getHoraTerminoDia(), resultado.getHoraTerminoDia(), "Hora de término deve ser igual");
        assertEquals(preferencias.getPeso(), resultado.getPeso(), "Peso deve ser igual");
        assertEquals(preferencias.getIdade(), resultado.getIdade(), "Idade deve ser igual");
        assertEquals(preferencias.getMetaDiariaSugerida(), resultado.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual");
        assertEquals(preferencias.getSexo(), resultado.getSexo(), "Sexo deve ser igual");
        assertEquals(preferencias.getAtividadeFisica(), resultado.getAtividadeFisica(), "Atividade física deve ser igual");
        assertEquals(preferencias.getUnidadeMedidaLiquido(), resultado.getUnidadeMedidaLiquido(), "Unidade de medida deve ser igual");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear PreferenciasUsuario nulo para PreferenciasUsuarioEntity")
    void deveRetornarNullAoMapearPreferenciasUsuarioNuloParaPreferenciasUsuarioEntity() {

        assertNull(mapper.toEntityFromDomain(null), "Resultado deve ser nulo");
    }

    @Test
    @DisplayName("Deve mapear PreferenciasUsuarioEntity para PreferenciasUsuario")
    void deveMapearPreferenciasUsuarioEntityParaPreferenciasUsuario() {

        // Dados de entrada
        PreferenciasUsuarioEntity preferenciasEntity = new PreferenciasUsuarioEntity(
                UUID.randomUUID(),
                "06:00",
                "22:00",
                70.5,
                25,
                2000.0,
                SexoEnum.MASCULINO,
                AtividadeFisicaEnum.INTENSO,
                UnidadeMedidaLiquidoEnum.ML
        );

        // Ação
        PreferenciasUsuario resultado = mapper.toDomainFromEntity(preferenciasEntity);

        // Verificações
        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(preferenciasEntity.getId(), resultado.getId(), "IDs devem ser iguais");
        assertEquals(preferenciasEntity.getHoraInicioDia(), resultado.getHoraInicioDia(), "Hora de início deve ser igual");
        assertEquals(preferenciasEntity.getHoraTerminoDia(), resultado.getHoraTerminoDia(), "Hora de término deve ser igual");
        assertEquals(preferenciasEntity.getPeso(), resultado.getPeso(), "Peso deve ser igual");
        assertEquals(preferenciasEntity.getIdade(), resultado.getIdade(), "Idade deve ser igual");
        assertEquals(preferenciasEntity.getMetaDiariaSugerida(), resultado.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual");
        assertEquals(preferenciasEntity.getSexo(), resultado.getSexo(), "Sexo deve ser igual");
        assertEquals(preferenciasEntity.getAtividadeFisica(), resultado.getAtividadeFisica(), "Atividade física deve ser igual");
        assertEquals(preferenciasEntity.getUnidadeMedidaLiquido(), resultado.getUnidadeMedidaLiquido(), "Unidade de medida deve ser igual");
    }

    @Test
    @DisplayName("Deve retornar null ao mapear PreferenciasUsuarioEntity nulo para PreferenciasUsuario")
    void deveRetornarNullAoMapearPreferenciasUsuarioEntityNuloParaPreferenciasUsuario() {

        assertNull(mapper.toDomainFromEntity(null), "Resultado deve ser nulo");
    }
}