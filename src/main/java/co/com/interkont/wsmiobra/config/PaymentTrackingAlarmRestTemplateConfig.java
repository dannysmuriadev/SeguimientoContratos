package co.com.interkont.wsmiobra.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Cliente HTTP para invocar el webhook de despacho de correos tras alarmas (timeouts configurables).
 */
@Configuration
public class PaymentTrackingAlarmRestTemplateConfig {

    @Bean(name = "paymentTrackingAlarmRestTemplate")
    public RestTemplate paymentTrackingAlarmRestTemplate(
            @Value("${payment.tracking.alarms.connect-timeout-ms:5000}") int connectTimeoutMs,
            @Value("${payment.tracking.alarms.read-timeout-ms:10000}") int readTimeoutMs) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(connectTimeoutMs);
        factory.setReadTimeout(readTimeoutMs);
        return new RestTemplate(factory);
    }
}
