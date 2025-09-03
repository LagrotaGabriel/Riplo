package br.com.ripplo.modules.conquista.adapters.output.entity.mapper;

import br.com.ripplo.modules.conquista.adapters.output.entity.ConquistaEntity;
import br.com.ripplo.modules.conquista.domain.models.Conquista;

import java.util.List;

public interface ConquistaMapper {

    List<ConquistaEntity> toEntityListFromDomainList(List<Conquista> conquistas);

    ConquistaEntity toEntityFromDomain(Conquista conquista);
}
