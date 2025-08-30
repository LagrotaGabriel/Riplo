package br.com.ripplo.modules.metadiaria.adapters.output.entity;

import br.com.ripplo.modules.consumo.adapters.output.entity.RegistroConsumoEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_riplo_metadiaria")
public class MetaDiariaEntity {

    @Id
    @Comment("Chave primária da meta diária do usuário - UUID")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cod_metadiaria_mtd", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Comment("Data da meta diária")
    @Column(name = "dt_data_mtd", nullable = false, updatable = false)
    private LocalDate data;

    @Comment("Quantidade alvo de água para o dia")
    @Column(name = "dbl_quantidadealvo_mtd", nullable = false)
    private Double quantidadeAlvo;

    @Comment("Quantidade atual de água consumida no dia")
    @Column(name = "dbl_quantidadeatual_mtd", nullable = false)
    private Double quantidadeAtual;

    @JoinTable(
            name = "tb_riplo_metadiaria_registrosconsumo",
            joinColumns = @JoinColumn(name = "cod_metadiaria_mtd"),
            inverseJoinColumns = @JoinColumn(name = "cod_registroconsumo_rgc")
    )
    @Comment("Registros de consumo de água do usuário")
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistroConsumoEntity> registrosConsumo = new ArrayList<>();
}