package co.com.interkont.wsmiobra.reporting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.dto.reporting.ReportRequest;

/**
 * Fachada única para generar PDFs a partir de {@link ReportRequest}.
 */
@Service
public class ReportingService {

    @Autowired
    private ReportStrategyRegistry registry;

    public GeneratedReport generatePdf(ReportRequest request) {
        return registry.resolve(request.getReportCode()).generate(request);
    }
}
