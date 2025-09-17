package br.com.ripplo.intrastructure.security.user.services;

import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.domain.usuario.exception.ContaUsuarioInativaException;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.infrastructure.security.user.services.UserDetailsServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Service: UserDetailsServiceImpl")
class UserDetailsServiceImplTest {

    @InjectMocks
    UserDetailsServiceImpl userDetailsService;

    @Mock
    UsuarioJpaRepository usuarioRepository;

    @Test
    @DisplayName("Deve testar carregamento de usuário por email")
    void deveTestarCarregamentoUsuarioPorEmail() {

        UsuarioEntity usuarioEntity =
                new UsuarioEntity(
                        UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                        LocalDateTime.of(2025, 9, 16, 21, 27, 0),
                        "Gabriel",
                        "gabriellagrota@gmail.com",
                        "123",
                        StatusContaEnum.ATIVA,
                        null,
                        null,
                        new ArrayList<>(),
                        new ArrayList<>()
                );

        when(usuarioRepository.findByEmail(usuarioEntity.getEmail())).thenReturn(Optional.of(usuarioEntity));

        UserDetails userDetails = userDetailsService.loadUserByUsername(usuarioEntity.getEmail());

        assert userDetails instanceof LoginUser;

        LoginUser loginUser = (LoginUser) userDetails;

        assertEquals(usuarioEntity.getId(), loginUser.getId());
        assertEquals(usuarioEntity.getEmail(), loginUser.getUsername());
        assertEquals(usuarioEntity.getSenha(), loginUser.getPassword());
    }

    @Test
    @DisplayName("Deve testar carregamento de usuário por email com usuário não encontrado")
    void deveTestarCarregamentoUsuarioPorEmailComUsuarioNaoEncontrado() {

        when(usuarioRepository.findByEmail(any())).thenReturn(Optional.empty());
        assertThrows(UsernameNotFoundException.class, () -> userDetailsService.loadUserByUsername("email@email.com.br"));
    }

    @Test
    @DisplayName("Deve testar carregamento de usuário por email com conta inativa")
    void deveTestarCarregamentoUsuarioPorEmailComContaInativa() {

        UsuarioEntity usuarioEntity =
                new UsuarioEntity(
                        UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                        LocalDateTime.of(2025, 9, 16, 21, 27, 0),
                        "Gabriel",
                        "gabriellagrota@gmail.com",
                        "123",
                        StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                        null,
                        null,
                        new ArrayList<>(),
                        new ArrayList<>()
                );

        when(usuarioRepository.findByEmail(usuarioEntity.getEmail())).thenReturn(Optional.of(usuarioEntity));
        assertThrows(ContaUsuarioInativaException.class, () -> userDetailsService.loadUserByUsername(usuarioEntity.getEmail()));
    }
}