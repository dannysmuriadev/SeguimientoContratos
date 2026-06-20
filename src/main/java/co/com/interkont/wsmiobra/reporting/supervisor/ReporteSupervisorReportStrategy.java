package co.com.interkont.wsmiobra.reporting.supervisor;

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
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorData;
import co.com.interkont.wsmiobra.reporting.supervisor.viewmodel.ReporteSupervisorViewModel;

/**
 * Reporte Supervisor: PDF homologado al BIRT {@code reportesupervisor.rptdesign}
 * vía {@link ReporteSupervisorData} y plantilla {@code reporte_supervisor.html}.
 */
@Component
public class ReporteSupervisorReportStrategy implements ReportGenerationStrategy {

    @Autowired
    private ReportingTemplateRenderer templateRenderer;

    @Autowired
    private PdfGenerationService pdfGenerationService;

    @Autowired
    private ReporteSupervisorData reporteSupervisorData;

    @Override
    public String reportCode() {
        return ReportCode.REPORTE_SUPERVISOR.code();
    }

    @Override
    public GeneratedReport generate(ReportRequest request) {
        ReporteSupervisorViewModel model = reporteSupervisorData.build(request.getBusinessKey());
        Map<String, Object> vars = new LinkedHashMap<String, Object>();
        vars.put("model", model);
        String html = templateRenderer.render("reporte_supervisor", vars);
        byte[] pdf = pdfGenerationService.htmlToPdf(html);
        String safeKey = request.getBusinessKey().replaceAll("[^a-zA-Z0-9._-]", "_");
        return new GeneratedReport(pdf, "reporte-supervisor-" + safeKey + ".pdf", "application/pdf");
    }
}
