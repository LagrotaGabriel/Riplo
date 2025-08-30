package br.com.ripplo.modules.usuario.adapters.input.login.dto.response;

import java.util.Date;

public record LoginInputResponse(
        Date dataHoraLogin,
        Date dataHoraFimSessao,
        String tokenJwt
) {
}