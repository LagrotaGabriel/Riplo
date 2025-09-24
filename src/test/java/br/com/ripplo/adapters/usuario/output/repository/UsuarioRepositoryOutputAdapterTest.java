package br.com.ripplo.adapters.usuario.output.repository;

import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.domain.usuario.exception.UsuarioNaoEncontradoException;
import br.com.ripplo.domain.usuario.models.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Repository Adapter: UsuarioRepositoryOutputAdapter")
class UsuarioRepositoryOutputAdapterTest {

    private UsuarioJpaRepository usuarioJpaRepository;
    private UsuarioMapper usuarioMapper;
    private UsuarioRepositoryOutputAdapter adapter;
    private ConsumoMapper consumoMapper;

    @BeforeEach
    void setUp() {
        usuarioJpaRepository = mock(UsuarioJpaRepository.class);
        usuarioMapper = mock(UsuarioMapper.class);
        adapter = new UsuarioRepositoryOutputAdapter(usuarioJpaRepository, usuarioMapper, consumoMapper);
    }

    @Test
    @DisplayName("Deve realizar a persistência de um usuário")
    void deveRealizarPersistenciaDeUsuario() {

        Usuario usuario = mock(Usuario.class);
        UsuarioEntity usuarioEntity = mock(UsuarioEntity.class);

        when(usuarioMapper.toEntityFromDomain(usuario)).thenReturn(usuarioEntity);
        when(usuarioJpaRepository.save(usuarioEntity)).thenReturn(usuarioEntity);
        when(usuarioMapper.toDomainFromEntity(usuarioEntity)).thenReturn(usuario);

        Usuario resultado = adapter.realizaPersistencia(usuario);

        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(usuario, resultado, "Usuário retornado deve ser igual ao esperado");
        verify(usuarioMapper).toEntityFromDomain(usuario);
        verify(usuarioJpaRepository).save(usuarioEntity);
        verify(usuarioMapper).toDomainFromEntity(usuarioEntity);
    }

    @Test
    @DisplayName("Deve verificar se um e-mail já existe")
    void deveVerificarSeEmailJaExiste() {

        String email = "email@teste.com";

        when(usuarioJpaRepository.existsByEmail(email)).thenReturn(true);

        Boolean resultado = adapter.verificaSeExiste(email);

        assertTrue(resultado, "Resultado deve ser verdadeiro");
        verify(usuarioJpaRepository).existsByEmail(email);
    }

    @Test
    @DisplayName("Deve obter um usuário por e-mail")
    void deveObterUsuarioPorEmail() {

        String email = "email@teste.com";
        UsuarioEntity usuarioEntity = mock(UsuarioEntity.class);
        Usuario usuario = mock(Usuario.class);

        when(usuarioJpaRepository.findByEmail(email)).thenReturn(Optional.of(usuarioEntity));
        when(usuarioMapper.toDomainFromEntity(usuarioEntity)).thenReturn(usuario);

        Usuario resultado = adapter.obtemUsuarioPorEmail(email);

        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(usuario, resultado, "Usuário retornado deve ser igual ao esperado");
        verify(usuarioJpaRepository).findByEmail(email);
        verify(usuarioMapper).toDomainFromEntity(usuarioEntity);
    }

    @Test
    @DisplayName("Deve lançar exceção ao não encontrar usuário por e-mail")
    void deveLancarExcecaoAoNaoEncontrarUsuarioPorEmail() {

        String email = "email@teste.com";

        when(usuarioJpaRepository.findByEmail(email)).thenReturn(Optional.empty());

        UsuarioNaoEncontradoException exception = assertThrows(
                UsuarioNaoEncontradoException.class,
                () -> adapter.obtemUsuarioPorEmail(email),
                "Deveria lançar UsuarioNaoEncontradoException"
        );

        assertEquals("Usuário não encontrado para o e-mail fornecido.", exception.getMessage());
        verify(usuarioJpaRepository).findByEmail(email);
    }

    @Test
    @DisplayName("Deve obter um usuário por ID")
    void deveObterUsuarioPorId() {

        UUID id = UUID.randomUUID();
        UsuarioEntity usuarioEntity = mock(UsuarioEntity.class);
        Usuario usuario = mock(Usuario.class);

        when(usuarioJpaRepository.findById(id)).thenReturn(Optional.of(usuarioEntity));
        when(usuarioMapper.toDomainFromEntity(usuarioEntity)).thenReturn(usuario);

        Usuario resultado = adapter.obtemUsuarioPorId(id);

        assertNotNull(resultado, "Resultado não deve ser nulo");
        assertEquals(usuario, resultado, "Usuário retornado deve ser igual ao esperado");
        verify(usuarioJpaRepository).findById(id);
        verify(usuarioMapper).toDomainFromEntity(usuarioEntity);
    }

    @Test
    @DisplayName("Deve lançar exceção ao não encontrar usuário por ID")
    void deveLancarExcecaoAoNaoEncontrarUsuarioPorId() {

        UUID id = UUID.randomUUID();

        when(usuarioJpaRepository.findById(id)).thenReturn(Optional.empty());

        UsuarioNaoEncontradoException exception = assertThrows(
                UsuarioNaoEncontradoException.class,
                () -> adapter.obtemUsuarioPorId(id),
                "Deveria lançar UsuarioNaoEncontradoException"
        );

        assertEquals("Usuário não encontrado para o id fornecido.", exception.getMessage());
        verify(usuarioJpaRepository).findById(id);
    }
}