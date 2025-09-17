package br.com.ripplo.domain.email.services;

public interface EmailService {

    void enviarEmailAtivacaoConta(
            String nome,
            String email,
            Integer codigoRedefinicao
    );
}