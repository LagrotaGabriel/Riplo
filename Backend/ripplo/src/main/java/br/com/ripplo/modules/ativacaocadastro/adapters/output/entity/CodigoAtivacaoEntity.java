package br.com.ripplo.modules.ativacaocadastro.adapters.output.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_riplo_codigoativacao")
public class CodigoAtivacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Comment("Chave primária do código de ativação da ativação de cadastro do usuário - UUID")
    @Column(name = "cod_codigoativacao_cda", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Column(name = "ldt_datahoraemissao_cda", nullable = false, updatable = false)
    @Comment("Data e hora de emissão do código de ativação do cadastro do usuário")
    private LocalDateTime dataHoraEmissao;

    @CreationTimestamp
    @Column(name = "ldt_datahoraexpiracao_cda", nullable = false, updatable = false)
    @Comment("Data e hora de expiração do código de ativação do cadastro do usuário")
    private LocalDateTime dataHoraExpiracao;

    @Comment("Código de ativação gerado")
    @Column(name = "int_codigoativacao_cda", nullable = false, updatable = false)
    private Integer codigoAtivacao;
}