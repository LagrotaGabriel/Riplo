package br.com.ripplo.adapters.usuario.output.entity;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Entity: PreferenciasUsuarioEntity")
class PreferenciasUsuarioEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        String horaInicioDiaEsperada = "08:00";
        String horaTerminoDiaEsperada = "22:00";
        Double pesoEsperado = 70.0;
        Integer idadeEsperada = 25;
        Double metaDiariaSugeridaEsperada = 2450.0;
        SexoEnum sexoEsperado = SexoEnum.MASCULINO;
        AtividadeFisicaEnum atividadeFisicaEsperada = AtividadeFisicaEnum.MODERADO;
        UnidadeMedidaLiquidoEnum unidadeMedidaLiquidoEsperada = UnidadeMedidaLiquidoEnum.ML;

        // Ação
        PreferenciasUsuarioEntity preferenciasUsuarioEntity = new PreferenciasUsuarioEntity(
                idEsperado,
                horaInicioDiaEsperada,
                horaTerminoDiaEsperada,
                pesoEsperado,
                idadeEsperada,
                metaDiariaSugeridaEsperada,
                sexoEsperado,
                atividadeFisicaEsperada,
                unidadeMedidaLiquidoEsperada
        );

        // Verificações
        assertNotNull(preferenciasUsuarioEntity, "PreferenciasUsuarioEntity não deve ser nulo");
        assertEquals(idEsperado, preferenciasUsuarioEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(horaInicioDiaEsperada, preferenciasUsuarioEntity.getHoraInicioDia(), "Hora de início do dia deve ser igual ao esperado");
        assertEquals(horaTerminoDiaEsperada, preferenciasUsuarioEntity.getHoraTerminoDia(), "Hora de término do dia deve ser igual ao esperado");
        assertEquals(pesoEsperado, preferenciasUsuarioEntity.getPeso(), "Peso deve ser igual ao esperado");
        assertEquals(idadeEsperada, preferenciasUsuarioEntity.getIdade(), "Idade deve ser igual ao esperado");
        assertEquals(metaDiariaSugeridaEsperada, preferenciasUsuarioEntity.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual ao esperado");
        assertEquals(sexoEsperado, preferenciasUsuarioEntity.getSexo(), "Sexo deve ser igual ao esperado");
        assertEquals(atividadeFisicaEsperada, preferenciasUsuarioEntity.getAtividadeFisica(), "Atividade física deve ser igual ao esperado");
        assertEquals(unidadeMedidaLiquidoEsperada, preferenciasUsuarioEntity.getUnidadeMedidaLiquido(), "Unidade de medida de líquido deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        String horaInicioDiaEsperada = "07:00";
        String horaTerminoDiaEsperada = "23:00";
        Double pesoEsperado = 65.0;
        Integer idadeEsperada = 30;
        Double metaDiariaSugeridaEsperada = 2275.0;
        SexoEnum sexoEsperado = SexoEnum.FEMININO;
        AtividadeFisicaEnum atividadeFisicaEsperada = AtividadeFisicaEnum.LEVE;
        UnidadeMedidaLiquidoEnum unidadeMedidaLiquidoEsperada = UnidadeMedidaLiquidoEnum.ML;

        // Ação
        PreferenciasUsuarioEntity preferenciasUsuarioEntity = new PreferenciasUsuarioEntity();
        preferenciasUsuarioEntity.setId(idEsperado);
        preferenciasUsuarioEntity.setHoraInicioDia(horaInicioDiaEsperada);
        preferenciasUsuarioEntity.setHoraTerminoDia(horaTerminoDiaEsperada);
        preferenciasUsuarioEntity.setPeso(pesoEsperado);
        preferenciasUsuarioEntity.setIdade(idadeEsperada);
        preferenciasUsuarioEntity.setMetaDiariaSugerida(metaDiariaSugeridaEsperada);
        preferenciasUsuarioEntity.setSexo(sexoEsperado);
        preferenciasUsuarioEntity.setAtividadeFisica(atividadeFisicaEsperada);
        preferenciasUsuarioEntity.setUnidadeMedidaLiquido(unidadeMedidaLiquidoEsperada);

        // Verificações
        assertEquals(idEsperado, preferenciasUsuarioEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(horaInicioDiaEsperada, preferenciasUsuarioEntity.getHoraInicioDia(), "Hora de início do dia deve ser igual ao esperado");
        assertEquals(horaTerminoDiaEsperada, preferenciasUsuarioEntity.getHoraTerminoDia(), "Hora de término do dia deve ser igual ao esperado");
        assertEquals(pesoEsperado, preferenciasUsuarioEntity.getPeso(), "Peso deve ser igual ao esperado");
        assertEquals(idadeEsperada, preferenciasUsuarioEntity.getIdade(), "Idade deve ser igual ao esperado");
        assertEquals(metaDiariaSugeridaEsperada, preferenciasUsuarioEntity.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual ao esperado");
        assertEquals(sexoEsperado, preferenciasUsuarioEntity.getSexo(), "Sexo deve ser igual ao esperado");
        assertEquals(atividadeFisicaEsperada, preferenciasUsuarioEntity.getAtividadeFisica(), "Atividade física deve ser igual ao esperado");
        assertEquals(unidadeMedidaLiquidoEsperada, preferenciasUsuarioEntity.getUnidadeMedidaLiquido(), "Unidade de medida de líquido deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        String horaInicioDia = "06:00";
        String horaTerminoDia = "20:00";
        Double peso = 80.0;
        Integer idade = 40;
        Double metaDiariaSugerida = 2800.0;
        SexoEnum sexo = SexoEnum.MASCULINO;
        AtividadeFisicaEnum atividadeFisica = AtividadeFisicaEnum.INTENSO;
        UnidadeMedidaLiquidoEnum unidadeMedidaLiquido = UnidadeMedidaLiquidoEnum.ML;

        // Ação
        PreferenciasUsuarioEntity preferenciasUsuarioEntity = new PreferenciasUsuarioEntity(
                id,
                horaInicioDia,
                horaTerminoDia,
                peso,
                idade,
                metaDiariaSugerida,
                sexo,
                atividadeFisica,
                unidadeMedidaLiquido
        );

        String toStringEsperado = "PreferenciasUsuarioEntity(id=" + id +
                ", horaInicioDia=" + horaInicioDia +
                ", horaTerminoDia=" + horaTerminoDia +
                ", peso=" + peso +
                ", idade=" + idade +
                ", metaDiariaSugerida=" + metaDiariaSugerida +
                ", sexo=" + sexo +
                ", atividadeFisica=" + atividadeFisica +
                ", unidadeMedidaLiquido=" + unidadeMedidaLiquido + ")";

        // Verificação
        assertEquals(toStringEsperado, preferenciasUsuarioEntity.toString(), "toString deve ser igual ao esperado");
    }
}