-- Arquivo: src/main/resources/db.migration/V2__create_ativacao_cadastro_table.sql
CREATE TABLE tb_riplo_ativacaocadastro (
    cod_ativacaocadastro_atc UUID PRIMARY KEY NOT NULL,
    ldt_ativacaocadastro_atc TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    bln_ativado_atc BOOLEAN NOT NULL
);

CREATE TABLE tb_riplo_ativacaocadastro_codigosativacao (
    cod_ativacaocadastro_atc UUID NOT NULL,
    cod_codigoativacao_cda UUID NOT NULL,
    PRIMARY KEY (cod_ativacaocadastro_atc, cod_codigoativacao_cda),
    CONSTRAINT fk_ativacaocadastro FOREIGN KEY (cod_ativacaocadastro_atc) REFERENCES tb_riplo_ativacaocadastro (cod_ativacaocadastro_atc) ON DELETE CASCADE,
    CONSTRAINT fk_codigoativacao FOREIGN KEY (cod_codigoativacao_cda) REFERENCES tb_riplo_codigoativacao (cod_codigoativacao_cda) ON DELETE CASCADE
);