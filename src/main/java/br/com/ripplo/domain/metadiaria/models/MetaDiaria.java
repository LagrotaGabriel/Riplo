package br.com.ripplo.domain.metadiaria.models;

import br.com.ripplo.domain.consumo.models.RegistroConsumo;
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
        this.registrosConsumo = registrosConsumo != null ? new ArrayList<>(registrosConsumo) : new ArrayList<>();
    }

    public MetaDiaria(PreferenciasUsuario preferenciasUsuario) {

        this.id = null;
        this.data = LocalDate.now();
        this.quantidadeAlvo = preferenciasUsuario.getMetaDiariaSugerida();
        this.quantidadeAtual = 0.0;
        this.registrosConsumo = new ArrayList<>();
    }

    public void adicionaRegistroConsumo(RegistroConsumo registroConsumo) {
        setQuantidadeAtual(getQuantidadeAtual() + registroConsumo.getQuantidadeConsumida());
        this.registrosConsumo.add(registroConsumo);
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

    public List<RegistroConsumo> getRegistrosConsumo() {
        return registrosConsumo;
    }
}