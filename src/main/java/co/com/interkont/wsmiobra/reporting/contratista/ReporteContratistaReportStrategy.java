package co.com.interkont.wsmiobra.reporting.contratista;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.dto.reporting.ReportRequest;
import co.com.interkont.wsmiobra.reporting.GeneratedReport;
import co.com.interkont.wsmiobra.reporting.PdfGenerationService;
import co.com.interkont.wsmiobra.reporting.ReportCode;
import co.com.interkont.wsmiobra.reporting.ReportGenerationStrategy;
import co.com.interkont.wsmiobra.reporting.ReportingTemplateRenderer;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaData;
import co.com.interkont.wsmiobra.reporting.contratista.viewmodel.ReporteContratistaViewModel;

/**
 * Reporte Contratista: PDF desde {@link ReporteContratistaData} (consultas nativas homologadas BIRT).
 */
@Component
public class ReporteContratistaReportStrategy implements ReportGenerationStrategy {

    @Autowired
    private ReportingTemplateRenderer templateRenderer;

    @Autowired
    private PdfGenerationService pdfGenerationService;

    @Autowired
    private ReporteContratistaData reporteContratistaData;

    @Override
    public String reportCode() {
        return ReportCode.REPORTE_CONTRATISTA.code();
    }

    @Override
    public GeneratedReport generate(ReportRequest request) {
        ReporteContratistaViewModel model = reporteContratistaData.build(request.getBusinessKey());
        Map<String, Object> vars = new LinkedHashMap<String, Object>();
        vars.put("model", model);
        String html = templateRenderer.render("reporte_contratista", vars);
        byte[] pdf = pdfGenerationService.htmlToPdf(html);
        String safeKey = request.getBusinessKey().replaceAll("[^a-zA-Z0-9._-]", "_");
        return new GeneratedReport(pdf, "reporte-contratista-" + safeKey + ".pdf", "application/pdf");
    }
}
