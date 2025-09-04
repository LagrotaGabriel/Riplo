-- V3__create_preferencias_usuario_table.sql
CREATE TABLE tb_riplo_preferenciasusuario (
    cod_preferencias_pfu UUID PRIMARY KEY NOT NULL,
    str_horainiciodia_pfu VARCHAR(255) NOT NULL,
    str_horaterminodia_pfu VARCHAR(255) NOT NULL,
    dbl_peso_pfu DOUBLE PRECISION NOT NULL,
    int_idade_pfu INTEGER NOT NULL,
    dbl_metadiariasugerida_pfu DOUBLE PRECISION NOT NULL,
    enm_sexo_pfu VARCHAR(255) NOT NULL,
    enm_atividadefisica_pfu VARCHAR(255) NOT NULL,
    enm_unidademedidaliquido_pfu VARCHAR(255) NOT NULL
);