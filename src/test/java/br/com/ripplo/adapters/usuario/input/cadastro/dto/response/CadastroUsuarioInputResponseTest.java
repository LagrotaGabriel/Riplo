package br.com.ripplo.adapters.usuario.input.cadastro.dto.response;

import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: CadastroUsuarioInputResponse")
public class CadastroUsuarioInputResponseTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        String nomeEsperado = "Gabriel Lagrota";
        String emailEsperado = "gabriellagrota@gmail.com";
        StatusContaEnum statusEsperado = StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL;

        // Ação
        CadastroUsuarioInputResponse response =
                new CadastroUsuarioInputResponse(
                        idEsperado,
                        nomeEsperado,
                        emailEsperado,
                        statusEsperado
                );

        // Verificações
        assertNotNull(response, "Objeto não deve ser nulo");
        assertEquals(idEsperado, response.id(), "ID deve ser igual ao esperado");
        assertEquals(nomeEsperado, response.nome(), "Nome deve ser igual ao esperado");
        assertEquals(emailEsperado, response.email(), "E-mail deve ser igual ao esperado");
        assertEquals(statusEsperado, response.statusConta(), "Status da conta deve ser igual ao esperado");
    }
}