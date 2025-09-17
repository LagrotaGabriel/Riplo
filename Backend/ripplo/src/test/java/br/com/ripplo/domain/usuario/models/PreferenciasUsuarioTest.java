package br.com.ripplo.domain.usuario.models;

import br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request.PrimeiroAcessoUsuarioInputRequest;
import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: PreferenciasUsuario")
class PreferenciasUsuarioTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        String horaInicioDiaEsperada = "08:00";
        String horaTerminoDiaEsperada = "22:00";
        Double pesoEsperado = 70.0;
        Integer idadeEsperada = 25;
        Double metaDiariaSugeridaEsperada = 2450.0;
        SexoEnum sexoEsperado = SexoEnum.MASCULINO;
        AtividadeFisicaEnum atividadeFisicaEsperada = AtividadeFisicaEnum.MODERADO;
        UnidadeMedidaLiquidoEnum unidadeMedidaLiquidoEsperada = UnidadeMedidaLiquidoEnum.ML;

        // Ação
        PreferenciasUsuario preferenciasUsuario = new PreferenciasUsuario(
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
        assertNotNull(preferenciasUsuario, "PreferenciasUsuario não deve ser nulo");
        assertEquals(idEsperado, preferenciasUsuario.getId(), "ID deve ser igual ao esperado");
        assertEquals(horaInicioDiaEsperada, preferenciasUsuario.getHoraInicioDia(), "Hora de início do dia deve ser igual ao esperado");
        assertEquals(horaTerminoDiaEsperada, preferenciasUsuario.getHoraTerminoDia(), "Hora de término do dia deve ser igual ao esperado");
        assertEquals(pesoEsperado, preferenciasUsuario.getPeso(), "Peso deve ser igual ao esperado");
        assertEquals(idadeEsperada, preferenciasUsuario.getIdade(), "Idade deve ser igual ao esperado");
        assertEquals(metaDiariaSugeridaEsperada, preferenciasUsuario.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual ao esperado");
        assertEquals(sexoEsperado, preferenciasUsuario.getSexo(), "Sexo deve ser igual ao esperado");
        assertEquals(atividadeFisicaEsperada, preferenciasUsuario.getAtividadeFisica(), "Atividade física deve ser igual ao esperado");
        assertEquals(unidadeMedidaLiquidoEsperada, preferenciasUsuario.getUnidadeMedidaLiquido(), "Unidade de medida de líquido deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar método popularObjeto")
    void deveTestarMetodoPopularObjeto() {

        // Dados de entrada
        var primeiroAcessoUsuarioInputRequest = new PrimeiroAcessoUsuarioInputRequest(
                SexoEnum.MASCULINO,
                78.0,
                27,
                AtividadeFisicaEnum.LEVE,
                "08:00",
                "22:00"
        );

        // Ação
        PreferenciasUsuario preferenciasUsuario = new PreferenciasUsuario();
        preferenciasUsuario.popularObjeto(primeiroAcessoUsuarioInputRequest);

        // Verificações
        assertNotNull(preferenciasUsuario, "PreferenciasUsuario não deve ser nulo");
        assertEquals("08:00", preferenciasUsuario.getHoraInicioDia(), "Hora de início do dia deve ser igual ao esperado");
        assertEquals("22:00", preferenciasUsuario.getHoraTerminoDia(), "Hora de término do dia deve ser igual ao esperado");
        assertEquals(78.0, preferenciasUsuario.getPeso(), "Peso deve ser igual ao esperado");
        assertEquals(27, preferenciasUsuario.getIdade(), "Idade deve ser igual ao esperado");
        assertEquals(3276.0, preferenciasUsuario.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual ao esperado");
        assertEquals(SexoEnum.MASCULINO, preferenciasUsuario.getSexo(), "Sexo deve ser igual ao esperado");
        assertEquals(AtividadeFisicaEnum.LEVE, preferenciasUsuario.getAtividadeFisica(), "Atividade física deve ser igual ao esperado");
        assertEquals(UnidadeMedidaLiquidoEnum.ML, preferenciasUsuario.getUnidadeMedidaLiquido(), "Unidade de medida de líquido deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar método calculaMetaDiariaSugerida")
    void deveTestarMetodoCalculaMetaDiariaSugerida() {

        // Dados de entrada
        PreferenciasUsuario preferenciasUsuario = new PreferenciasUsuario();
        preferenciasUsuario.popularObjeto(new PrimeiroAcessoUsuarioInputRequest(
                SexoEnum.FEMININO,
                60.0,
                35,
                AtividadeFisicaEnum.LEVE,
                "07:00",
                "21:00"
        ));

        // Ação
        preferenciasUsuario.calculaMetaDiariaSugerida();

        // Verificação
        assertEquals(2154.6, preferenciasUsuario.getMetaDiariaSugerida(), "Meta diária sugerida deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar método calculaMetaDiariaSugeridaComValoresNaoFornecidos")
    void deveTestarMetodoCalculaMetaDiariaSugeridaComValoresNaoFornecidos() {

        // Dados de entrada
        PreferenciasUsuario preferenciasUsuario = new PreferenciasUsuario();

        // Verificação
        try {
            preferenciasUsuario.calculaMetaDiariaSugerida();
        } catch (IllegalArgumentException e) {
            assertEquals(
                    "Todos os campos necessários para o cálculo devem estar preenchidos.",
                    e.getMessage(),
                    "Mensagem de exceção deve ser igual ao esperado"
            );
        }
    }

    @Test
    @DisplayName("Deve testar método obtemFatorAjustePorIdade")
    void deveTestarMetodoObtemFatorAjustePorIdade() {

        // Dados de entrada e verificações
        PreferenciasUsuario preferenciasUsuario = new PreferenciasUsuario();

        assertEquals(1.0, preferenciasUsuario.obtemFatorAjustePorIdade(25), "Fator de ajuste para idade < 30 deve ser 1.0");
        assertEquals(0.95, preferenciasUsuario.obtemFatorAjustePorIdade(30), "Fator de ajuste para idade entre 30 e 55 deve ser 0.95");
        assertEquals(0.95, preferenciasUsuario.obtemFatorAjustePorIdade(55), "Fator de ajuste para idade entre 30 e 55 deve ser 0.95");
        assertEquals(0.90, preferenciasUsuario.obtemFatorAjustePorIdade(60), "Fator de ajuste para idade > 55 deve ser 0.90");
    }
}