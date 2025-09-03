package br.com.ripplo.modules.email.services;

public interface EmailService {

    void enviarEmailAtivacaoConta(
            String nome,
            String email,
            Integer codigoRedefinicao
    );
}