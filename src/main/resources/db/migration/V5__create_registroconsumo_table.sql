-- V5__create_consumo_table.sql
CREATE TABLE tb_riplo_consumo (
    cod_consumo_cns UUID PRIMARY KEY NOT NULL,
    ldt_datahoracadastro_cns TIMESTAMP NOT NULL,
    dbl_quantidadeconsumida_cns DOUBLE PRECISION NOT NULL
);