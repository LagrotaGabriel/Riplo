package br.com.ripplo.modules.email.services.impl.utils;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailServiceUtil {

    @Value("${SES_ACCESS}")
    public String sesAccessKey;

    @Value("${SES_SECRET}")
    public String sesSecretKey;

    public AWSCredentialsProvider obtemCredenciaisAwsSes() {

        return new AWSCredentialsProvider() {

            @Override
            public void refresh() {
                // Nao ha implementacao deste metodo
            }

            @Override
            public AWSCredentials getCredentials() {
                return new AWSCredentials() {
                    @Override
                    public String getAWSSecretKey() {
                        return sesSecretKey;
                    }

                    @Override
                    public String getAWSAccessKeyId() {
                        return sesAccessKey;
                    }
                };
            }
        };
    }

    public AmazonSimpleEmailService obtemClientAwsSes() {

        return AmazonSimpleEmailServiceClientBuilder.standard()
                .withCredentials(obtemCredenciaisAwsSes())
                .withRegion(Regions.US_EAST_1)
                .build();
    }

}
