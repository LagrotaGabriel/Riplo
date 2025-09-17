package br.com.ripplo.domain.email.services.impl;

import br.com.ripplo.domain.email.exception.EmailException;
import br.com.ripplo.domain.email.services.impl.utils.EmailServiceUtil;
import br.com.ripplo.domain.email.utils.GeradorBodyHtmlEmail;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.model.SendEmailRequest;
import com.amazonaws.services.simpleemail.model.SendEmailResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Service: EmailServiceImpl")
class EmailServiceImplTest {

    private EmailServiceImpl emailService;

    @Mock
    private AmazonSimpleEmailService amazonSimpleEmailService;

    @Mock
    private GeradorBodyHtmlEmail geradorBodyHtmlEmail;

    @Mock
    private EmailServiceUtil emailServiceUtil;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);
        emailService = new EmailServiceImpl(emailServiceUtil, geradorBodyHtmlEmail);
        ReflectionTestUtils.setField(emailService, "enderecoEmailSes", "test@ripplo.com");
    }

    @Test
    @DisplayName("Deve enviar email de ativação de conta com sucesso")
    void deveEnviarEmailAtivacaoContaComSucesso() {

        // Dados de entrada
        String nome = "Gabriel";
        String email = "gabriel@teste.com";
        Integer codigoRedefinicao = 123456;

        // Mockando comportamento
        when(emailServiceUtil.obtemClientAwsSes()).thenReturn(amazonSimpleEmailService);
        when(geradorBodyHtmlEmail.geraBodyParaAtivacaoDeConta(nome, codigoRedefinicao))
                .thenReturn("<html>Body HTML</html>");
        when(amazonSimpleEmailService.sendEmail(any(SendEmailRequest.class)))
                .thenReturn(new SendEmailResult());

        // Ação
        assertDoesNotThrow(() -> emailService.enviarEmailAtivacaoConta(nome, email, codigoRedefinicao));

        // Verificações
        verify(emailServiceUtil).obtemClientAwsSes();
        verify(geradorBodyHtmlEmail).geraBodyParaAtivacaoDeConta(nome, codigoRedefinicao);
        verify(amazonSimpleEmailService).sendEmail(any(SendEmailRequest.class));
    }

    @Test
    @DisplayName("Deve lançar EmailException ao ocorrer erro no envio do email")
    void deveLancarEmailExceptionAoOcorrerErroNoEnvioDoEmail() {

        // Dados de entrada
        String nome = "Gabriel";
        String email = "gabriel@teste.com";
        Integer codigoRedefinicao = 123456;

        // Mockando comportamento
        when(emailServiceUtil.obtemClientAwsSes()).thenReturn(amazonSimpleEmailService);
        when(geradorBodyHtmlEmail.geraBodyParaAtivacaoDeConta(nome, codigoRedefinicao))
                .thenReturn("<html>Body HTML</html>");
        doThrow(new RuntimeException("Erro no envio")).when(amazonSimpleEmailService)
                .sendEmail(any(SendEmailRequest.class));

        // Ação e Verificação
        EmailException exception = assertThrows(EmailException.class,
                () -> emailService.enviarEmailAtivacaoConta(nome, email, codigoRedefinicao),
                "Deveria lançar EmailException");

        assertEquals("Ocorreu um erro durante a tentativa de envio de e-mail de ativacao de conta", exception.getMessage());
        verify(emailServiceUtil).obtemClientAwsSes();
        verify(geradorBodyHtmlEmail).geraBodyParaAtivacaoDeConta(nome, codigoRedefinicao);
        verify(amazonSimpleEmailService).sendEmail(any(SendEmailRequest.class));
    }
}