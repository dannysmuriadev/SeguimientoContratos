package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentTrackingAlarmDispatcher {

    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentTrackingAlarmDispatcher.class);

    @Autowired
    private PaymentTrackingAlarmStrategyFactory strategyFactory;

    @Autowired
    private PaymentTrackingAlarmDispatchClient dispatchClient;

    public boolean dispatch(PaymentTrackingAlarmType type, Integer contratoId) {
        if (type == null || contratoId == null) {
            return false;
        }
        try {
            PaymentTrackingAlarmStrategy strategy = strategyFactory.getStrategy(type);
            if (strategy == null) {
                return false;
            }
            Boolean queued = strategy.execute(contratoId);
            try {
                dispatchClient.triggerDispatch(type, contratoId);
            } catch (Exception ex) {
                LOGGER.warn(
                        "Alarm dispatch webhook unexpected failure type={} contratoId={} error={}",
                        type,
                        contratoId,
                        ex.getMessage(),
                        ex);
            }
            return Boolean.TRUE.equals(queued);
        } catch (Exception e) {
            // Best-effort: no interrumpe flujo principal de negocio.
            return false;
        }
    }
}
