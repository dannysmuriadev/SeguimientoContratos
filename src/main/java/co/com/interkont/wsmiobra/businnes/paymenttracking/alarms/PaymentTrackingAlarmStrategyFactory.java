package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentTrackingAlarmStrategyFactory {

    private final Map<PaymentTrackingAlarmType, PaymentTrackingAlarmStrategy> strategyByType = new HashMap<PaymentTrackingAlarmType, PaymentTrackingAlarmStrategy>();

    @Autowired
    public PaymentTrackingAlarmStrategyFactory(List<PaymentTrackingAlarmStrategy> strategies) {
        if (strategies == null) {
            return;
        }
        for (PaymentTrackingAlarmStrategy strategy : strategies) {
            if (strategy == null || strategy.getType() == null) {
                continue;
            }
            strategyByType.put(strategy.getType(), strategy);
        }
    }

    public PaymentTrackingAlarmStrategy getStrategy(PaymentTrackingAlarmType type) {
        return strategyByType.get(type);
    }
}
