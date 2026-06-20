package co.com.interkont.wsmiobra.reporting;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring5.SpringTemplateEngine;

/**
 * Renderiza plantillas del motor {@code reportingTemplateEngine}
 * (sin sufijo ni prefijo en {@code templateName}).
 */
@Service
public class ReportingTemplateRenderer {

    @Autowired
    @Qualifier("reportingTemplateEngine")
    private SpringTemplateEngine reportingTemplateEngine;

    /**
     * @param templateName nombre lógico (ej. {@code reporte_contratista}
     *                     → {@code templates/reporting/reporte_contratista.html})
     */
    public String render(String templateName, Map<String, Object> variables) {
        Context context = new Context();
        if (variables != null) {
            variables.forEach(context::setVariable);
        }
        return reportingTemplateEngine.process(templateName, context);
    }
}
