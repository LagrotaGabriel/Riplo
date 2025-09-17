package br.com.ripplo.domain.email.services.impl.utils;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Utils: EmailServiceUtil")
class EmailServiceUtilTest {

    private EmailServiceUtil emailServiceUtil;

    @BeforeEach
    void setUp() {
        emailServiceUtil = new EmailServiceUtil();
        ReflectionTestUtils.setField(emailServiceUtil, "sesAccessKey", "test-access-key");
        ReflectionTestUtils.setField(emailServiceUtil, "sesSecretKey", "test-secret-key");
    }

    @Test
    @DisplayName("Deve obter credenciais AWS SES corretamente")
    void deveObterCredenciaisAwsSesCorretamente() {

        AWSCredentialsProvider credentialsProvider = emailServiceUtil.obtemCredenciaisAwsSes();
        AWSCredentials credentials = credentialsProvider.getCredentials();

        assertNotNull(credentials, "As credenciais não devem ser nulas");
        assertEquals("test-access-key", credentials.getAWSAccessKeyId(), "A chave de acesso deve ser 'test-access-key'");
        assertEquals("test-secret-key", credentials.getAWSSecretKey(), "A chave secreta deve ser 'test-secret-key'");
    }

    @Test
    @DisplayName("Deve obter cliente AWS SES corretamente")
    void deveObterClienteAwsSesCorretamente() {

        try (MockedStatic<AmazonSimpleEmailServiceClientBuilder> mockedBuilder = Mockito.mockStatic(AmazonSimpleEmailServiceClientBuilder.class)) {

            AmazonSimpleEmailServiceClientBuilder builderMock = mock(AmazonSimpleEmailServiceClientBuilder.class);
            AmazonSimpleEmailService clientMock = mock(AmazonSimpleEmailService.class);

            // Configurando o comportamento do mock
            mockedBuilder.when(AmazonSimpleEmailServiceClientBuilder::standard).thenReturn(builderMock);
            when(builderMock.withCredentials(any())).thenReturn(builderMock);
            when(builderMock.withRegion(any(com.amazonaws.regions.Regions.class))).thenReturn(builderMock);
            when(builderMock.build()).thenReturn(clientMock);

            // Executando o método a ser testado
            AmazonSimpleEmailService client = emailServiceUtil.obtemClientAwsSes();

            // Verificações
            assertNotNull(client, "O cliente AWS SES não deve ser nulo");
            verify(builderMock).withCredentials(any());
            verify(builderMock).withRegion(com.amazonaws.regions.Regions.US_EAST_1);
            verify(builderMock).build();
        }
    }
}