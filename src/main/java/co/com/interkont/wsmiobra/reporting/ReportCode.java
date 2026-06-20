package co.com.interkont.wsmiobra.reporting;

/**
 * Códigos de reporte soportados por el módulo document-reports.
 * Registrar aquí cada código nuevo para documentación y validaciones opcionales.
 */
public enum ReportCode {

    /** Reporte Contratista homologado BIRT; {@code businessKey} = {@code payment_tracking_reports.id}. */
    REPORTE_CONTRATISTA("REPORTE_CONTRATISTA"),

    /** Reporte Supervisor homologado BIRT; {@code businessKey} = {@code payment_tracking_reports.id}. */
    REPORTE_SUPERVISOR("REPORTE_SUPERVISOR");

    private final String code;

    ReportCode(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }
}
