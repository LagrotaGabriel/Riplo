package br.com.ripplo.domain.consumo.usecases.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.mock.HistoricoConsumoInputResponseMock;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.mock.ConsumoMock;
import br.com.ripplo.infrastructure.security.user.models.LoginUser;
import br.com.ripplo.intrastructure.security.user.models.mock.LoginUserMock;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Use Case: HistoricoConsumo")
class HistoricoConsumoUseCaseImplTest {

    @InjectMocks
    HistoricoConsumoUseCaseImpl historicoConsumoUseCase;

    @Mock
    UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;

    @Mock
    ConsumoMapper consumoMapper;

    @Test
    @DisplayName("Deve testar obtenção de histórico de consumo com sucesso")
    void deveTestarObtencaoDeHistoricoDeConsumoComSucesso() {

        // Given
        LoginUser loginUserMock = LoginUserMock.builder().build();
        FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum = FiltroHistoricoConsumoEnum.MES;

        // When
        when(usuarioRepositoryOutputPort.obtemConsumosDoUsuario(any(), any())).thenReturn(List.of(ConsumoMock.builder().build()));
        when(consumoMapper.toHistoricoConsumoInputResponseFromDomain(any())).thenReturn(HistoricoConsumoInputResponseMock.builder().build());

        // Then
        HistoricoConsumoInputResponse historicoConsumoInputResponse =
                historicoConsumoUseCase.consultarHistoricoConsumo(
                        loginUserMock,
                        filtroHistoricoConsumoEnum
                );

        // Assert
        assertDoesNotThrow(() -> {
            historicoConsumoUseCase.consultarHistoricoConsumo(
                    loginUserMock,
                    filtroHistoricoConsumoEnum
            );
        });

        assertNotNull(historicoConsumoInputResponse);
        assertEquals(2, historicoConsumoInputResponse.consumos().size());
    }
}