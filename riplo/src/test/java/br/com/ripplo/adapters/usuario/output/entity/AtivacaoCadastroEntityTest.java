package br.com.ripplo.adapters.usuario.output.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Entity: AtivacaoCadastroEntity")
class AtivacaoCadastroEntityTest {

    @Test
    @DisplayName("Deve testar criação de objeto com construtor de argumentos")
    void deveTestarCriacaoDeObjetoComConstrutorDeArgumentos() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraAtivacaoEsperada = LocalDateTime.now();
        Boolean isAtivadoEsperado = true;
        List<CodigoAtivacaoEntity> codigosAtivacaoEsperados = new ArrayList<>();

        // Ação
        AtivacaoCadastroEntity ativacaoCadastroEntity = new AtivacaoCadastroEntity(
                idEsperado,
                dataHoraAtivacaoEsperada,
                isAtivadoEsperado,
                codigosAtivacaoEsperados
        );

        // Verificações
        assertNotNull(ativacaoCadastroEntity, "AtivacaoCadastroEntity não deve ser nulo");
        assertEquals(idEsperado, ativacaoCadastroEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraAtivacaoEsperada, ativacaoCadastroEntity.getDataHoraAtivacao(), "Data e hora de ativação devem ser iguais ao esperado");
        assertEquals(isAtivadoEsperado, ativacaoCadastroEntity.getIsAtivado(), "Status de ativação deve ser igual ao esperado");
        assertEquals(codigosAtivacaoEsperados, ativacaoCadastroEntity.getCodigosAtivacao(), "Lista de códigos de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar getters e setters")
    void deveTestarGettersESetters() {

        // Dados de entrada
        UUID idEsperado = UUID.randomUUID();
        LocalDateTime dataHoraAtivacaoEsperada = LocalDateTime.now();
        Boolean isAtivadoEsperado = false;
        List<CodigoAtivacaoEntity> codigosAtivacaoEsperados = new ArrayList<>();

        // Ação
        AtivacaoCadastroEntity ativacaoCadastroEntity = new AtivacaoCadastroEntity();
        ativacaoCadastroEntity.setId(idEsperado);
        ativacaoCadastroEntity.setDataHoraAtivacao(dataHoraAtivacaoEsperada);
        ativacaoCadastroEntity.setIsAtivado(isAtivadoEsperado);
        ativacaoCadastroEntity.setCodigosAtivacao(codigosAtivacaoEsperados);

        // Verificações
        assertEquals(idEsperado, ativacaoCadastroEntity.getId(), "ID deve ser igual ao esperado");
        assertEquals(dataHoraAtivacaoEsperada, ativacaoCadastroEntity.getDataHoraAtivacao(), "Data e hora de ativação devem ser iguais ao esperado");
        assertEquals(isAtivadoEsperado, ativacaoCadastroEntity.getIsAtivado(), "Status de ativação deve ser igual ao esperado");
        assertEquals(codigosAtivacaoEsperados, ativacaoCadastroEntity.getCodigosAtivacao(), "Lista de códigos de ativação deve ser igual ao esperado");
    }

    @Test
    @DisplayName("Deve testar toString")
    void deveTestarToString() {

        // Dados de entrada
        UUID id = UUID.randomUUID();
        LocalDateTime dataHoraAtivacao = LocalDateTime.now();
        Boolean isAtivado = true;
        List<CodigoAtivacaoEntity> codigosAtivacao = new ArrayList<>();

        // Ação
        AtivacaoCadastroEntity ativacaoCadastroEntity = new AtivacaoCadastroEntity(
                id, dataHoraAtivacao, isAtivado, codigosAtivacao
        );

        String toStringEsperado = "AtivacaoCadastroEntity(id=" + id +
                ", dataHoraAtivacao=" + dataHoraAtivacao +
                ", isAtivado=" + isAtivado +
                ", codigosAtivacao=" + codigosAtivacao + ")";

        // Verificação
        assertEquals(toStringEsperado, ativacaoCadastroEntity.toString(), "toString deve ser igual ao esperado");
    }
}