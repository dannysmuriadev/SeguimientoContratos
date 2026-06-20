package co.com.interkont.wsmiobra.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Cliente HTTP para invocar el visor BIRT desde el backend (timeouts configurables).
 */
@Configuration
public class PaymentTrackingBirtRestTemplateConfig {

    @Bean(name = "paymentTrackingBirtRestTemplate")
    public RestTemplate paymentTrackingBirtRestTemplate(
            @Value("${payment.tracking.birt.connect-timeout-ms:15000}") int connectTimeoutMs,
            @Value("${payment.tracking.birt.read-timeout-ms:120000}") int readTimeoutMs) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(connectTimeoutMs);
        factory.setReadTimeout(readTimeoutMs);
        return new RestTemplate(factory);
    }
}
