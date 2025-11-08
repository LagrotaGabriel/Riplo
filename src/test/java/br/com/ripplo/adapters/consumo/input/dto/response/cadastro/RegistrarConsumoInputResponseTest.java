package br.com.ripplo.adapters.consumo.input.dto.response.cadastro;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: RegistrarConsumoInputResponse")
public class RegistrarConsumoInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        Double metaDiaria = 80.0;
        Double quantidadeConsumidaAgoraEsperada = 200.0;
        Double quantidadeConsumidaNoDiaEsperada = 800.0;
        Double quantidadeRestanteEsperada = 200.0;
        Double porcentagemConsumidaEsperada = 80.0;
        Boolean atingiuMetaDiariaEsperada = true;

        // Ação
        RegistrarConsumoInputResponse response =
                new RegistrarConsumoInputResponse(
                        metaDiaria,
                        quantidadeConsumidaAgoraEsperada,
                        quantidadeConsumidaNoDiaEsperada,
                        quantidadeRestanteEsperada,
                        porcentagemConsumidaEsperada,
                        atingiuMetaDiariaEsperada
                );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(quantidadeConsumidaAgoraEsperada, response.quantidadeConsumidaAgora(), "Quantidade consumida agora deve ser igual ao esperado");
        assertEquals(quantidadeConsumidaNoDiaEsperada, response.quantidadeConsumidaNoDia(), "Quantidade consumida no dia deve ser igual ao esperado");
        assertEquals(quantidadeRestanteEsperada, response.quantidadeRestante(), "Quantidade restante deve ser igual ao esperado");
        assertEquals(porcentagemConsumidaEsperada, response.porcentagemConsumida(), "Porcentagem consumida deve ser igual ao esperado");
        assertEquals(atingiuMetaDiariaEsperada, response.atingiuMetaDiaria(), "Indicador de meta diária deve ser igual ao esperado");
    }
}