package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class Alarm32ContractorStrategy implements PaymentTrackingAlarmStrategy {

    @Autowired
    private PaymentTrackingReportService reportService;

    @Override
    public PaymentTrackingAlarmType getType() {
        return PaymentTrackingAlarmType.CONTRACTOR_32;
    }

    @Override
    public Boolean execute(Integer contratoId) {
        return reportService.executeAlarm32(contratoId);
    }
}
