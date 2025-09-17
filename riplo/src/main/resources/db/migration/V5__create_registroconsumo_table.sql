-- V5__create_registroconsumo_table.sql
CREATE TABLE tb_riplo_registroconsumo (
    cod_registroconsumo_rgc UUID PRIMARY KEY NOT NULL,
    ldt_datahoracadastro_rgc TIMESTAMP NOT NULL,
    dbl_quantidadeconsumida_rgc DOUBLE PRECISION NOT NULL
);