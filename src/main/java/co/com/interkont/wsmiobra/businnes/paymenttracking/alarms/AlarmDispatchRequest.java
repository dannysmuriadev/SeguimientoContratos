package co.com.interkont.wsmiobra.businnes.paymenttracking.alarms;

public class AlarmDispatchRequest {

    private Integer contratoId;
    private String alarmType;

    public AlarmDispatchRequest() {
    }

    public AlarmDispatchRequest(Integer contratoId, String alarmType) {
        this.contratoId = contratoId;
        this.alarmType = alarmType;
    }

    public Integer getContratoId() {
        return contratoId;
    }

    public void setContratoId(Integer contratoId) {
        this.contratoId = contratoId;
    }

    public String getAlarmType() {
        return alarmType;
    }

    public void setAlarmType(String alarmType) {
        this.alarmType = alarmType;
    }
}
