package br.com.ripplo.adapters.usuario.output.entity;

import br.com.ripplo.adapters.conquista.output.entity.ConquistaEntity;
import br.com.ripplo.adapters.metadiaria.output.entity.MetaDiariaEntity;
import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Entity: UsuarioEntity")
class UsuarioEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {
        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraCadastroEsperada = LocalDateTime.now();
        String nomeEsperado = "João Silva";
        String emailEsperado = "joao.silva@example.com";
        String senhaEsperada = "senha123";
        StatusContaEnum statusContaEsperado = StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL;
        PreferenciasUsuarioEntity preferenciasEsperadas = new PreferenciasUsuarioEntity();
        AtivacaoCadastroEntity ativacaoCadastroEsperada = new AtivacaoCadastroEntity();
        List<MetaDiariaEntity> metasDiariasEsperadas = new ArrayList<>();
        List<ConquistaEntity> conquistasEsperadas = new ArrayList<>();

        // Ação
        UsuarioEntity usuarioEntity = new UsuarioEntity(
                idEsperado,
                dataHoraCadastroEsperada,
                nomeEsperado,
                emailEsperado,
                senhaEsperada,
                statusContaEsperado,
                preferenciasEsperadas,
                ativacaoCadastroEsperada,
                metasDiariasEsperadas,
                conquistasEsperadas
        );

        // Verificações
        assertNotNull(usuarioEntity, "UsuarioEntity não deve ser nulo");
        assertEquals(idEsperado, usuarioEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraCadastroEsperada, usuarioEntity.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(nomeEsperado, usuarioEntity.getNome(), "Nome deve ser igual ao esperado");
        assertEquals(emailEsperado, usuarioEntity.getEmail(), "Email deve ser igual ao esperado");
        assertEquals(senhaEsperada, usuarioEntity.getSenha(), "Senha deve ser igual ao esperado");
        assertEquals(statusContaEsperado, usuarioEntity.getStatusConta(), "Status da conta deve ser igual ao esperado");
        assertEquals(preferenciasEsperadas, usuarioEntity.getPreferencias(), "Preferências devem ser iguais ao esperado");
        assertEquals(ativacaoCadastroEsperada, usuarioEntity.getAtivacaoCadastro(), "Ativação de cadastro deve ser igual ao esperado");
        assertEquals(metasDiariasEsperadas, usuarioEntity.getMetasDiarias(), "Metas diárias devem ser iguais ao esperado");
        assertEquals(conquistasEsperadas, usuarioEntity.getConquistas(), "Conquistas devem ser iguais ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {
        // Dados de entrada
        UsuarioEntity usuarioEntity = new UsuarioEntity();
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraCadastroEsperada = LocalDateTime.now();
        String nomeEsperado = "Maria Oliveira";
        String emailEsperado = "maria.oliveira@example.com";
        String senhaEsperada = "senha456";
        StatusContaEnum statusContaEsperado = StatusContaEnum.ATIVA;
        PreferenciasUsuarioEntity preferenciasEsperadas = new PreferenciasUsuarioEntity();
        AtivacaoCadastroEntity ativacaoCadastroEsperada = new AtivacaoCadastroEntity();
        List<MetaDiariaEntity> metasDiariasEsperadas = new ArrayList<>();
        List<ConquistaEntity> conquistasEsperadas = new ArrayList<>();

        // Ação
        usuarioEntity.setId(idEsperado);
        usuarioEntity.setDataHoraCadastro(dataHoraCadastroEsperada);
        usuarioEntity.setNome(nomeEsperado);
        usuarioEntity.setEmail(emailEsperado);
        usuarioEntity.setSenha(senhaEsperada);
        usuarioEntity.setStatusConta(statusContaEsperado);
        usuarioEntity.setPreferencias(preferenciasEsperadas);
        usuarioEntity.setAtivacaoCadastro(ativacaoCadastroEsperada);
        usuarioEntity.setMetasDiarias(metasDiariasEsperadas);
        usuarioEntity.setConquistas(conquistasEsperadas);

        // Verificações
        assertEquals(idEsperado, usuarioEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraCadastroEsperada, usuarioEntity.getDataHoraCadastro(), "Data e hora de cadastro devem ser iguais ao esperado");
        assertEquals(nomeEsperado, usuarioEntity.getNome(), "Nome deve ser igual ao esperado");
        assertEquals(emailEsperado, usuarioEntity.getEmail(), "Email deve ser igual ao esperado");
        assertEquals(senhaEsperada, usuarioEntity.getSenha(), "Senha deve ser igual ao esperado");
        assertEquals(statusContaEsperado, usuarioEntity.getStatusConta(), "Status da conta deve ser igual ao esperado");
        assertEquals(preferenciasEsperadas, usuarioEntity.getPreferencias(), "Preferências devem ser iguais ao esperado");
        assertEquals(ativacaoCadastroEsperada, usuarioEntity.getAtivacaoCadastro(), "Ativação de cadastro deve ser igual ao esperado");
        assertEquals(metasDiariasEsperadas, usuarioEntity.getMetasDiarias(), "Metas diárias devem ser iguais ao esperado");
        assertEquals(conquistasEsperadas, usuarioEntity.getConquistas(), "Conquistas devem ser iguais ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {
        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDateTime dataHoraCadastro = LocalDateTime.now();
        String nome = "Carlos Souza";
        String email = "carlos.souza@example.com";
        String senha = "senha789";
        StatusContaEnum statusConta = StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS;
        PreferenciasUsuarioEntity preferencias = new PreferenciasUsuarioEntity();
        AtivacaoCadastroEntity ativacaoCadastro = new AtivacaoCadastroEntity();
        List<MetaDiariaEntity> metasDiarias = new ArrayList<>();
        List<ConquistaEntity> conquistas = new ArrayList<>();

        // Ação
        UsuarioEntity usuarioEntity = new UsuarioEntity(
                id,
                dataHoraCadastro,
                nome,
                email,
                senha,
                statusConta,
                preferencias,
                ativacaoCadastro,
                metasDiarias,
                conquistas
        );

        String toStringEsperado = "UsuarioEntity(id=" + id +
                ", dataHoraCadastro=" + dataHoraCadastro +
                ", nome=" + nome +
                ", email=" + email +
                ", senha=" + senha +
                ", statusConta=" + statusConta +
                ", preferencias=" + preferencias +
                ", ativacaoCadastro=" + ativacaoCadastro +
                ", metasDiarias=" + metasDiarias +
                ", conquistas=" + conquistas + ")";

        // Verificação
        assertEquals(toStringEsperado, usuarioEntity.toString(), "toString deve ser igual ao esperado");
    }
}