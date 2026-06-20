package co.com.interkont.wsmiobra.reporting;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

/**
 * Resuelve la estrategia por código de reporte.
 */
@Component
public class ReportStrategyRegistry {

    private final Map<String, ReportGenerationStrategy> byCode;

    public ReportStrategyRegistry(List<ReportGenerationStrategy> strategies) {
        Map<String, ReportGenerationStrategy> map = new HashMap<String, ReportGenerationStrategy>();
        for (ReportGenerationStrategy strategy : strategies) {
            if (strategy == null || strategy.reportCode() == null || strategy.reportCode().trim().isEmpty()) {
                throw new IllegalStateException("Estrategia de reporte inválida: código vacío.");
            }
            String code = strategy.reportCode().trim();
            if (map.put(code, strategy) != null) {
                throw new IllegalStateException("Código de reporte duplicado: " + code);
            }
        }
        this.byCode = Collections.unmodifiableMap(new HashMap<String, ReportGenerationStrategy>(map));
    }

    public ReportGenerationStrategy resolve(String reportCode) {
        if (reportCode == null || reportCode.trim().isEmpty()) {
            throw new IllegalArgumentException("reportCode es obligatorio.");
        }
        ReportGenerationStrategy strategy = byCode.get(reportCode.trim());
        if (strategy == null) {
            throw new IllegalArgumentException("Código de reporte desconocido: " + reportCode.trim());
        }
        return strategy;
    }
}
