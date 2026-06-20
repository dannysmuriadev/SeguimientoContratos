package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class PaymentTrackingAlarmDispatchClient {

    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentTrackingAlarmDispatchClient.class);

    @Autowired
    @Qualifier("paymentTrackingAlarmRestTemplate")
    private RestTemplate restTemplate;

    @Value("${app.endpoint.url_alarmas}")
    private String alarmsBaseUrl;

    @Value("${app.endpoint.url_alarmas.dispatch-path}")
    private String dispatchPath;

    @Value("${seguridad.autenticacion.header:X-API-KEY}")
    private String authHeaderName;

    @Value("${seguridad.autenticacion.secreto:}")
    private String authSecret;

    public AlarmDispatchResult triggerDispatch(PaymentTrackingAlarmType alarmType, Integer contratoId) {
        long startedAt = System.currentTimeMillis();
        AlarmDispatchResult result = new AlarmDispatchResult();
        result.setInvoked(false);
        result.setSkipped(false);
        result.setSuccess(false);

        if (isBlank(alarmsBaseUrl)) {
            result.setSkipped(true);
            result.setDurationMs(System.currentTimeMillis() - startedAt);
            LOGGER.warn(
                    "Alarm dispatch webhook skipped: app.endpoint.url_alarmas is not configured alarmType={} contratoId={}",
                    alarmType,
                    contratoId);
            return result;
        }

        result.setInvoked(true);
        try {
            String url = buildDispatchUrl(alarmType, contratoId);
            HttpHeaders headers = new HttpHeaders();
            if (!isBlank(authHeaderName) && !isBlank(authSecret)) {
                headers.set(authHeaderName, authSecret);
            }

            HttpEntity<Void> requestEntity = new HttpEntity<Void>(headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, requestEntity, String.class);

            int statusCode = response.getStatusCodeValue();
            result.setHttpStatus(Integer.valueOf(statusCode));
            result.setSuccess(response.getStatusCode().is2xxSuccessful());
            result.setDurationMs(System.currentTimeMillis() - startedAt);

            if (result.isSuccess()) {
                LOGGER.info(
                        "Alarm dispatch webhook success alarmType={} contratoId={} httpStatus={} durationMs={}",
                        alarmType,
                        contratoId,
                        statusCode,
                        result.getDurationMs());
            } else {
                result.setErrorMessage("HTTP " + statusCode);
                LOGGER.warn(
                        "Alarm dispatch webhook failed alarmType={} contratoId={} httpStatus={} durationMs={}",
                        alarmType,
                        contratoId,
                        statusCode,
                        result.getDurationMs());
            }
        } catch (RestClientException ex) {
            result.setSuccess(false);
            result.setErrorMessage(ex.getMessage());
            result.setDurationMs(System.currentTimeMillis() - startedAt);
            LOGGER.warn(
                    "Alarm dispatch webhook error alarmType={} contratoId={} durationMs={} error={}",
                    alarmType,
                    contratoId,
                    result.getDurationMs(),
                    ex.getMessage());
        }

        return result;
    }

    private String buildDispatchUrl(PaymentTrackingAlarmType alarmType, Integer contratoId) {
        String normalizedPath = dispatchPath == null ? "" : dispatchPath.trim();
        while (normalizedPath.startsWith("/")) {
            normalizedPath = normalizedPath.substring(1);
        }
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(alarmsBaseUrl.trim())
                .path(normalizedPath);
        if (contratoId != null) {
            builder.queryParam("contratoId", contratoId);
        }
        if (alarmType != null) {
            builder.queryParam("alarmType", alarmType.name());
        }
        return builder.build(true).toUriString();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
