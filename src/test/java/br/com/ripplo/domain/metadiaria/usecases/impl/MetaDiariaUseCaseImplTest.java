package br.com.ripplo.domain.metadiaria.usecases.impl;

import br.com.ripplo.adapters.metadiaria.input.dto.response.MetaDiariaInputResponse;
import br.com.ripplo.adapters.metadiaria.input.dto.response.mock.MetaDiariaInputResponseMock;
import br.com.ripplo.adapters.metadiaria.output.entity.mapper.MetasDiariasMapper;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import br.com.ripplo.domain.metadiaria.models.mock.MetaDiariaMock;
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

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Use Case: MetaDiariaUseCaseImpl")
class MetaDiariaUseCaseImplTest {

    @InjectMocks
    MetaDiariaUseCaseImpl metaDiariaUseCase;

    @Mock
    UsuarioRepositoryOutputPort usuarioRepositoryOutputPort;

    @Mock
    MetasDiariasMapper metasDiariasMapper;

    @Test
    @DisplayName("Deve testar obtenção de meta diária com sucesso")
    void deveTestarObtencaoDeMetaDiariaComSucesso() {

        // Mocks
        LoginUser loginUserMock = LoginUserMock.builder().build();
        Usuario usuarioMock = UsuarioMock.builder().comMetaDiariaComDataCustomizada(LocalDate.now()).build();
        MetaDiaria metaDiariaMock = MetaDiariaMock.builder().comDataCustomizada(LocalDate.now()).build();
        MetaDiariaInputResponse metaDiariaInputResponseMock = MetaDiariaInputResponseMock.builder().build();

        // Arrange
        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(any())).thenReturn(usuarioMock);
        when(metasDiariasMapper.toMetaDiariaInputResponseFromDomain(any())).thenReturn(metaDiariaInputResponseMock);

        // Act
        MetaDiariaInputResponse metaDiariaInputResponse = metaDiariaUseCase.obterMetaDiaria(loginUserMock);

        // Assert
        assertNotNull(metaDiariaInputResponse);
        assertEquals(metaDiariaInputResponseMock.metaDoDia(), metaDiariaInputResponse.metaDoDia());
        assertEquals(metaDiariaInputResponseMock.quantidadeIngerida(), metaDiariaInputResponse.quantidadeIngerida());
    }

    @Test
    @DisplayName("Deve testar obtenção de meta diária sem meta diária cadastrada")
    void deveTestarObtencaoDeMetaDiariaSemMetaDiariaCadastrada() {

        LoginUser loginUserMock = LoginUserMock.builder().build();
        Usuario usuarioMockSemMetaDiaria = UsuarioMock.builder().build();
        MetaDiaria metaDiariaMock = MetaDiariaMock.builder().build();
        MetaDiariaInputResponse metaDiariaInputResponseMock = MetaDiariaInputResponseMock.builder().build();

        // Arrange
        when(usuarioRepositoryOutputPort.obtemUsuarioPorEmail(any())).thenReturn(usuarioMockSemMetaDiaria);
        when(metasDiariasMapper.toMetaDiariaInputResponseFromDomain(any())).thenReturn(metaDiariaInputResponseMock);

        // Act
        MetaDiariaInputResponse metaDiariaInputResponse = metaDiariaUseCase.obterMetaDiaria(loginUserMock);

        // Assert
        assertNotNull(metaDiariaInputResponse);
        assertEquals(metaDiariaInputResponseMock.metaDoDia(), metaDiariaInputResponse.metaDoDia());
        assertEquals(metaDiariaInputResponseMock.quantidadeIngerida(), metaDiariaInputResponse.quantidadeIngerida());
    }
}