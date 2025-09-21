package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;
import br.com.ripplo.domain.usuario.models.mock.PreferenciasUsuarioMock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    @DisplayName("Deve testar criação de objeto com construtor com preferência do usuário como parâmetro")
    void deveTestarCriacaoDeObjetoComConstrutorComPreferenciaComoParametro() {

        // Dados de entrada
        PreferenciasUsuario preferenciasUsuario = PreferenciasUsuarioMock.builder().build();

        Double quantidadeAlvoEsperada = preferenciasUsuario.getMetaDiariaSugerida();
        Double quantidadeAtualEsperada = 0.0;
        List<RegistroConsumo> registrosConsumoEsperados = new ArrayList<>();

        // Ação
        MetaDiaria metaDiaria = new MetaDiaria(preferenciasUsuario);

        // Verificações
        assertNotNull(metaDiaria, "MetaDiaria não deve ser nula");
        assertNull(metaDiaria.getId(), "ID deve ser nulo");
        assertEquals(quantidadeAlvoEsperada, metaDiaria.getQuantidadeAlvo(), "Quantidade alvo deve ser igual ao esperado");
        assertEquals(quantidadeAtualEsperada, metaDiaria.getQuantidadeAtual(), "Quantidade atual deve ser igual ao esperado");
        assertEquals(registrosConsumoEsperados, metaDiaria.getRegistrosConsumo(), "Registros de consumo devem ser iguais ao esperado");
    }

    @Test
    @DisplayName("Deve testar adição de registro de consumo")
    void deveTestarAdicaoDeRegistroDeConsumo() {

        // Dados de entrada
        MetaDiaria metaDiaria =
                new MetaDiaria(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        LocalDate.of(2025, 9, 11),
                        2000.0,
                        500.0,
                        new ArrayList<>()
                );

        RegistroConsumo registroConsumo =
                new RegistroConsumo(
                        UUID.fromString("e290f1ee-6c54-4b01-90e6-d701748f0852"),
                        LocalDateTime.now(),
                        250.0
                );

        Double quantidadeAtualEsperada = 750.0;

        // Ação
        metaDiaria.adicionaRegistroConsumo(registroConsumo);

        // Verificações
        assertNotNull(metaDiaria.getRegistrosConsumo(), "Registros de consumo não devem ser nulos");
        assertEquals(1, metaDiaria.getRegistrosConsumo().size(), "Deve haver um registro de consumo");
        assertEquals(quantidadeAtualEsperada, metaDiaria.getQuantidadeAtual(), "Quantidade atual deve ser atualizada corretamente");
    }

    @Test
    @DisplayName("Deve testar setters")
    void deveTestarSetters() {

        // Dados de entrada
        MetaDiaria metaDiaria =
                new MetaDiaria(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        LocalDate.of(2025, 9, 11),
                        2000.0,
                        500.0,
                        new ArrayList<>()
                );

        Double novaQuantidadeAtual = 800.0;

        // Ação
        metaDiaria.setQuantidadeAtual(novaQuantidadeAtual);

        // Verificações
        assertEquals(novaQuantidadeAtual, metaDiaria.getQuantidadeAtual(), "Quantidade atual deve ser atualizada corretamente");
    }
}