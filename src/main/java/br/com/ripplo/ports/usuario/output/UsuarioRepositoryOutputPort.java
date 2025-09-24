package br.com.ripplo.ports.usuario.output;

import br.com.ripplo.adapters.consumo.input.dto.request.historico.FiltroHistoricoConsumoEnum;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.usuario.models.Usuario;

import java.util.List;
import java.util.UUID;

public interface UsuarioRepositoryOutputPort {

    Usuario realizaPersistencia(Usuario usuario);

    Boolean verificaSeExiste(String email);

    Usuario obtemUsuarioPorEmail(String email);

    Usuario obtemUsuarioPorId(UUID id);

    List<Consumo> obtemConsumosDoUsuario(
            UUID idUsuario,
            FiltroHistoricoConsumoEnum filtroHistoricoConsumoEnum
    );
}