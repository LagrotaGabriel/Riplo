package br.com.ripplo.adapters.usuario.input.cadastro.dto.request;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("DTO: CadastroUsuarioInputRequest")
public class CadastroUsuarioInputRequestTest {

    @Test
    @DisplayName("Deve criar objeto com valores fornecidos")
    void deveCriarObjetoComValoresFornecidos() {

        // Dados de entrada
        String nomeEsperado = "Gabriel Lagrota";
        String emailEsperado = "gabriellagrota@gmail.com";
        String senhaEsperada = "123";

        // Ação
        CadastroUsuarioInputRequest request =
                new CadastroUsuarioInputRequest(
                        nomeEsperado,
                        emailEsperado,
                        senhaEsperada
                );

        // Verificações
        assertNotNull(request, "Objeto não deve ser nulo");
        assertEquals(nomeEsperado, request.nome(), "Nome deve ser igual ao esperado");
        assertEquals(emailEsperado, request.email(), "E-mail deve ser igual ao esperado");
        assertEquals(senhaEsperada, request.senha(), "Senha deve ser igual ao esperado");
    }
}