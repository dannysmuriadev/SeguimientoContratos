package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class Alarm34SupervisorStrategy implements PaymentTrackingAlarmStrategy {

    @Autowired
    private PaymentTrackingReportService reportService;

    @Override
    public PaymentTrackingAlarmType getType() {
        return PaymentTrackingAlarmType.SUPERVISOR_34;
    }

    @Override
    public Boolean execute(Integer contratoId) {
        return reportService.executeAlarm34(contratoId);
    }
}
