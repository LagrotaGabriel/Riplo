package br.com.ripplo.domain.usuario.models.mock;

import br.com.ripplo.domain.usuario.models.AtivacaoCadastro;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class AtivacaoCadastroMock {

    private AtivacaoCadastro ativacaoCadastro;

    private AtivacaoCadastroMock() {
    }

    public static AtivacaoCadastroMock builder() {

        AtivacaoCadastroMock builder = new AtivacaoCadastroMock();

        builder.ativacaoCadastro =
                new AtivacaoCadastro(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        LocalDateTime.of(2025, 9, 11, 9, 54, 0),
                        true,
                        List.of(CodigoAtivacaoMock.builder().build())
                );

        return builder;
    }

    public AtivacaoCadastroMock semCadastroAtivo() {

        this.ativacaoCadastro =
                new AtivacaoCadastro(
                        this.ativacaoCadastro.getId(),
                        this.ativacaoCadastro.getDataHoraAtivacao(),
                        false,
                        List.of(CodigoAtivacaoMock.builder().comDataHoraEmissaoCustomizado(LocalDateTime.now()).build())
                );

        return this;
    }

    public AtivacaoCadastro build() {
        return ativacaoCadastro;
    }
}