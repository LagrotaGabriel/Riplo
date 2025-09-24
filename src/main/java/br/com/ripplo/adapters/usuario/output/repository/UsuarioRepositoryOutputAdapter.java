package br.com.ripplo.adapters.usuario.output.repository;

import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.adapters.usuario.output.entity.UsuarioEntity;
import br.com.ripplo.adapters.usuario.output.entity.mapper.UsuarioMapper;
import br.com.ripplo.adapters.usuario.output.repository.jpa.UsuarioJpaRepository;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.usuario.exception.UsuarioNaoEncontradoException;
import br.com.ripplo.domain.usuario.models.Usuario;
import br.com.ripplo.ports.usuario.output.UsuarioRepositoryOutputPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Repository
public class UsuarioRepositoryOutputAdapter implements UsuarioRepositoryOutputPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;
    private final ConsumoMapper consumoMapper;

    public UsuarioRepositoryOutputAdapter(UsuarioJpaRepository usuarioJpaRepository,
                                          UsuarioMapper usuarioMapper,
                                          ConsumoMapper consumoMapper) {

        this.usuarioJpaRepository = usuarioJpaRepository;
        this.usuarioMapper = usuarioMapper;
        this.consumoMapper = consumoMapper;
    }

    @Override
    public Usuario realizaPersistencia(Usuario usuario) {
        UsuarioEntity usuarioEntity = usuarioMapper.toEntityFromDomain(usuario);
        return usuarioMapper.toDomainFromEntity(usuarioJpaRepository.save(usuarioEntity));
    }

    @Override
    public Boolean verificaSeExiste(String email) {
        return usuarioJpaRepository.existsByEmail(
                email
        );
    }

    @Override
    public Usuario obtemUsuarioPorEmail(String email) {

        UsuarioEntity usuarioEntity =
                usuarioJpaRepository.findByEmail(email)
                        .orElseThrow(() -> {
                            log.error("Usuário não encontrado para o e-mail: {}", email);
                            return new UsuarioNaoEncontradoException("Usuário não encontrado para o e-mail fornecido.");
                        });

        return usuarioMapper.toDomainFromEntity(usuarioEntity);
    }

    @Override
    public Usuario obtemUsuarioPorId(UUID id) {

        UsuarioEntity usuarioEntity =
                usuarioJpaRepository.findById(id)
                        .orElseThrow(() -> {
                            log.error("Usuário não encontrado para o id: {}", id);
                            return new UsuarioNaoEncontradoException("Usuário não encontrado para o id fornecido.");
                        });

        return usuarioMapper.toDomainFromEntity(usuarioEntity);
    }

    @Override
    public List<Consumo> obtemConsumosDoUsuario(UUID idUsuario,
                                                FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum) {

        LocalDateTime inicioDia = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime inicioSemana = inicioDia.minusDays(inicioDia.getDayOfWeek().getValue() - 1);
        LocalDateTime inicioMes = inicioDia.withDayOfMonth(1);

        List<ConsumoEntity> consumoEntities =
                usuarioJpaRepository.findConsumosByUsuarioAndFiltro(
                        idUsuario,
                        filtroHistoricoConsumoEnum.toString(),
                        inicioDia,
                        inicioSemana,
                        inicioMes
                );

        return consumoEntities.stream()
                .map(consumoMapper::toDomainFromEntity)
                .toList();
    }
}