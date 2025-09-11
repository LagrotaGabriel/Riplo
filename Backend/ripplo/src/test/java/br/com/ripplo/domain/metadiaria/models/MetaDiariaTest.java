package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Domain: MetaDiaria")
class MetaDiariaTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851");
        LocalDate dataEsperada = LocalDate.of(2025, 9, 11);
        Double quantidadeAlvoEsperada = 2000.0;
        Double quantidadeAtualEsperada = 500.0;
        List<RegistroConsumo> registrosConsumoEsperados = new ArrayList<>();

        // Ação
        MetaDiaria metaDiaria = new MetaDiaria(
                idEsperado,
                dataEsperada,
                quantidadeAlvoEsperada,
                quantidadeAtualEsperada,
                registrosConsumoEsperados
        );

        // Verificações
        assertNotNull(metaDiaria, "MetaDiaria não deve ser nula");
        assertEquals(idEsperado, metaDiaria.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataEsperada, metaDiaria.getData(), "Data deve ser igual ao esperado");
        assertEquals(quantidadeAlvoEsperada, metaDiaria.getQuantidadeAlvo(), "Quantidade alvo deve ser igual ao esperado");
        assertEquals(quantidadeAtualEsperada, metaDiaria.getQuantidadeAtual(), "Quantidade atual deve ser igual ao esperado");
        assertEquals(registrosConsumoEsperados, metaDiaria.getRegistrosConsumo(), "Registros de consumo devem ser iguais ao esperado");
    }
}