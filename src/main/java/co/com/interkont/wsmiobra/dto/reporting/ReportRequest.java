package co.com.interkont.wsmiobra.dto.reporting;

import java.util.Map;

import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

/**
 * Entrada genérica para generar un documento PDF vía
 * {@link co.com.interkont.wsmiobra.reporting.ReportingService}.
 */
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportRequest {

    @NotBlank(message = "reportCode es obligatorio")
    private String reportCode;

    @NotBlank(message = "businessKey es obligatorio")
    private String businessKey;

    private Map<String, String> parameters;

    public ReportRequest() {
    }

    public ReportRequest(String reportCode, String businessKey) {
        this.reportCode = reportCode != null ? reportCode.trim() : null;
        this.businessKey = businessKey != null ? businessKey.trim() : null;
    }

    public void setReportCode(String reportCode) {
        this.reportCode = reportCode != null ? reportCode.trim() : null;
    }

    public void setBusinessKey(String businessKey) {
        this.businessKey = businessKey != null ? businessKey.trim() : null;
    }
}
