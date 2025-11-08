package br.com.ripplo.intrastructure.security.user.models;

import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Security model: LoginUser")
class LoginUserTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.fromString("bcdc5961-b48b-424f-8958-746713fffc92");
        String emailEsperado = "usuario@teste.com";
        String senhaEsperada = "senha123";
        StatusContaEnum statusContaEsperado = StatusContaEnum.ATIVA;

        // Ação
        LoginUser loginUser = new LoginUser(idEsperado, emailEsperado, senhaEsperada, statusContaEsperado);

        // Verificações
        assertNotNull(loginUser, "LoginUser não deve ser nulo");
        assertEquals(idEsperado, loginUser.getId(), "ID deve ser igual ao esperado");
        assertEquals(emailEsperado, loginUser.getUsername(), "Email deve ser igual ao esperado");
        assertEquals(senhaEsperada, loginUser.getPassword(), "Senha deve ser igual ao esperado");
        assertNotNull(loginUser.getAuthorities(), "Authorities não deve ser nulo");
        assertFalse(loginUser.getAuthorities().isEmpty(), "Authorities não deve estar vazio");
    }

    @Test
    @DisplayName("Deve testar métodos de UserDetails")
    void deveTestarMetodosDeUserDetails() {

        // Dados de entrada
        LoginUser loginUser = new LoginUser(
                UUID.randomUUID(),
                "usuario@teste.com",
                "senha123",
                StatusContaEnum.ATIVA
        );

        // Verificações
        assertTrue(loginUser.isAccountNonExpired(), "Conta não deve estar expirada");
        assertTrue(loginUser.isAccountNonLocked(), "Conta não deve estar bloqueada");
        assertTrue(loginUser.isCredentialsNonExpired(), "Credenciais não devem estar expiradas");
        assertTrue(loginUser.isEnabled(), "Conta deve estar habilitada");
    }

    @Test
    @DisplayName("Deve testar authorities padrão")
    void deveTestarAuthoritiesPadrao() {

        // Ação
        LoginUser loginUser =
                new LoginUser(
                        UUID.randomUUID(),
                        "usuario@teste.com",
                        "senha123",
                        StatusContaEnum.ATIVA
                );

        Collection<? extends GrantedAuthority> authorities = loginUser.getAuthorities();

        // Verificações
        assertNotNull(authorities, "Authorities não deve ser nulo");
        assertEquals(1, authorities.size(), "Deve conter exatamente uma autoridade");
        assertTrue(
                authorities.stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_ATIVA")),
                "Deve conter a autoridade padrão 'CUSTOMER'"
        );
    }
}