package br.com.ripplo.adapters.usuario.output.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusContaEnum {

    CRIADA_SEM_VERIFICACAO_EMAIL("Conta criada sem verificação de email"),
    VERIFICADA_SEM_PREENCHIMENTO_PREFERENCIAS("Conta verificada sem preenchimento de preferências"),
    ATIVA("Conta ativa"),
    INATIVA("Conta inativa");

    private final String descricao;
}
