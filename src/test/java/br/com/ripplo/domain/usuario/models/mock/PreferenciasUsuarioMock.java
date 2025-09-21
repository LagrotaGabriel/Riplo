package br.com.ripplo.domain.usuario.models.mock;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;

import java.util.UUID;

public class PreferenciasUsuarioMock {

    private PreferenciasUsuario preferenciasUsuario;

    private PreferenciasUsuarioMock() {
    }

    public static PreferenciasUsuarioMock builder() {

        PreferenciasUsuarioMock builder = new PreferenciasUsuarioMock();

        builder.preferenciasUsuario =
                new PreferenciasUsuario(
                        UUID.fromString("d290f1ee-6c54-4b01-90e6-d701748f0851"),
                        "08:00",
                        "23:00",
                        78.0,
                        27,
                        2700.0,
                        SexoEnum.MASCULINO,
                        AtividadeFisicaEnum.MODERADO,
                        UnidadeMedidaLiquidoEnum.ML
                );

        return builder;
    }

    public PreferenciasUsuario build() {
        return preferenciasUsuario;
    }
}