package co.com.interkont.wsmiobra.reporting;

import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

/**
 * Codifica imágenes del classpath como data URI para HTML/PDF con OpenHTMLToPDF (sin base URI).
 */
@Component
public class ReportingClasspathImageEncoder {

    public String pngAsDataUri(String classpathPath) {
        ClassPathResource resource = new ClassPathResource(classpathPath);
        try (InputStream in = resource.getInputStream()) {
            byte[] bytes = in.readAllBytes();
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(bytes);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer la imagen del classpath: " + classpathPath, e);
        }
    }
}
