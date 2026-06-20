/**
 * Generación de documentos PDF mediante estrategias registradas por código
 * ({@link co.com.interkont.wsmiobra.dto.reporting.ReportRequest}).
 * <p>
 * Para añadir un reporte: implementar {@link co.com.interkont.wsmiobra.reporting.ReportGenerationStrategy},
 * colocar la plantilla en {@code classpath:templates/reporting/}, documentar el código en
 * {@link co.com.interkont.wsmiobra.reporting.ReportCode} y exponerlo vía
 * {@link co.com.interkont.wsmiobra.api.PaymentTrackingReportsApi}.
 */
package co.com.interkont.wsmiobra.reporting;
