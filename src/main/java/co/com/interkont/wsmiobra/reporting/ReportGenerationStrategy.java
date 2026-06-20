package co.com.interkont.wsmiobra.reporting;

import co.com.interkont.wsmiobra.dto.reporting.ReportRequest;

/**
 * Implementación de un tipo de reporte (plantilla + datos + PDF).
 */
public interface ReportGenerationStrategy {

    /** Debe coincidir con {@link ReportRequest#getReportCode()} (tras trim). */
    String reportCode();

    GeneratedReport generate(ReportRequest request);
}
