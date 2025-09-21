package br.com.ripplo.domain.consumo.usecases.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.RegistroConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.mock.RegistroConsumoInputRequestMock;
import br.com.ripplo.adapters.consumo.input.dto.response.RegistroConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.mock.RegistroConsumoInputResponseMock;
import br.com.ripplo.adapters.consumo.output.entity.mapper.RegistroConsumoMapper;
import br.com.ripplo.domain.consumo.models.RegistroConsumo;
import br.com.ripplo.domain.consumo.models.mock.RegistroConsumoMock;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.domain.usuario.models.mock.UsuarioMock;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.intrastructure.security.user.models.mock.LoginUserMock;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Use Case: RegistroConsumo")
class RegistroConsumoUseCaseImplTest {

    @InjectMocks
    RegistroConsumoUseCaseImpl registroConsumoUseCase;

    @Mock
    UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;

    @Mock
    RegistroConsumoMapper registroConsumoMapper;

    @Test
    @DisplayName("Deve testar registro de consumo")
    void deveTestarRegistroDeConsumo() {

        // Given
        LoginUser loginUser = LoginUserMock.builder().build();
        RegistroConsumoInputRequest registroConsumoInputRequest = RegistroConsumoInputRequestMock.builder().build();
        RegistroConsumoInputResponse registroConsumoInputResponse = RegistroConsumoInputResponseMock.builder().build();

        RegistroConsumo registroConsumo = RegistroConsumoMock.builder().build();
        Usuario usuario = UsuarioMock.builder().build();

        // When
        when(registroConsumoMapper.toDomainFromRegistroConsumoInputRequest(registroConsumoInputRequest)).thenReturn(registroConsumo);
        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(loginUser.getUsername())).thenReturn(usuario);
        when(registroConsumoMapper.toRegistroConsumoInputResponseFromDomain(registroConsumo, usuario.obtemMetaDiaria())).thenReturn(registroConsumoInputResponse);

        // Then
        RegistroConsumoInputResponse retornoMetodo = registroConsumoUseCase.registrarConsumo(loginUser, registroConsumoInputRequest);

        // Assert
        assertNotNull(retornoMetodo, "Deve retornar um objeto nulo");
        assertEquals(registroConsumoInputResponse, retornoMetodo, "Deve ser igual ao mock");
    }
}