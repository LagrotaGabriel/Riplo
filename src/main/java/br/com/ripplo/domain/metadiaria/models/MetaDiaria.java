package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class MetaDiaria {

    private final UUID id;
    private final LocalDate data;
    private final Double quantidadeAlvo;
    private final Double quantidadeAtual;
    private final List<RegistroConsumo> registrosConsumo;

    public MetaDiaria(UUID id,
                      LocalDate data,
                      Double quantidadeAlvo,
                      Double quantidadeAtual,
                      List<RegistroConsumo> registrosConsumo) {

        this.id = id;
        this.data = data;
        this.quantidadeAlvo = quantidadeAlvo;
        this.quantidadeAtual = quantidadeAtual;
        this.registrosConsumo = registrosConsumo;
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public Double getQuantidadeAlvo() {
        return quantidadeAlvo;
    }

    public Double getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public List<RegistroConsumo> getRegistrosConsumo() {
        return registrosConsumo;
    }
}