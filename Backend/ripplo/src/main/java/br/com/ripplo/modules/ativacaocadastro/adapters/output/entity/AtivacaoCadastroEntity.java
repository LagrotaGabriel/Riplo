package br.com.ripplo.modules.ativacaocadastro.adapters.output.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_riplo_ativacaocadastro")
public class AtivacaoCadastroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Comment("Chave primária da ativação de cadastro do usuário - UUID")
    @Column(name = "cod_ativacaocadastro_atc", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Column(name = "ldt_ativacaocadastro_atc")
    @Comment("Data e hora da ativação do cadastro do usuário")
    private LocalDateTime dataHoraAtivacao;

    @Column(name = "bln_ativado_atc", nullable = false)
    private Boolean isAtivado;

    @JoinTable(
            name = "tb_riplo_ativacaocadastro_codigosativacao",
            joinColumns = @JoinColumn(name = "cod_ativacaocadastro_atc"),
            inverseJoinColumns = @JoinColumn(name = "cod_codigoativacao_cda")
    )
    @Comment("Códigos de ativação associados à ativação de cadastro")
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CodigoAtivacaoEntity> codigosAtivacao = new ArrayList<>();
}