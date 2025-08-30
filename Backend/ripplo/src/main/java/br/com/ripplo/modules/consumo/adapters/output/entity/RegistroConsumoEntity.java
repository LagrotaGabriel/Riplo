package br.com.ripplo.modules.consumo.adapters.output.entity;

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
@Table(name = "tb_riplo_registroconsumo")
public class RegistroConsumoEntity {

    @Id
    @Comment("Chave primária do registro de consumo de água do usuário - UUID")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cod_registroconsumo_rgc", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Comment("Data e hora de cadastro do consumo de água do usuário")
    @Column(name = "ldt_datahoracadastro_rgc", nullable = false, updatable = false)
    private LocalDateTime dataHoraCadastro;

    @Comment("Quantidade de água consumida")
    @Column(name = "dbl_quantidadeconsumida_rgc", nullable = false)
    private Double quantidadeConsumida;
}