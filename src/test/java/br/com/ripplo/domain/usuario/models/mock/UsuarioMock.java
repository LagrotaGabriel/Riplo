package br.com.ripplo.domain.usuario.models.mock;

import br.com.ripplo.adapters.usuario.output.entity.enums.StatusContaEnum;
import br.com.ripplo.domain.metadiaria.models.mock.MetaDiariaMock;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;
import br.com.ripplo.domain.usuario.models.Usuario;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UsuarioMock {

    private Usuario usuario;

    private UsuarioMock() {
    }

    public static UsuarioMock builder() {

        UsuarioMock builder = new UsuarioMock();

        builder.usuario = new Usuario(
                UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                LocalDateTime.of(2025, 9, 11, 10, 0, 0),
                "João Silva",
                "joao.silva@example.com",
                "senha123",
                StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS,
                new PreferenciasUsuario(),
                AtivacaoCadastroMock.builder().build(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        return builder;
    }

    public UsuarioMock semPreferencias() {

        this.usuario = new Usuario(
                this.usuario.getId(),
                this.usuario.getDataHoraCadastro(),
                this.usuario.getNome(),
                this.usuario.getEmail(),
                this.usuario.getSenha(),
                StatusContaEnum.VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS,
                null,
                this.usuario.getAtivacaoCadastro(),
                this.usuario.getMetasDiarias(),
                this.usuario.getConquistas()
        );

        return this;
    }

    public UsuarioMock comCadastroInativo() {

        this.usuario = new Usuario(
                this.usuario.getId(),
                this.usuario.getDataHoraCadastro(),
                this.usuario.getNome(),
                this.usuario.getEmail(),
                this.usuario.getSenha(),
                StatusContaEnum.CRIADA_SEM_VERIFICACAO_EMAIL,
                null,
                AtivacaoCadastroMock.builder().semCadastroAtivo().build(),
                this.usuario.getMetasDiarias(),
                this.usuario.getConquistas()
        );

        return this;
    }

    public UsuarioMock comMetaDiariaComDataCustomizada(LocalDate data) {

        this.usuario = new Usuario(
                this.usuario.getId(),
                this.usuario.getDataHoraCadastro(),
                this.usuario.getNome(),
                this.usuario.getEmail(),
                this.usuario.getSenha(),
                this.usuario.getStatusConta(),
                this.usuario.getPreferencias(),
                this.usuario.getAtivacaoCadastro(),
                List.of(MetaDiariaMock.builder().comDataCustomizada(data).build()),
                this.usuario.getConquistas()
        );

        return this;
    }

    public Usuario build() {
        return this.usuario;
    }
}