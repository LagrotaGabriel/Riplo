-- V4__create_conquista_table.sql
CREATE TABLE tb_riplo_conquista (
    cod_conquista_cnq UUID PRIMARY KEY NOT NULL,
    ldt_obtencao_cnq TIMESTAMP NOT NULL,
    enm_tipoconquista_cnq VARCHAR(255) NOT NULL
);