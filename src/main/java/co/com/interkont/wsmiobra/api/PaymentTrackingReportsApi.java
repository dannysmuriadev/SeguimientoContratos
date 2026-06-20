package co.com.interkont.wsmiobra.api;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.interkont.wsmiobra.dto.reporting.ReportRequest;
import co.com.interkont.wsmiobra.reporting.GeneratedReport;
import co.com.interkont.wsmiobra.reporting.ReportingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * Generación y descarga de PDFs por código de reporte
 * (distinto del CRUD {@code /reports} en {@link PaymentTrackingApi}).
 */
@RestController
@RequestMapping("/api/v1/payment-tracking")
@Api(value = "Payment tracking document reports",
        consumes = "application/json",
        produces = "application/json",
        tags = { "Payment tracking document reports" })
public class PaymentTrackingReportsApi {

    @Autowired
    private ReportingService reportingService;

    @ApiOperation(value = "Generar PDF",
            notes = "Recibe reportCode y businessKey; devuelve PDF como descarga. "
                    + "REPORTE_CONTRATISTA y REPORTE_SUPERVISOR: businessKey = ID numérico de "
                    + "seguimientos.payment_tracking_reports (homologados a BIRT). "
                    + "No usar el código alfanumérico INF-xxx como businessKey.")
    @PostMapping("/document-reports/pdf")
    public ResponseEntity<byte[]> generatePdf(@Valid @RequestBody ReportRequest request) {
        GeneratedReport report = reportingService.generatePdf(request);
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(sanitizeFilename(report.getFilename()))
                .build();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }

    private static String sanitizeFilename(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "report.pdf";
        }
        String asciiSafe = name.replaceAll("[^a-zA-Z0-9._-]", "_");
        return asciiSafe.trim().isEmpty() ? "report.pdf" : asciiSafe;
    }
}
