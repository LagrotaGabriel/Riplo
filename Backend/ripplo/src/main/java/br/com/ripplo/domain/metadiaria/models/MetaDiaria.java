package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MetaDiaria {

    private UUID id;
    private LocalDate data;
    private Double quantidadeAlvo;
    private Double quantidadeAtual;
    private List<RegistroConsumo> registrosConsumo = new ArrayList<>();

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

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Double getQuantidadeAlvo() {
        return quantidadeAlvo;
    }

    public void setQuantidadeAlvo(Double quantidadeAlvo) {
        this.quantidadeAlvo = quantidadeAlvo;
    }

    public Double getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(Double quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public List<RegistroConsumo> getRegistrosConsumo() {
        return registrosConsumo;
    }

    public void setRegistrosConsumo(List<RegistroConsumo> registrosConsumo) {
        this.registrosConsumo = registrosConsumo;
    }
}