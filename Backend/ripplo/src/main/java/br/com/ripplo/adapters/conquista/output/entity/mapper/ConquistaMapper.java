package br.com.ripplo.adapters.conquista.output.entity.mapper;

import br.com.ripplo.adapters.conquista.output.entity.ConquistaEntity;
import br.com.ripplo.domain.conquista.models.Conquista;

import java.util.List;

public interface ConquistaMapper {

    List<ConquistaEntity> toEntityListFromDomainList(List<Conquista> conquistas);

    ConquistaEntity toEntityFromDomain(Conquista conquista);

    List<Conquista> toDomainListFromEntityList(List<ConquistaEntity> conquistas);

    Conquista toDomainFromEntity(ConquistaEntity conquista);
}
