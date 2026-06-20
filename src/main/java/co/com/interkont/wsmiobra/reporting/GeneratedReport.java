package co.com.interkont.wsmiobra.reporting;

import lombok.Getter;

/**
 * Resultado binario de una estrategia de reporte (normalmente PDF).
 */
@Getter
public class GeneratedReport {

    private final byte[] content;
    private final String filename;
    private final String contentType;

    public GeneratedReport(byte[] content, String filename, String contentType) {
        if (content == null) {
            throw new NullPointerException("content");
        }
        this.content = content;
        this.filename = (filename == null || filename.trim().isEmpty()) ? "report.pdf" : filename;
        this.contentType = (contentType == null || contentType.trim().isEmpty()) ? "application/pdf" : contentType;
    }
}
