package br.com.ripplo.adapters.consumo.output.entity.mapper.impl;

import br.com.ripplo.adapters.consumo.input.dto.request.cadastro.RegistrarConsumoInputRequest;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.ConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.historico.HistoricoConsumoInputResponse;
import br.com.ripplo.adapters.consumo.input.dto.response.cadastro.RegistrarConsumoInputResponse;
import br.com.ripplo.adapters.consumo.output.entity.ConsumoEntity;
import br.com.ripplo.adapters.consumo.output.entity.mapper.ConsumoMapper;
import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.metadiaria.models.MetaDiaria;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Component
public class ConsumoMapperImpl implements ConsumoMapper {

    @Override
    public List<ConsumoEntity> toEntityFromDomainList(List<Consumo> consumos) {

        if (consumos == null) return null;

        return consumos.stream()
                .map(this::toEntityFromDomain)
                .toList();
    }

    @Override
    public ConsumoEntity toEntityFromDomain(Consumo consumo) {

        if (consumo == null) return null;

        return new ConsumoEntity(
                consumo.getId(),
                consumo.getDataHoraCadastro(),
                consumo.getQuantidadeConsumida()
        );
    }

    @Override
    public List<Consumo> toDomainListFromEntityList(List<ConsumoEntity> consumos) {

        if (consumos == null) return null;

        return consumos.stream()
                .map(this::toDomainFromEntity)
                .toList();
    }

    @Override
    public Consumo toDomainFromEntity(ConsumoEntity consumoEntity) {

        if (consumoEntity == null) return null;

        return new Consumo(
                consumoEntity.getId(),
                consumoEntity.getDataHoraCadastro(),
                consumoEntity.getQuantidadeConsumida()
        );
    }

    @Override
    public Consumo toDomainFromRegistrarConsumoInputRequest(RegistrarConsumoInputRequest registrarConsumoInputRequest) {

        if (registrarConsumoInputRequest == null) return null;

        return new Consumo(
                null,
                LocalDateTime.now(),
                registrarConsumoInputRequest.quantidadeConsumida()
        );
    }

    @Override
    public RegistrarConsumoInputResponse toRegistrarConsumoInputResponseFromDomain(Consumo consumo,
                                                                                   MetaDiaria metaDiaria) {

        if (metaDiaria == null) return null;

        double quantidadeRestante =
                (metaDiaria.getQuantidadeAlvo() - metaDiaria.getQuantidadeAtual()) < 0
                        ? 0
                        : (metaDiaria.getQuantidadeAlvo() - metaDiaria.getQuantidadeAtual());

        Double percentualAtingido =
                (((metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100) > 100)
                        ? 100
                        : ((metaDiaria.getQuantidadeAtual() / metaDiaria.getQuantidadeAlvo()) * 100);

        return new RegistrarConsumoInputResponse(
                metaDiaria.getQuantidadeAlvo(),
                consumo.getQuantidadeConsumida(),
                metaDiaria.getQuantidadeAtual(),
                quantidadeRestante,
                percentualAtingido,
                (quantidadeRestante <= 0)
        );
    }

    @Override
    public HistoricoConsumoInputResponse toHistoricoConsumoInputResponseFromDomain(List<Consumo> consumos) {

        if (consumos == null || consumos.isEmpty())
            return new HistoricoConsumoInputResponse(0, List.of());

        List<ConsumoInputResponse> consumosInputResponse =
                consumos.stream()
                        .map(consumo -> new ConsumoInputResponse(
                                consumo.getDataHoraCadastro().toString(),
                                consumo.getQuantidadeConsumida()
                        )).toList();

        // Ordenar os consumos pela data de cadastro (mais recente primeiro)
        List<LocalDate> datasOrdenadas =
                consumos.stream()
                        .map(consumo -> consumo.getDataHoraCadastro().toLocalDate())
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .toList();

        // Calcular dias consecutivos considerando o dia atual
        LocalDate hoje = LocalDate.now();
        int diasConsecutivos = datasOrdenadas.contains(hoje) ? 1 : 0;

        for (int i = 0; i < datasOrdenadas.size() - 1; i++) {
            if (datasOrdenadas.get(i).minusDays(1).equals(datasOrdenadas.get(i + 1))) {
                diasConsecutivos++;
            } else {
                break;
            }
        }

        return new HistoricoConsumoInputResponse(diasConsecutivos, consumosInputResponse);
    }
}