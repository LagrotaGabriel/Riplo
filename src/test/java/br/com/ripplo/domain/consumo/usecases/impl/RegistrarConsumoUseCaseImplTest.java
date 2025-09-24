package br.com.ripplo.domain.consumo.usecases.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.mock.RegistrarConsumoInputRequestMock;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.mock.RegistrarConsumoInputResponseMock;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.consumo.models.mock.ConsumoMock;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.domain.usuario.models.mock.UsuarioMock;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.intrastructure.security.user.models.mock.LoginUserMock;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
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
@DisplayName("Use Case: RegistrarConsumo")
class RegistrarConsumoUseCaseImplTest {

    @InjectMocks
    RegistrarConsumoUseCaseImpl registrarConsumoUseCase;

    @Mock
    UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;

    @Mock
    ConsumoMapper consumoMapper;

    @Test
    @DisplayName("Deve testar registro de consumo")
    void deveTestarRegistroDeConsumo() {

        // Given
        LoginUser loginUser = LoginUserMock.builder().build();
        RegistrarConsumoInputRequest registrarConsumoInputRequest = RegistrarConsumoInputRequestMock.builder().build();
        RegistrarConsumoInputResponse registrarConsumoInputResponse = RegistrarConsumoInputResponseMock.builder().build();

        Consumo consumo = ConsumoMock.builder().build();
        Usuario usuario = UsuarioMock.builder().build();

        // When
        when(consumoMapper.toDomainFromRegistrarConsumoInputRequest(registrarConsumoInputRequest)).thenReturn(consumo);
        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(loginUser.getUsername())).thenReturn(usuario);
        when(consumoMapper.toRegistrarConsumoInputResponseFromDomain(consumo, usuario.obtemMetaDiaria())).thenReturn(registrarConsumoInputResponse);

        // Then
        RegistrarConsumoInputResponse retornoMetodo = registrarConsumoUseCase.registrarConsumo(loginUser, registrarConsumoInputRequest);

        // Assert
        assertNotNull(retornoMetodo, "Deve retornar um objeto nulo");
        assertEquals(registrarConsumoInputResponse, retornoMetodo, "Deve ser igual ao mock");
    }
}