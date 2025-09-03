package br.com.ripplo.modules.email.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class GeradorBodyHtmlEmail {


    public String geraBodyParaAtivacaoDeConta(String nomeUsuario,
                                              Integer codigoRedefinicao) {

        return ConstantesEmail.geraHeadHtmEmail("Ativação de conta") +
                ConstantesEmail.ABERTURA_CONTEUDO +
                ConstantesEmail.geraTituloEmail("Ativação de conta") +
                ConstantesEmail.geraSaudacoesEmailComNomeDoCliente(nomeUsuario) +
                "        <p>Recebemos uma solicitação para ativar a sua conta na Riplo.</p>\n" +
                "        <p>Use o código a seguir para concluir a ativação da sua conta:</p>\n" +
                "        <h2 style=\"text-align: center; font-size: 24px; margin-bottom: 20px;\">" + codigoRedefinicao + "</h2>\n" +
                "        <p class=\"footer\">Este é um e-mail automático, por favor, não responda a este e-mail. Para mais informações, entre em contato conosco através do nosso site.</p>\n" +
                ConstantesEmail.FECHAMENTO_CONTEUDO;
    }
}
