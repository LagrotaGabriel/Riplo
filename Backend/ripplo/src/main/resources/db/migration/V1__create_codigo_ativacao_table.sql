CREATE TABLE tb_riplo_codigoativacao (
    cod_codigoativacao_cda UUID PRIMARY KEY NOT NULL,
    ldt_datahoraemissao_cda TIMESTAMP NOT NULL,
    ldt_datahoraexpiracao_cda TIMESTAMP NOT NULL,
    int_codigoativacao_cda INTEGER NOT NULL
);