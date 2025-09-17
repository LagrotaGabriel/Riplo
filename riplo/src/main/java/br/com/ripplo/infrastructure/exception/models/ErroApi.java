package br.com.ripplo.infrastructure.exception.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@Builder
@ToString
public class ErroApi {

    private String dataHora;
    private HttpStatus statusHttp;
    private String mensagemErro;
    private String caminhoApi;
}
