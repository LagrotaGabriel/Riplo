package br.com.ripplo.domain.usuario.models.mock;

import br.com.ripplo.domain.usuario.models.CodigoAtivacao;

import java.time.LocalDateTime;
import java.util.UUID;

public class CodigoAtivacaoMock {

    private CodigoAtivacao codigoAtivacao;

    private CodigoAtivacaoMock() {
    }

    public static CodigoAtivacaoMock builder() {

        CodigoAtivacaoMock builder = new CodigoAtivacaoMock();

        builder.codigoAtivacao =
                new CodigoAtivacao(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        LocalDateTime.of(2025, 9, 11, 9, 54, 0),
                        LocalDateTime.of(2025, 9, 11, 10, 54, 0),
                        1234
                );

        return builder;
    }

    public CodigoAtivacaoMock comDataHoraEmissaoCustomizado(LocalDateTime dataHoraEmissao) {

        this.codigoAtivacao =
                new CodigoAtivacao(
                        this.codigoAtivacao.getId(),
                        dataHoraEmissao,
                        this.codigoAtivacao.getDataHoraExpiracao(),
                        this.codigoAtivacao.getCodigoAtivacao()
                );

        return this;
    }

    public CodigoAtivacao build() {
        return codigoAtivacao;
    }
}