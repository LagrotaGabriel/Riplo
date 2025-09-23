package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.Consumo;
import br.com.ripplo.domain.usuario.models.PreferenciasUsuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MetaDiaria {

    private final UUID id;
    private final LocalDate data;
    private final Double quantidadeAlvo;
    private Double quantidadeAtual;
    private final List<Consumo> consumos;

    public MetaDiaria(UUID id,
                      LocalDate data,
                      Double quantidadeAlvo,
                      Double quantidadeAtual,
                      List<Consumo> consumos) {

        this.id = id;
        this.data = data;
        this.quantidadeAlvo = quantidadeAlvo;
        this.quantidadeAtual = quantidadeAtual;
        this.consumos = consumos != null ? new ArrayList<>(consumos) : new ArrayList<>();
    }

    public MetaDiaria(PreferenciasUsuario preferenciasUsuario) {

        this.id = null;
        this.data = LocalDate.now();
        this.quantidadeAlvo = preferenciasUsuario.getMetaDiariaSugerida();
        this.quantidadeAtual = 0.0;
        this.consumos = new ArrayList<>();
    }

    public void adicionaRegistroConsumo(Consumo consumo) {
        setQuantidadeAtual(getQuantidadeAtual() + consumo.getQuantidadeConsumida());
        this.consumos.add(consumo);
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

    public void setQuantidadeAtual(Double quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public List<Consumo> getConsumos() {
        return consumos;
    }
}