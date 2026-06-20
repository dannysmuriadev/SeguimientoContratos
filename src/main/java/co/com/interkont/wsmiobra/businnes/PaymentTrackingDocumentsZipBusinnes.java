package co.com.interkont.wsmiobra.businnes;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import co.com.interkont.wsmiobra.models.PaymentTrackingContractorSignatureDocument;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingContractorSignatureDocumentRepository;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingDocumentsZipBusinnes {

    @Autowired
    private PaymentTrackingReportService reportService;

    @Autowired
    private PaymentTrackingContractorSignatureDocumentRepository contractorDocumentRepo;

    @Value("${payment.tracking.documents.download-base-url:}")
    private String downloadBaseUrl;

    @Value("${payment.tracking.documents.download-path:/getDocument/{idDoc}}")
    private String downloadPath;

    @Value("${payment.tracking.documents.download-fallback-path:/getDocumento/{idDoc}}")
    private String downloadFallbackPath;

    public ResponseEntity<?> downloadContractorDocumentsZip(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Path tempDir = null;
        try {
            if (reportId == null || !reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            if (downloadBaseUrl == null || downloadBaseUrl.trim().isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No está configurada la URL base para descarga de documentos.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }

            List<PaymentTrackingContractorSignatureDocument> docs = contractorDocumentRepo
                    .findByReportIdOrderByIdAsc(reportId);
            if (docs.isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No hay documentos asociados al reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            tempDir = Files.createTempDirectory("payment-tracking-docs-" + reportId + "-");
            List<Path> downloadedFiles = new ArrayList<Path>();

            int index = 1;
            for (PaymentTrackingContractorSignatureDocument doc : docs) {
                Integer externalId = doc.getExternalDocumentId();
                if (externalId == null || externalId.intValue() <= 0) {
                    response.setStatus(false);
                    response.setStatusText("Error");
                    response.setMessage("Documento sin id externo para descarga. idFila=" + doc.getId());
                    return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
                }

                byte[] bytes = downloadExternalDocument(externalId);
                String originalName = doc.getNombreArchivo() == null ? "documento_" + externalId : doc.getNombreArchivo();
                String safeName = sanitizeFileName(index + "_" + originalName);
                Path outputFile = tempDir.resolve(safeName);
                Files.write(outputFile, bytes);
                downloadedFiles.add(outputFile);
                index++;
            }

            String zipName = "payment_tracking_report_" + reportId + "_documents_"
                    + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".zip";
            Path zipPath = tempDir.resolve(zipName);
            createZip(zipPath, downloadedFiles);

            byte[] zipBytes = Files.readAllBytes(zipPath);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/zip"));
            headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + zipName + "\"");

            return new ResponseEntity<byte[]>(zipBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("Error al generar ZIP de documentos: " + e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_GATEWAY);
        } finally {
            deleteDirectoryQuietly(tempDir);
        }
    }

    private byte[] downloadExternalDocument(Integer idDoc) {
        RestTemplate restTemplate = new RestTemplate();
        List<String> candidates = new ArrayList<String>();
        candidates.add(buildDownloadUrl(downloadPath, idDoc));
        candidates.add(buildDownloadUrl(downloadFallbackPath, idDoc));

        Exception lastError = null;
        for (String url : candidates) {
            if (url == null || url.trim().isEmpty()) {
                continue;
            }
            try {
                ResponseEntity<byte[]> response = restTemplate.getForEntity(url, byte[].class);
                if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null
                        && response.getBody().length > 0) {
                    return response.getBody();
                }
            } catch (Exception ex) {
                lastError = ex;
            }
        }
        throw new IllegalStateException("No fue posible descargar idDoc=" + idDoc
                + (lastError == null ? "" : " (" + lastError.getMessage() + ")"));
    }

    private String buildDownloadUrl(String pathTemplate, Integer idDoc) {
        if (pathTemplate == null || pathTemplate.trim().isEmpty()) {
            return null;
        }
        String base = downloadBaseUrl == null ? "" : downloadBaseUrl.trim();
        String path = pathTemplate.trim().replace("{idDoc}", String.valueOf(idDoc));
        if (base.endsWith("/") && path.startsWith("/")) {
            return base.substring(0, base.length() - 1) + path;
        }
        if (!base.endsWith("/") && !path.startsWith("/")) {
            return base + "/" + path;
        }
        return base + path;
    }

    private void createZip(Path zipPath, List<Path> files) throws IOException {
        try (java.util.zip.ZipOutputStream zipOut = new java.util.zip.ZipOutputStream(Files.newOutputStream(zipPath))) {
            for (Path file : files) {
                java.util.zip.ZipEntry zipEntry = new java.util.zip.ZipEntry(file.getFileName().toString());
                zipOut.putNextEntry(zipEntry);
                try (InputStream in = Files.newInputStream(file)) {
                    byte[] buffer = new byte[8192];
                    int len;
                    while ((len = in.read(buffer)) > 0) {
                        zipOut.write(buffer, 0, len);
                    }
                }
                zipOut.closeEntry();
            }
        }
    }

    private String sanitizeFileName(String value) {
        String safe = value == null ? "documento" : value;
        safe = safe.replaceAll("[\\\\/:*?\"<>|]", "_");
        return safe.trim().isEmpty() ? "documento" : safe;
    }

    private void deleteDirectoryQuietly(Path dir) {
        if (dir == null || !Files.exists(dir)) {
            return;
        }
        try {
            Files.walk(dir)
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException ignored) {
                        }
                    });
        } catch (IOException ignored) {
        }
    }
}
