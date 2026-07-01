package co.com.interkont.wsmiobra.businnes;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.com.interkont.wsmiobra.businnes.paymenttracking.alarms.PaymentTrackingAlarmDispatcher;
import co.com.interkont.wsmiobra.businnes.paymenttracking.alarms.PaymentTrackingAlarmType;
import co.com.interkont.wsmiobra.config.Constantes;
import co.com.interkont.wsmiobra.config.SecurityUserContext;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSignatureRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSupportDocsRequestDto;
import co.com.interkont.wsmiobra.models.PaymentTrackingContractorSignatureDocument;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.PaymentTrackingReportAudit;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepSupervisorCertification;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingContractorSignatureDocumentRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingReportAuditRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepSupervisorCertificationRepository;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingDocumentsBusinnes {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentTrackingDocumentsBusinnes.class);

    @Autowired
    private PaymentTrackingReportService reportService;

    @Autowired
    private PaymentTrackingContractorSignatureDocumentRepository contractorDocumentRepo;

    @Autowired
    private PaymentTrackingStepSupervisorCertificationRepository stepSupervisorRepo;

    @Autowired
    private PaymentTrackingReportAuditRepository paymentTrackingReportAuditRepo;

    @Autowired
    private PaymentTrackingAlarmDispatcher alarmDispatcher;

    @Autowired
    @Qualifier("paymentTrackingBirtRestTemplate")
    private RestTemplate paymentTrackingBirtRestTemplate;

    @Value("${payment.tracking.documents.upload-url:}")
    private String contractorDocumentsUploadUrl;

    @Value("${payment.tracking.birt.base-url:}")
    private String birtBaseUrl;

    @Value("${payment.tracking.birt.supervisor-report-design:}")
    private String birtSupervisorReportDesign;

    @Value("${payment.tracking.birt.max-response-bytes:52428800}")
    private long birtMaxResponseBytes;

    @Value("${payment.tracking.mock-signature-portal-base:https://firma-ejemplo.invalid/login}")
    private String mockSignaturePortalBase;

    @Transactional
    public ResponseEntity<?> saveOrUpdateContractorSignature(Integer reportId, PaymentTrackingContractorSignatureRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
            if (!reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            List<Map<String, Object>> accountDocs = mapDocumentDtos(payload.getAccountSupportDocs());
            List<Map<String, Object>> executionDocs = mapDocumentDtos(payload.getExecutionSupportDocs());
            List<Map<String, Object>> signedDocs = mapDocumentDtos(payload.getSignedReportDocs());

            replaceContractorDocumentsByType(reportId, "account_support", accountDocs);
            replaceContractorDocumentsByType(reportId, "execution_support", executionDocs);
            replaceContractorDocumentsByType(reportId, "signed_report", signedDocs);

            markContractorSignatureStepCompleted(reportId, currentUsername);
            return getContractorSignature(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateContractorSupportDocuments(Integer reportId,
            PaymentTrackingContractorSupportDocsRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (!reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            List<Map<String, Object>> accountDocs = mapDocumentDtos(payload.getAccountSupportDocs());
            List<Map<String, Object>> executionDocs = mapDocumentDtos(payload.getExecutionSupportDocs());

            replaceContractorDocumentsByType(reportId, "account_support", accountDocs);
            replaceContractorDocumentsByType(reportId, "execution_support", executionDocs);

            return getContractorSignature(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    private List<Map<String, Object>> mapDocumentDtos(List<PaymentTrackingContractorSignatureRequestDto.DocumentDto> docs) {
        if (docs == null) {
            return null;
        }
        List<Map<String, Object>> mapped = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingContractorSignatureRequestDto.DocumentDto row : docs) {
            if (row == null) {
                continue;
            }
            Map<String, Object> normalized = new LinkedHashMap<String, Object>();
            normalized.put("id", row.getId());
            normalized.put("externalDocumentId", row.getExternalDocumentId());
            normalized.put("name", row.getName());
            normalized.put("path", row.getPath());
            normalized.put("uploadedBy", row.getUploadedBy());
            mapped.add(normalized);
        }
        return mapped;
    }

    public ResponseEntity<?> getContractorSignature(Integer reportId) {
        List<PaymentTrackingContractorSignatureDocument> docs = contractorDocumentRepo
                .findByReportIdOrderByIdAsc(reportId);
        Map<String, Object> result = new LinkedHashMap<String, Object>();
        result.put("id", reportId);
        result.put("reportId", reportId);

        List<Map<String, Object>> accountSupportDocs = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> executionSupportDocs = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> signedReportDocs = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingContractorSignatureDocument doc : docs) {
            String normalizedType = normalizeContractorDocumentType(doc.getTipoDocumento());
            Map<String, Object> item = buildContractorDocumentMap(doc);
            if ("account_support".equals(normalizedType)) {
                accountSupportDocs.add(item);
            } else if ("execution_support".equals(normalizedType)) {
                executionSupportDocs.add(item);
            } else if ("signed_report".equals(normalizedType)) {
                signedReportDocs.add(item);
            }
        }
        result.put("accountSupportDocs", accountSupportDocs);
        result.put("executionSupportDocs", executionSupportDocs);
        result.put("signedReportDocs", signedReportDocs);
        result.put("supportDocsPersisted", Boolean.valueOf(!accountSupportDocs.isEmpty() && !executionSupportDocs.isEmpty()));

        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    public ResponseEntity<?> uploadContractorDocument(Integer reportId, MultipartFile file, String nombreArchivo,
            String tipoDocumento) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (file == null || file.isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("El archivo es requerido.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            String finalNombre = (nombreArchivo == null || nombreArchivo.trim().isEmpty()) ? file.getOriginalFilename()
                    : nombreArchivo;
            String normalizedType = normalizeContractorDocumentType(tipoDocumento);
            String rutaArchivo = buildPath(reportId, "contractor-signature", finalNombre);
            Integer externalDocumentId = uploadContractorDocumentExternal(file, finalNombre, reportId);

            PaymentTrackingContractorSignatureDocument doc = new PaymentTrackingContractorSignatureDocument();
            doc.setReportId(reportId);
            doc.setTipoDocumento(normalizedType);
            doc.setNombreArchivo(finalNombre);
            doc.setRutaArchivo(rutaArchivo);
            doc.setTamanioBytes(Long.valueOf(file.getSize()));
            doc.setUsuarioCarga(SecurityUserContext.getCurrentUsernameOrSystem());
            doc.setExternalDocumentId(externalDocumentId);
            doc = contractorDocumentRepo.save(doc);

            Map<String, Object> out = buildContractorDocumentMap(doc);
            out.put("reportId", doc.getReportId());
            return new ResponseEntity<Map<String, Object>>(out, HttpStatus.OK);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> deleteContractorDocument(Integer reportId, Integer id) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingContractorSignatureDocument> findDoc = contractorDocumentRepo
                .findByIdAndReportId(id, reportId);
        if (!findDoc.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("Documento no encontrado.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingContractorSignatureDocument doc = findDoc.get();
        contractorDocumentRepo.delete(doc);
        return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<?> generateContractorPdf(Integer reportId) {
        try {
            byte[] pdfBytes = buildSimplePdf("Payment Tracking Report " + reportId);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=payment_tracking_" + reportId + ".pdf");
            return new ResponseEntity<byte[]>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> generateContractorReportUniquecode(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingReport> find = reportService.findById(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        Map<String, Object> out = persistDownloadUniquecodeForReport(find.get());
        return new ResponseEntity<Map<String, Object>>(out, HttpStatus.OK);
    }

    /**
     * Genera uniquecode, persiste reporte y auditoría (misma lógica que descarga PDF en navegador / BIRT).
     */
    private Map<String, Object> persistDownloadUniquecodeForReport(PaymentTrackingReport report) {
        Integer reportId = report.getId();
        String codigo = report.getCodigo() == null ? "" : report.getCodigo().trim();
        if (codigo.isEmpty()) {
            codigo = "INF-" + String.valueOf(reportId);
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        String uniquecode = codigo + "-" + timestamp;
        report.setDownloadUniquecodeControl(uniquecode);
        report.setUpdatedAt(LocalDateTime.now());
        report.setUpdatedBy(SecurityUserContext.getCurrentUsernameOrSystem());
        reportService.save(report);

        PaymentTrackingReportAudit audit = new PaymentTrackingReportAudit();
        audit.setReportId(reportId);
        audit.setUniquecode(uniquecode);
        audit.setFechaHora(LocalDateTime.now());
        paymentTrackingReportAuditRepo.save(audit);

        Map<String, Object> out = new HashMap<String, Object>();
        out.put("reportId", reportId);
        out.put("code", codigo);
        out.put("uniquecode", uniquecode);
        return out;
    }

    /**
     * Descarga el PDF del informe de supervisión desde BIRT en el servidor (mismos parámetros que el front).
     */
    @Transactional
    public ResponseEntity<?> fetchSupervisorReportPdfFromBirt(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingReport> find = reportService.findById(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        if (birtBaseUrl == null || birtBaseUrl.trim().isEmpty()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("Servicio BIRT no configurado (payment.tracking.birt.base-url).");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.SERVICE_UNAVAILABLE);
        }
        if (birtSupervisorReportDesign == null || birtSupervisorReportDesign.trim().isEmpty()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("Diseño de reporte supervisor no configurado.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.SERVICE_UNAVAILABLE);
        }

        PaymentTrackingReport report = find.get();
        Map<String, Object> ucMap = persistDownloadUniquecodeForReport(report);
        String uniquecode = String.valueOf(ucMap.get("uniquecode"));
        String codigo = String.valueOf(ucMap.get("code"));

        URI birtUri = UriComponentsBuilder.fromHttpUrl(birtBaseUrl.trim())
                .queryParam("__report", birtSupervisorReportDesign)
                .queryParam("__format", "pdf")
                .queryParam("idreport", reportId)
                .queryParam("uniquecode", uniquecode)
                .build(true)
                .toUri();
        try {
            ResponseEntity<byte[]> birtResp = paymentTrackingBirtRestTemplate.exchange(birtUri, HttpMethod.GET, null,
                    byte[].class);
            if (!birtResp.getStatusCode().is2xxSuccessful()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("El servidor BIRT respondió con estado: " + birtResp.getStatusCode());
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_GATEWAY);
            }
            byte[] body = birtResp.getBody();
            if (body == null || body.length == 0) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("Respuesta vacía del servidor BIRT.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_GATEWAY);
            }
            if (body.length > birtMaxResponseBytes) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("PDF excede tamaño máximo permitido.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            if (!looksLikePdf(body)) {
                LOGGER.warn("BIRT devolvió contenido que no parece PDF para reportId={}", reportId);
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("La respuesta del servidor BIRT no es un PDF válido.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_GATEWAY);
            }
            Map<String, Object> out = new LinkedHashMap<String, Object>();
            out.put("reportId", reportId);
            out.put("code", codigo);
            out.put("uniquecode", uniquecode);
            out.put("bytesLength", Long.valueOf(body.length));
            out.put("contentSha256", sha256Hex(body));
            out.put("fetchedAt", LocalDateTime.now());
            out.put("birtPdfUrl", birtUri.toString());
            out.put("mockSigningPortalUrl", buildMockSigningPortalUrl(reportId, uniquecode));
            return new ResponseEntity<Map<String, Object>>(out, HttpStatus.OK);
        } catch (RestClientException ex) {
            LOGGER.error("Error al descargar PDF BIRT para reportId={}", reportId, ex);
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No fue posible obtener el PDF desde BIRT: " + ex.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_GATEWAY);
        }
    }

    private static boolean looksLikePdf(byte[] data) {
        if (data == null || data.length < 5) {
            return false;
        }
        return data[0] == '%' && data[1] == 'P' && data[2] == 'D' && data[3] == 'F';
    }

    private static String sha256Hex(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(data);
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }

    private String buildMockSigningPortalUrl(Integer reportId, String uniquecode) {
        String base = mockSignaturePortalBase == null ? "" : mockSignaturePortalBase.trim();
        if (base.isEmpty()) {
            return "";
        }
        return UriComponentsBuilder.fromHttpUrl(base).queryParam("reportId", reportId).queryParam("uc", uniquecode)
                .build(true).toUri().toString();
    }

    public ResponseEntity<?> uploadSupervisorDocument(Integer reportId, MultipartFile file, String nombreArchivo) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (file == null || file.isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("El archivo es requerido.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            String finalNombre = (nombreArchivo == null || nombreArchivo.trim().isEmpty()) ? file.getOriginalFilename()
                    : nombreArchivo;
            String rutaArchivo = buildPath(reportId, "supervisor", finalNombre);
            Optional<PaymentTrackingStepSupervisorCertification> find = stepSupervisorRepo.findByReportId(reportId);
            if (!find.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("Debe guardar primero el paso supervisor-certification.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            PaymentTrackingStepSupervisorCertification supervisor = find.get();
            supervisor.setArchivoSupervisor(rutaArchivo);
            supervisor.setFechaModificacion(LocalDateTime.now());
            stepSupervisorRepo.save(supervisor);

            Map<String, Object> out = new LinkedHashMap<String, Object>();
            out.put("path", rutaArchivo);
            out.put("name", finalNombre);
            out.put("sizeBytes", Long.valueOf(file.getSize()));
            out.put("uploadedAt", LocalDateTime.now());
            return new ResponseEntity<Map<String, Object>>(out, HttpStatus.OK);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> deleteSupervisorDocument(Integer reportId) {
        Optional<PaymentTrackingStepSupervisorCertification> find = stepSupervisorRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso supervisor-certification.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepSupervisorCertification supervisor = find.get();
        supervisor.setArchivoSupervisor(null);
        supervisor.setFechaModificacion(LocalDateTime.now());
        stepSupervisorRepo.save(supervisor);
        return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
    }

    private void markContractorSignatureStepCompleted(Integer reportId, String currentUsername) {
        Optional<PaymentTrackingReport> find = reportService.findById(reportId);
        if (!find.isPresent()) {
            return;
        }
        PaymentTrackingReport report = find.get();
        report.setContractorSignatureStepCompleted(Boolean.TRUE);
        if (Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO
                .equalsIgnoreCase(defaultString(report.getEstado(), ""))) {
            report.setEstado(Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE);
        }
        report.setUpdatedAt(LocalDateTime.now());
        report.setUpdatedBy(currentUsername);
        reportService.save(report);
        Integer contratoId = parseContratoId(report.getContratoId());
        try {
            if (contratoId != null) {
                alarmDispatcher.dispatch(PaymentTrackingAlarmType.SUPPORTS_33, contratoId);
            }
        } catch (Exception ex) {
            // Best effort: no bloquear el flujo principal del contratista por fallas de notificación.
            LOGGER.error("Error enviando alarmas para reportId={}. Continuando flujo principal.", reportId, ex);
        }
    }

    private Integer parseContratoId(String contratoIdRaw) {
        if (contratoIdRaw == null) {
            return null;
        }
        String value = contratoIdRaw.trim();
        if (value.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(value);
        } catch (Exception e) {
            return null;
        }
    }

    @Transactional
    private void replaceContractorDocumentsByType(Integer reportId, String tipoDocumento,
            List<Map<String, Object>> payloadDocs) {
        if (payloadDocs == null) {
            return;
        }

        List<PaymentTrackingContractorSignatureDocument> existing = contractorDocumentRepo
                .findByReportIdAndTipoDocumentoOrderByIdAsc(reportId, tipoDocumento);
        Map<Integer, PaymentTrackingContractorSignatureDocument> existingById = new HashMap<Integer, PaymentTrackingContractorSignatureDocument>();
        Map<Integer, PaymentTrackingContractorSignatureDocument> existingByExternalId = new HashMap<Integer, PaymentTrackingContractorSignatureDocument>();
        Map<String, PaymentTrackingContractorSignatureDocument> existingByPath = new HashMap<String, PaymentTrackingContractorSignatureDocument>();
        for (PaymentTrackingContractorSignatureDocument doc : existing) {
            if (doc.getId() != null) {
                existingById.put(doc.getId(), doc);
            }
            if (doc.getExternalDocumentId() != null) {
                existingByExternalId.put(doc.getExternalDocumentId(), doc);
            }
            String normalizedPath = normalizeDocumentPath(doc.getRutaArchivo());
            if (!normalizedPath.isEmpty()) {
                existingByPath.put(normalizedPath, doc);
            }
        }

        Set<Integer> keepIds = new HashSet<Integer>();
        Set<String> seenPayloadPaths = new HashSet<String>();
        for (Map<String, Object> item : payloadDocs) {
            String path = readStringAny(item, "path", "url");
            String name = readStringAny(item, "name", "fileName");
            if ((path == null || path.trim().isEmpty()) && name != null) {
                path = name;
            }
            if (path == null || path.trim().isEmpty()) {
                continue;
            }
            String normalizedPath = normalizeDocumentPath(path);
            if (normalizedPath.isEmpty() || seenPayloadPaths.contains(normalizedPath)) {
                continue;
            }
            seenPayloadPaths.add(normalizedPath);

            Integer payloadId = readIntegerAny(item, "id", "documentRowId", "rowId", "localId");
            Integer externalDocumentId = readIntegerAny(item, "externalDocumentId", "externalId", "documentId");
            PaymentTrackingContractorSignatureDocument doc = null;
            if (payloadId != null) {
                doc = existingById.get(payloadId);
            }
            if (doc == null && externalDocumentId != null) {
                doc = existingByExternalId.get(externalDocumentId);
            }
            if (doc == null) {
                doc = existingByPath.get(normalizedPath);
            }
            if (doc == null) {
                doc = new PaymentTrackingContractorSignatureDocument();
                doc.setReportId(reportId);
                doc.setTipoDocumento(tipoDocumento);
            }

            doc.setRutaArchivo(path);
            doc.setNombreArchivo(name == null || name.trim().isEmpty() ? path : name);
            doc.setUsuarioCarga(defaultString(readStringAny(item, "uploadedBy", "userId"),
                    SecurityUserContext.getCurrentUsernameOrSystem()));
            doc.setExternalDocumentId(externalDocumentId);
            PaymentTrackingContractorSignatureDocument saved = contractorDocumentRepo.save(doc);
            if (saved.getId() != null) {
                keepIds.add(saved.getId());
            }
        }

        for (PaymentTrackingContractorSignatureDocument doc : existing) {
            if (doc.getId() != null && !keepIds.contains(doc.getId())) {
                contractorDocumentRepo.delete(doc);
            }
        }
    }

    private String normalizeDocumentPath(String path) {
        return path == null ? "" : path.trim();
    }

    private String normalizeContractorDocumentType(String rawType) {
        if (rawType == null) {
            return "signed_report";
        }
        String value = rawType.trim().toLowerCase();
        if ("account_support".equals(value)) {
            return "account_support";
        }
        if ("execution_support".equals(value)) {
            return "execution_support";
        }
        if ("signed_report".equals(value)) {
            return "signed_report";
        }
        return "signed_report";
    }

    private Map<String, Object> buildContractorDocumentMap(PaymentTrackingContractorSignatureDocument doc) {
        Map<String, Object> out = new LinkedHashMap<String, Object>();
        out.put("id", doc.getId());
        out.put("externalDocumentId", doc.getExternalDocumentId());
        out.put("reportId", doc.getReportId());
        out.put("documentType", normalizeContractorDocumentType(doc.getTipoDocumento()));
        out.put("name", doc.getNombreArchivo());
        out.put("path", doc.getRutaArchivo());
        out.put("sizeBytes", doc.getTamanioBytes());
        out.put("uploadedAt", doc.getFechaCarga());
        out.put("uploadedBy", doc.getUsuarioCarga());
        return out;
    }

    @SuppressWarnings("unchecked")
    private Integer uploadContractorDocumentExternal(MultipartFile file, String nombreArchivo, Integer reportId) {
        if (contractorDocumentsUploadUrl == null || contractorDocumentsUploadUrl.trim().isEmpty()) {
            return null;
        }

        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<String, Object>();
            body.add("clasificaciondoc", "2");
            body.add("idtipodocumento", "6");
            body.add("iddocumento", String.valueOf(reportId));
            body.add("nombredocumento", nombreArchivo);
            body.add("usuarioid", SecurityUserContext.getCurrentUsernameOrSystem());
            body.add("file", new ByteArrayResource(file.getBytes()) {
                @Override
                public String getFilename() {
                    return file.getOriginalFilename();
                }
            });

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<MultiValueMap<String, Object>>(body,
                    headers);
            ResponseEntity<?> response = restTemplate.exchange(contractorDocumentsUploadUrl, HttpMethod.POST,
                    requestEntity, Map.class);
            Object responseBody = response.getBody();
            if (!(responseBody instanceof Map)) {
                throw new IllegalStateException("Respuesta inválida del servicio externo de carga.");
            }
            Map<String, Object> payload = (Map<String, Object>) responseBody;
            if (payload == null || !Boolean.TRUE.equals(payload.get("status"))) {
                throw new IllegalStateException("No fue posible cargar el documento en el servicio externo.");
            }
            return readIntegerAny(payload, "externalId", "idDoc", "documentId", "id");
        } catch (Exception ex) {
            throw new IllegalStateException("Error al cargar documento en servicio externo: " + ex.getMessage(), ex);
        }
    }

    private String buildPath(Integer reportId, String folder, String fileName) {
        String safeName = (fileName == null ? "archivo" : fileName).replaceAll("[^a-zA-Z0-9._-]", "_");
        return "/uploads/payment-tracking/" + reportId + "/" + folder + "/" + System.currentTimeMillis() + "_" + safeName;
    }

    private byte[] buildSimplePdf(String text) {
        String content = "BT /F1 12 Tf 50 750 Td (" + escapePdf(text) + ") Tj ET";
        String[] objects = new String[] {
                "<< /Type /Catalog /Pages 2 0 R >>",
                "<< /Type /Pages /Kids [3 0 R] /Count 1 >>",
                "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>",
                "<< /Length " + content.getBytes(StandardCharsets.UTF_8).length + " >>\nstream\n" + content + "\nendstream",
                "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>"
        };

        StringBuilder pdf = new StringBuilder();
        pdf.append("%PDF-1.4\n");
        List<Integer> offsets = new ArrayList<Integer>();
        offsets.add(Integer.valueOf(0));
        for (int i = 0; i < objects.length; i++) {
            offsets.add(Integer.valueOf(pdf.toString().getBytes(StandardCharsets.UTF_8).length));
            pdf.append(i + 1).append(" 0 obj\n").append(objects[i]).append("\nendobj\n");
        }
        int xrefPos = pdf.toString().getBytes(StandardCharsets.UTF_8).length;
        pdf.append("xref\n0 ").append(objects.length + 1).append("\n");
        pdf.append("0000000000 65535 f \n");
        for (int i = 1; i <= objects.length; i++) {
            pdf.append(String.format("%010d 00000 n \n", offsets.get(i).intValue()));
        }
        pdf.append("trailer\n<< /Size ").append(objects.length + 1).append(" /Root 1 0 R >>\n");
        pdf.append("startxref\n").append(xrefPos).append("\n%%EOF");
        return pdf.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String escapePdf(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
    }

    private String readString(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        return value == null ? null : String.valueOf(value);
    }

    private String readStringAny(Map<String, Object> payload, String... keys) {
        if (keys == null) {
            return null;
        }
        for (String key : keys) {
            String value = readString(payload, key);
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private Integer readIntegerAny(Map<String, Object> payload, String... keys) {
        if (keys == null) {
            return null;
        }
        for (String key : keys) {
            Integer value = readInteger(payload, key);
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private Integer readInteger(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value == null) {
            return null;
        }
        String raw = String.valueOf(value).trim();
        if (raw.isEmpty()) {
            return null;
        }
        return Integer.valueOf(raw);
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }
}
