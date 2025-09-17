package br.com.ripplo.adapters.metadiaria.output.entity;

import br.com.ripplo.adapters.consumo.output.entity.RegistroConsumoEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Entity: MetaDiariaEntity")
class MetaDiariaEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851");
        LocalDate dataEsperada = LocalDate.of(2025, 9, 11);
        Double quantidadeAlvoEsperada = 2000.0;
        Double quantidadeAtualEsperada = 500.0;
        List<RegistroConsumoEntity> registrosConsumoEsperados = new ArrayList<>();

        // Ação
        MetaDiariaEntity metaDiariaEntity = new MetaDiariaEntity(
                idEsperado,
                dataEsperada,
                quantidadeAlvoEsperada,
                quantidadeAtualEsperada,
                registrosConsumoEsperados
        );

        // Verificações
        assertNotNull(metaDiariaEntity, "MetaDiariaEntity não deve ser nula");
        assertEquals(idEsperado, metaDiariaEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataEsperada, metaDiariaEntity.getData(), "Data deve ser igual ao esperado");
        assertEquals(quantidadeAlvoEsperada, metaDiariaEntity.getQuantidadeAlvo(), "Quantidade alvo deve ser igual ao esperado");
        assertEquals(quantidadeAtualEsperada, metaDiariaEntity.getQuantidadeAtual(), "Quantidade atual deve ser igual ao esperado");
        assertEquals(registrosConsumoEsperados, metaDiariaEntity.getRegistrosConsumo(), "Registros de consumo devem ser iguais ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDate dataEsperada = LocalDate.now();
        Double quantidadeAlvoEsperada = 2500.0;
        Double quantidadeAtualEsperada = 1000.0;
        List<RegistroConsumoEntity> registrosConsumoEsperados = new ArrayList<>();

        // Ação
        MetaDiariaEntity metaDiariaEntity = new MetaDiariaEntity();
        metaDiariaEntity.setId(idEsperado);
        metaDiariaEntity.setData(dataEsperada);
        metaDiariaEntity.setQuantidadeAlvo(quantidadeAlvoEsperada);
        metaDiariaEntity.setQuantidadeAtual(quantidadeAtualEsperada);
        metaDiariaEntity.setRegistrosConsumo(registrosConsumoEsperados);

        // Verificações
        assertEquals(idEsperado, metaDiariaEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataEsperada, metaDiariaEntity.getData(), "Data deve ser igual ao esperado");
        assertEquals(quantidadeAlvoEsperada, metaDiariaEntity.getQuantidadeAlvo(), "Quantidade alvo deve ser igual ao esperado");
        assertEquals(quantidadeAtualEsperada, metaDiariaEntity.getQuantidadeAtual(), "Quantidade atual deve ser igual ao esperado");
        assertEquals(registrosConsumoEsperados, metaDiariaEntity.getRegistrosConsumo(), "Registros de consumo devem ser iguais ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDate data = LocalDate.now();
        Double quantidadeAlvo = 3000.0;
        Double quantidadeAtual = 1500.0;
        List<RegistroConsumoEntity> registrosConsumo = new ArrayList<>();

        // Ação
        MetaDiariaEntity metaDiariaEntity = new MetaDiariaEntity(
                id, data, quantidadeAlvo, quantidadeAtual, registrosConsumo
        );

        String toStringEsperado = "MetaDiariaEntity(id=" + id +
                ", data=" + data +
                ", quantidadeAlvo=" + quantidadeAlvo +
                ", quantidadeAtual=" + quantidadeAtual +
                ", registrosConsumo=" + registrosConsumo + ")";

        // Verificação
        assertEquals(toStringEsperado, metaDiariaEntity.toString(), "toString deve ser igual ao esperado");
    }
}