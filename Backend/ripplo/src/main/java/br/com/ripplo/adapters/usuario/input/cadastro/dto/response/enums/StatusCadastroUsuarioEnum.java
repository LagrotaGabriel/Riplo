package br.com.ripplo.adapters.usuario.input.cadastro.dto.response.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusCadastroUsuarioEnum {

    CRIADO_COM_SUCESSO("Criado com sucesso"),
    JA_EXISTE_SEM_ATIVACAO("Já existe um usuário com esse e-mail, mas sem ativação");

    private final String descricao;
}
