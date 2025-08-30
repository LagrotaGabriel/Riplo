package br.com.ripplo.modules.usuario.adapters.output.entity;

import br.com.ripplo.modules.usuario.domain.models.PreferenciasUsuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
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

    @JoinTable(
            name = "tb_riplo_usuario_preferencias",
            joinColumns = @JoinColumn(name = "cod_usuario_usr"),
            inverseJoinColumns = @JoinColumn(name = "cod_preferencias_pfr")
    )
    @Comment("Preferências do usuário")
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PreferenciasUsuario> preferencias = new ArrayList<>();
}