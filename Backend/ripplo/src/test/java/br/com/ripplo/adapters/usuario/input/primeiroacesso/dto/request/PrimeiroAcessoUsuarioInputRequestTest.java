package br.com.ripplo.adapters.usuario.input.primeiroacesso.dto.request;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: PrimeiroAcessoUsuarioInputRequest")
public class PrimeiroAcessoUsuarioInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        SexoEnum sexoEsperado = SexoEnum.MASCULINO;
        Double pesoEsperado = 78.0;
        Integer idadeEsperada = 27;
        AtividadeFisicaEnum atividadeFisicaEsperada = AtividadeFisicaEnum.LEVE;
        String horaInicioDiaEsperada = "07:00";
        String horaTerminoDiaEsperada = "23:00";

        // Ação
        PrimeiroAcessoUsuarioInputRequest request = new PrimeiroAcessoUsuarioInputRequest(
                sexoEsperado,
                pesoEsperado,
                idadeEsperada,
                atividadeFisicaEsperada,
                horaInicioDiaEsperada,
                horaTerminoDiaEsperada
        );

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(sexoEsperado, request.sexo(), "Sexo deve ser igual ao esperado");
        assertEquals(pesoEsperado, request.peso(), "Peso deve ser igual ao esperado");
        assertEquals(idadeEsperada, request.idade(), "Idade deve ser igual ao esperado");
        assertEquals(atividadeFisicaEsperada, request.atividadeFisica(), "Atividade física deve ser igual ao esperado");
        assertEquals(horaInicioDiaEsperada, request.horaInicioDia(), "Hora de início do dia deve ser igual ao esperado");
        assertEquals(horaTerminoDiaEsperada, request.horaTerminoDia(), "Hora de término do dia deve ser igual ao esperado");
    }
}