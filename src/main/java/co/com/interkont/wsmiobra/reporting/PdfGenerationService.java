package co.com.interkont.wsmiobra.reporting;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

/**
 * Convierte HTML (UTF-8) en PDF usando OpenHTMLToPDF.
 * Las imágenes con ruta relativa se resuelven contra {@code classpath:static/reporting/}
 * (p. ej. {@code logo-ungrd.png}, {@code images/nombre.png}).
 */
@Service
public class PdfGenerationService {

    private static final String REPORTING_STATIC_CLASSPATH = "static/reporting/";

    public byte[] htmlToPdf(String html) {
        String baseUri = null;
        try {
            ClassPathResource dir = new ClassPathResource(REPORTING_STATIC_CLASSPATH);
            if (dir.exists()) {
                baseUri = dir.getURL().toExternalForm();
            }
        } catch (IOException ignored) {
            // sin baseUri las rutas relativas en img no cargarán
        }
        return htmlToPdf(html, baseUri);
    }

    /**
     * @param baseUri URI base para resolver recursos relativos (ej. imágenes), o null
     */
    public byte[] htmlToPdf(String html, String baseUri) {
        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, baseUri);
            builder.toStream(os);
            builder.run();
            return os.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo generar el PDF.", e);
        }
    }
}
