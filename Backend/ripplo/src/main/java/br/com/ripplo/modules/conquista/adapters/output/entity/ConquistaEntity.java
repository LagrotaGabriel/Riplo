package br.com.ripplo.modules.conquista.adapters.output.entity;

import br.com.ripplo.modules.conquista.adapters.output.entity.enums.TipoConquistaEnum;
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
@Table(name = "tb_riplo_conquista")
public class ConquistaEntity {

    @Id
    @Comment("Chave primária da conquista - UUID")
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cod_conquista_cnq", nullable = false, updatable = false)
    private UUID id;

    @CreationTimestamp
    @Comment("Data e hora de obtenção da conquista")
    @Column(name = "ldt_obtencao_cnq", nullable = false, updatable = false)
    private LocalDateTime dataHoraObtencao;

    @Enumerated(EnumType.STRING)
    @Comment("Tipo da conquista")
    @Column(name = "enm_tipoconquista_cnq", nullable = false)
    private TipoConquistaEnum tipoConquista;
}