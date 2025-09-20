-- V6__create_metadiaria_table.sql
CREATE TABLE tb_riplo_metadiaria (
    cod_metadiaria_mtd UUID PRIMARY KEY NOT NULL,
    dt_data_mtd DATE NOT NULL UNIQUE,
    dbl_quantidadealvo_mtd DOUBLE PRECISION NOT NULL,
    dbl_quantidadeatual_mtd DOUBLE PRECISION NOT NULL
);

CREATE TABLE tb_riplo_metadiaria_registrosconsumo (
    cod_metadiaria_mtd UUID NOT NULL,
    cod_registroconsumo_rgc UUID NOT NULL,
    PRIMARY KEY (cod_metadiaria_mtd, cod_registroconsumo_rgc),
    CONSTRAINT fk_metadiaria FOREIGN KEY (cod_metadiaria_mtd) REFERENCES tb_riplo_metadiaria (cod_metadiaria_mtd) ON DELETE CASCADE,
    CONSTRAINT fk_registroconsumo FOREIGN KEY (cod_registroconsumo_rgc) REFERENCES tb_riplo_registroconsumo (cod_registroconsumo_rgc) ON DELETE CASCADE
);