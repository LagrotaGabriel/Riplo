package br.com.ripplo.adapters.usuario.input.login.dto.response;

import java.util.Date;

public record LoginInputResponse(
        Date dataHoraLogin,
        Date dataHoraFimSessao,
        String tokenJwt
) {
}