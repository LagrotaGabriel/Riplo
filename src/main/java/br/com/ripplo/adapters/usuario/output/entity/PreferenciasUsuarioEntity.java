package br.com.ripplo.adapters.usuario.output.entity;

import br.com.ripplo.adapters.usuario.output.entity.enums.AtividadeFisicaEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.SexoEnum;
import br.com.ripplo.adapters.usuario.output.entity.enums.UnidadeMedidaLiquidoEnum;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_riplo_preferenciasusuario")
public class PreferenciasUsuarioEntity {

    @Id
    @Comment("Chave primária das preferências do usuário - UUID")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cod_preferencias_pfu", nullable = false, updatable = false)
    private UUID id;

    @Comment("Hora de acordar do usuário")
    @Column(name = "str_horainiciodia_pfu", nullable = false)
    private String horaInicioDia;

    @Comment("Hora de dormir do usuário")
    @Column(name = "str_horaterminodia_pfu", nullable = false)
    private String horaTerminoDia;

    @Comment("Peso do usuário")
    @Column(name = "dbl_peso_pfu", nullable = false)
    private Double peso;

    @Comment("Idade do usuário")
    @Column(name = "int_idade_pfu", nullable = false)
    private Integer idade;

    @Comment("Meta diária sugerida para o usuário")
    @Column(name = "dbl_metadiariasugerida_pfu", nullable = false)
    private Double metaDiariaSugerida;

    @Enumerated(EnumType.STRING)
    @Comment("Sexo biológico do usuário")
    @Column(name = "enm_sexo_pfu", nullable = false)
    private SexoEnum sexo;

    @Enumerated(EnumType.STRING)
    @Comment("Nível de atividade física do usuário")
    @Column(name = "enm_atividadefisica_pfu", nullable = false)
    private AtividadeFisicaEnum atividadeFisica;

    @Enumerated(EnumType.STRING)
    @Comment("Unidade de medida de líquido preferida pelo usuário")
    @Column(name = "enm_unidademedidaliquido_pfu", nullable = false)
    private UnidadeMedidaLiquidoEnum unidadeMedidaLiquido;
}