package br.com.ripplo.adapters.usuario.output.repository.jpa;

import br.com.ripplo.adapters.consumo.input.dto.request.enums.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, UUID> {

    Optional<UsuarioEntity> findByEmail(String email);

    Boolean existsByEmail(String email);

    @Query("SELECT c FROM ConsumoEntity c " +
            "JOIN MetaDiariaEntity m ON c MEMBER OF m.consumos " +
            "JOIN UsuarioEntity u ON m MEMBER OF u.metasDiarias " +
            "WHERE u.id = :idUsuario " +
            "AND (:filtro = 'DIA' AND c.dataHoraCadastro >= :inicioDia) " +
            "OR (:filtro = 'SEMANA' AND c.dataHoraCadastro >= :inicioSemana) " +
            "OR (:filtro = 'MES' AND c.dataHoraCadastro >= :inicioMes)")
    List<ConsumoEntity> findConsumosByUsuarioAndFiltro(
            @Param("idUsuario") UUID idUsuario,
            @Param("filtro") String filtro,
            @Param("inicioDia") LocalDateTime inicioDia,
            @Param("inicioSemana") LocalDateTime inicioSemana,
            @Param("inicioMes") LocalDateTime inicioMes
    );
}
