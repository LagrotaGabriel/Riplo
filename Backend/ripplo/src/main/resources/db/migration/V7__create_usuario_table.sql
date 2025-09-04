-- V7__create_usuario_table.sql
CREATE TABLE tb_riplo_usuario (
    cod_usuario_usr UUID PRIMARY KEY NOT NULL,
    ldt_cadastro_usr TIMESTAMP NOT NULL,
    str_nome_usr VARCHAR(60) NOT NULL,
    str_email_usr VARCHAR(60) UNIQUE,
    str_senha_usr VARCHAR(60) NOT NULL,
    dbl_peso_usr DOUBLE PRECISION,
    int_idade_usr INTEGER,
    enm_statusconta_usr VARCHAR(255) NOT NULL,
    cod_preferencias_usr UUID,
    cod_ativacaocadastro_usr UUID NOT NULL,
    CONSTRAINT fk_preferencias FOREIGN KEY (cod_preferencias_usr) REFERENCES tb_riplo_preferenciasusuario (cod_preferencias_pfu),
    CONSTRAINT fk_ativacaocadastro FOREIGN KEY (cod_ativacaocadastro_usr) REFERENCES tb_riplo_ativacaocadastro (cod_ativacaocadastro_atc)
);

CREATE TABLE tb_riplo_usuario_metasdiarias (
    cod_usuario_usr UUID NOT NULL,
    cod_metadiaria_mtd UUID NOT NULL,
    PRIMARY KEY (cod_usuario_usr, cod_metadiaria_mtd),
    CONSTRAINT fk_usuario_metas FOREIGN KEY (cod_usuario_usr) REFERENCES tb_riplo_usuario (cod_usuario_usr) ON DELETE CASCADE,
    CONSTRAINT fk_metas_usuario FOREIGN KEY (cod_metadiaria_mtd) REFERENCES tb_riplo_metadiaria (cod_metadiaria_mtd) ON DELETE CASCADE
);

CREATE TABLE tb_riplo_usuario_conquistas (
    cod_usuario_usr UUID NOT NULL,
    cod_conquistas_cnq UUID NOT NULL,
    PRIMARY KEY (cod_usuario_usr, cod_conquistas_cnq),
    CONSTRAINT fk_usuario_conquistas FOREIGN KEY (cod_usuario_usr) REFERENCES tb_riplo_usuario (cod_usuario_usr) ON DELETE CASCADE,
    CONSTRAINT fk_conquistas_usuario FOREIGN KEY (cod_conquistas_cnq) REFERENCES tb_riplo_conquista (cod_conquista_cnq) ON DELETE CASCADE
);