package br.com.ripplo.domain.email.services.impl;

import br.com.ripplo.domain.email.exception.EmailException;
import br.com.ripplo.domain.email.services.EmailService;
import br.com.ripplo.domain.email.services.impl.utils.EmailServiceUtil;
import br.com.ripplo.domain.email.utils.ConstantesEmail;
import br.com.ripplo.domain.email.utils.GeradorBodyHtmlEmail;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    @Value("${EMAIL_RIPLO_SES}")
    String enderecoEmailSes;

    private static final String RIPLO_SOURCE = "Riplo <";

    private final EmailServiceUtil emailServiceUtil;
    private final GeradorBodyHtmlEmail geradorBodyHtmlEmail;

    @Async
    @Override
    public void enviarEmailAtivacaoConta(String nome,
                                         String email,
                                         Integer codigoRedefinicao) {

        try {

            AmazonSimpleEmailService client = emailServiceUtil.obtemClientAwsSes();

            SendEmailRequest request = new SendEmailRequest()
                    .withDestination(
                            new Destination().withToAddresses(email))
                    .withMessage(new Message()
                            .withBody(new Body()
                                    .withHtml(new Content()
                                            .withCharset(ConstantesEmail.UTF_8).withData(geradorBodyHtmlEmail.
                                                    geraBodyParaAtivacaoDeConta(nome, codigoRedefinicao)))
                                    .withText(new Content()
                                            .withCharset(ConstantesEmail.UTF_8).withData("Ativacao de conta Riplo")))
                            .withSubject(new Content()
                                    .withCharset(ConstantesEmail.UTF_8).withData("Ativacao de conta Riplo")))
                    .withSource(RIPLO_SOURCE + enderecoEmailSes + ">");

            client.sendEmail(request);
        } catch (Exception ex) {
            log.error("Ocorreu um erro no envio do e-mail de ativacao de conta: {}", ex.getMessage());
            throw new EmailException("Ocorreu um erro durante a tentativa de envio de e-mail de ativacao de conta");
        }
    }
}