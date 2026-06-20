package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

public interface PaymentTrackingAlarmStrategy {

    PaymentTrackingAlarmType getType();

    Boolean execute(Integer contratoId);
}
