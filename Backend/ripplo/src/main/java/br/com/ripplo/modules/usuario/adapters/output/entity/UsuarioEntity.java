package br.com.ripplo.modules.usuario.adapters.output.entity;

import br.com.ripplo.modules.ativacaocadastro.adapters.output.entity.AtivacaoCadastroEntity;
import br.com.ripplo.modules.conquista.adapters.output.entity.ConquistaEntity;
import br.com.ripplo.modules.metadiaria.adapters.output.entity.MetaDiariaEntity;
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
@Table(name = "tb_riplo_usuario")
public class UsuarioEntity {

    @Id
    @Comment("Chave primária do usuário - UUID")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cod_usuario_usr", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Comment("Data e hora de cadastro do usuário")
    @Column(name = "ldt_cadastro_usr", nullable = false, updatable = false)
    private LocalDateTime dataHoraCadastro;

    @Comment("Nome do usuário")
    @Column(name = "str_nome_usr", length = 60, nullable = false)
    private String nome;

    @Comment("E-mail do usuário")
    @Column(name = "str_email_usr", length = 60, unique = true)
    private String email;

    @Comment("Senha do usuário")
    @Column(name = "str_senha_usr", length = 60, nullable = false)
    private String password;

    @Comment("Peso do usuário")
    @Column(name = "dbl_peso_usr", nullable = false)
    private Double peso;

    @Comment("Idade do usuário")
    @Column(name = "int_idade_usr", nullable = false)
    private Integer idade;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_preferencias_usr", nullable = false)
    private PreferenciasUsuarioEntity preferencias;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_ativacaocadastro_usr", nullable = false)
    private AtivacaoCadastroEntity ativacaoCadastro;

    @JoinTable(
            name = "tb_riplo_usuario_metasdiarias",
            joinColumns = @JoinColumn(name = "cod_usuario_usr"),
            inverseJoinColumns = @JoinColumn(name = "cod_metadiaria_mtd")
    )
    @Comment("Metas diárias do usuário")
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MetaDiariaEntity> metasDiarias = new ArrayList<>();

    @JoinTable(
            name = "tb_riplo_usuario_conquistas",
            joinColumns = @JoinColumn(name = "cod_usuario_usr"),
            inverseJoinColumns = @JoinColumn(name = "cod_conquistas_cnq")
    )
    @Comment("Conquistas do usuário")
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConquistaEntity> conquistas = new ArrayList<>();
}