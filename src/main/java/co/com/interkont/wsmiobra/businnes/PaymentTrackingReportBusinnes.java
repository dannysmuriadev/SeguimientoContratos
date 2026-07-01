package co.com.interkont.wsmiobra.businnes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.interkont.wsmiobra.config.Constantes;
import co.com.interkont.wsmiobra.config.SecurityUserContext;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingAheExecutionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingReportExecutionCodesRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSignatureRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingContractorSupportDocsRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingPilaRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingRetentionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupplementaryRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationFormDataRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupportValidationRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingTrackingRequestDto;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingReportBusinnes {

    private static final ObjectMapper JSON_MAPPER = new ObjectMapper();
    private static final int MAX_CODE_LENGTH = 255;
    private static final int MAX_RESPUESTA_FIRMA_JSON_LENGTH = 1000;

    @Autowired
    PaymentTrackingReportService service;
    
    @Autowired
    PaymentTrackingSupportValidationBusinnes supportValidationBusinnes;

    @Autowired
    PaymentTrackingSupervisorCertificationBusinnes supervisorCertificationBusinnes;

    @Autowired
    PaymentTrackingContractObligationsBusinnes contractObligationsBusinnes;

    @Autowired
    PaymentTrackingDocumentsBusinnes documentsBusinnes;

    @Autowired
    PaymentTrackingFormStepsBusinnes formStepsBusinnes;

    // FR-007: exeCode, signatureCode, respuestaAutorizacionFirma y respuestaEjecucionFirma solo vía PUT .../execution-codes.
    public ResponseEntity<?> createReport(Map<String, Object> payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
            String contratoId = readString(payload, "contractId");
            if (contratoId == null || contratoId.trim().isEmpty()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("El campo contractId es obligatorio.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }

            PaymentTrackingReport report = new PaymentTrackingReport();
            report.setContratoId(contratoId);
            report.setEstado(defaultString(readString(payload, "status"), Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE));
            report.setStartDate(readDate(payload, "startDate"));
            report.setEndDate(readDate(payload, "endDate"));
            report.setPaymentType(readString(payload, "paymentType"));
            report.setPaymentNumber(readInteger(payload, "paymentNumber"));
            report.setPaymentTotal(readTrimmedString(payload, "paymentTotal"));
            report.setPaymentValue(readBigDecimal(payload, "paymentValue"));

            report.setTrackingStepCompleted(Boolean.FALSE);
            report.setRetentionStepCompleted(Boolean.FALSE);
            report.setAheStepCompleted(Boolean.FALSE);
            report.setPilaStepCompleted(Boolean.FALSE);
            report.setSupplementaryStepCompleted(Boolean.FALSE);
            report.setContractorSignatureStepCompleted(Boolean.FALSE);
            report.setSupervisorStepCompleted(Boolean.FALSE);
            report.setCreatedAt(LocalDateTime.now());
            report.setCreatedBy(currentUsername);

            PaymentTrackingReport saved = service.save(report);
            saved.setCodigo("INF-" + saved.getId());
            saved = service.save(saved);

            return new ResponseEntity<Map<String, Object>>(toReportResponse(saved), HttpStatus.OK);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    // FR-007: exeCode, signatureCode y respuestas JSON de firma no se leen del payload; ver updateExecutionCodes.
    public ResponseEntity<?> updateReport(Integer id, Map<String, Object> payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
            Optional<PaymentTrackingReport> find = service.findById(id);
            if (!find.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingReport report = find.get();
            if (payload.containsKey("status")) {
                report.setEstado(readString(payload, "status"));
            }
            if (payload.containsKey("startDate")) {
                report.setStartDate(readDate(payload, "startDate"));
            }
            if (payload.containsKey("endDate")) {
                report.setEndDate(readDate(payload, "endDate"));
            }
            if (payload.containsKey("paymentType")) {
                report.setPaymentType(readString(payload, "paymentType"));
            }
            if (payload.containsKey("paymentNumber")) {
                report.setPaymentNumber(readInteger(payload, "paymentNumber"));
            }
            if (payload.containsKey("paymentTotal")) {
                report.setPaymentTotal(readTrimmedString(payload, "paymentTotal"));
            }
            if (payload.containsKey("paymentValue")) {
                report.setPaymentValue(readBigDecimal(payload, "paymentValue"));
            }

            report.setUpdatedAt(LocalDateTime.now());
            report.setUpdatedBy(currentUsername);
            report = service.save(report);
            return new ResponseEntity<Map<String, Object>>(toReportResponse(report), HttpStatus.OK);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getReportById(Integer id) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingReport> find = service.findById(id);
        if (find.isPresent()) {
            return new ResponseEntity<Map<String, Object>>(toReportResponse(find.get()), HttpStatus.OK);
        }
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage("No se encontró el reporte.");
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<?> listReports(String contratoId) {
        List<PaymentTrackingReport> list;
        if (contratoId != null && !contratoId.trim().isEmpty()) {
            list = service.findByContratoId(contratoId);
        } else {
            list = service.findAll();
        }
        List<Map<String, Object>> out = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingReport row : list) {
            out.add(toReportResponse(row));
        }
        return new ResponseEntity<List<Map<String, Object>>>(out, HttpStatus.OK);
    }

    public ResponseEntity<?> listReportsByContract(String contratoId) {
        List<PaymentTrackingReport> list = service.findByContratoId(contratoId);
        List<Map<String, Object>> out = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingReport row : list) {
            out.add(toReportResponse(row));
        }
        return new ResponseEntity<List<Map<String, Object>>>(out, HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<?> updateExecutionCodes(
            Integer reportId, PaymentTrackingReportExecutionCodesRequestDto dto) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            Optional<PaymentTrackingReport> find = service.findById(reportId);
            if (!find.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingReport report = find.get();
            boolean updated = false;

            if (dto != null && dto.isExeCodePresent()) {
                ResponseEntity<?> validationError = applyOptionalStringField(
                        report, dto.getExeCode(), "exeCode", MAX_CODE_LENGTH);
                if (validationError != null) {
                    return validationError;
                }
                updated = true;
            }
            if (dto != null && dto.isSignatureCodePresent()) {
                ResponseEntity<?> validationError = applyOptionalStringField(
                        report, dto.getSignatureCode(), "signatureCode", MAX_CODE_LENGTH);
                if (validationError != null) {
                    return validationError;
                }
                updated = true;
            }
            if (dto != null && dto.isRespuestaAutorizacionFirmaPresent()) {
                ResponseEntity<?> validationError = applyOptionalJsonField(
                        report, dto.getRespuestaAutorizacionFirma(), "respuestaAutorizacionFirma");
                if (validationError != null) {
                    return validationError;
                }
                updated = true;
            }
            if (dto != null && dto.isRespuestaEjecucionFirmaPresent()) {
                ResponseEntity<?> validationError = applyOptionalJsonField(
                        report, dto.getRespuestaEjecucionFirma(), "respuestaEjecucionFirma");
                if (validationError != null) {
                    return validationError;
                }
                updated = true;
            }

            if (updated) {
                String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
                report.setUpdatedAt(LocalDateTime.now());
                report.setUpdatedBy(currentUsername);
                report = service.save(report);
            }

            return new ResponseEntity<Map<String, Object>>(toReportResponse(report), HttpStatus.OK);
        } catch (JsonProcessingException e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("Los campos respuestaAutorizacionFirma y respuestaEjecucionFirma deben ser JSON válido.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    private ResponseEntity<?> applyOptionalStringField(
            PaymentTrackingReport report, String rawValue, String fieldName, int maxLength) {
        ResponseGeneric response = new ResponseGeneric();
        String value = null;
        if (rawValue != null) {
            value = rawValue.trim();
            if (value.length() > maxLength) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage(fieldName + " no puede superar " + maxLength + " caracteres.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            if (value.isEmpty()) {
                value = null;
            }
        }

        if ("exeCode".equals(fieldName)) {
            report.setExeCode(value);
        } else if ("signatureCode".equals(fieldName)) {
            report.setSignatureCode(value);
        }
        return null;
    }

    private ResponseEntity<?> applyOptionalJsonField(
            PaymentTrackingReport report, JsonNode node, String fieldName) throws JsonProcessingException {
        ResponseGeneric response = new ResponseGeneric();
        String jsonValue = null;
        if (node != null && !node.isNull()) {
            jsonValue = JSON_MAPPER.writeValueAsString(node);
            if (jsonValue.length() > MAX_RESPUESTA_FIRMA_JSON_LENGTH) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage(fieldName + " no puede superar "
                        + MAX_RESPUESTA_FIRMA_JSON_LENGTH + " caracteres.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
        }

        if ("respuestaAutorizacionFirma".equals(fieldName)) {
            report.setRespuestaAutorizacionFirma(jsonValue);
        } else if ("respuestaEjecucionFirma".equals(fieldName)) {
            report.setRespuestaEjecucionFirma(jsonValue);
        }
        return null;
    }

    public ResponseEntity<?> deleteReport(Integer id) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingReport> find = service.findById(id);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingReport report = find.get();
        if (Constantes.PAYMENT_TRACKING_STATUS_COMPLETADO
                .equalsIgnoreCase(defaultString(report.getEstado(), ""))) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se puede eliminar un informe en estado COMPLETADO.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
        service.deleteById(id);
        return new ResponseEntity<Map<String, Object>>(toReportResponse(report), HttpStatus.OK);
    }
    
    public ResponseEntity<?> getContractObligations(String contratoId) {
        return contractObligationsBusinnes.getContractObligations(contratoId);
    }
    
    public ResponseEntity<?> createContractObligation(String contratoId, Map<String, Object> payload) {
        return contractObligationsBusinnes.createContractObligation(contratoId, payload);
    }

    public ResponseEntity<?> updateContractObligation(String contratoId, Integer obligationId, Map<String, Object> payload) {
        return contractObligationsBusinnes.updateContractObligation(contratoId, obligationId, payload);
    }

    public ResponseEntity<?> deleteContractObligation(String contratoId, Integer obligationId) {
        return contractObligationsBusinnes.deleteContractObligation(contratoId, obligationId);
    }
    
    public ResponseEntity<?> getContractReports(String contratoId) {
        return contractObligationsBusinnes.getContractReports(contratoId);
    }

    public ResponseEntity<?> getContractExecutionLocations(String contratoId) {
        return formStepsBusinnes.getExecutionLocationsByContract(contratoId);
    }
    
    @Transactional
    public ResponseEntity<?> saveOrUpdateTracking(Integer reportId, PaymentTrackingTrackingRequestDto payload) {
        return formStepsBusinnes.saveOrUpdateTracking(reportId, payload);
    }

    public ResponseEntity<?> getTracking(Integer reportId) {
        return formStepsBusinnes.getTracking(reportId);
    }
    
    public ResponseEntity<?> saveOrUpdateRetention(Integer reportId, PaymentTrackingRetentionRequestDto payload) {
        return formStepsBusinnes.saveOrUpdateRetention(reportId, payload);
    }

    public ResponseEntity<?> getRetention(Integer reportId) {
        return formStepsBusinnes.getRetention(reportId);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateAheExecution(Integer reportId, PaymentTrackingAheExecutionRequestDto payload) {
        return formStepsBusinnes.saveOrUpdateAheExecution(reportId, payload);
    }

    public ResponseEntity<?> getAheExecution(Integer reportId) {
        return formStepsBusinnes.getAheExecution(reportId);
    }

    public ResponseEntity<?> saveOrUpdatePila(Integer reportId, PaymentTrackingPilaRequestDto payload) {
        return formStepsBusinnes.saveOrUpdatePila(reportId, payload);
    }

    public ResponseEntity<?> getPila(Integer reportId) {
        return formStepsBusinnes.getPila(reportId);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupplementary(Integer reportId, PaymentTrackingSupplementaryRequestDto payload) {
        return formStepsBusinnes.saveOrUpdateSupplementary(reportId, payload);
    }

    public ResponseEntity<?> getSupplementary(Integer reportId) {
        return formStepsBusinnes.getSupplementary(reportId);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateContractorSignature(Integer reportId, PaymentTrackingContractorSignatureRequestDto payload) {
        return documentsBusinnes.saveOrUpdateContractorSignature(reportId, payload);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateContractorSupportDocuments(Integer reportId,
            PaymentTrackingContractorSupportDocsRequestDto payload) {
        return documentsBusinnes.saveOrUpdateContractorSupportDocuments(reportId, payload);
    }

    public ResponseEntity<?> getContractorSignature(Integer reportId) {
        return documentsBusinnes.getContractorSignature(reportId);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupportValidation(Integer reportId, PaymentTrackingSupportValidationRequestDto payload) {
        return supportValidationBusinnes.saveOrUpdateSupportValidation(reportId, payload);
    }

    public ResponseEntity<?> getSupportValidation(Integer reportId) {
        return supportValidationBusinnes.getSupportValidation(reportId);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupervisorCertification(Integer reportId, PaymentTrackingSupervisorCertificationRequestDto payload) {
        return supervisorCertificationBusinnes.saveOrUpdateSupervisorCertification(reportId, payload);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupervisorCertificationFormData(Integer reportId,
            PaymentTrackingSupervisorCertificationFormDataRequestDto payload) {
        return supervisorCertificationBusinnes.saveOrUpdateSupervisorCertificationFormData(reportId, payload);
    }

    public ResponseEntity<?> getSupervisorCertification(Integer reportId) {
        return supervisorCertificationBusinnes.getSupervisorCertification(reportId);
    }

    public ResponseEntity<?> uploadContractorDocument(Integer reportId, MultipartFile file, String nombreArchivo,
            String tipoDocumento) {
        return documentsBusinnes.uploadContractorDocument(reportId, file, nombreArchivo, tipoDocumento);
    }

    public ResponseEntity<?> deleteContractorDocument(Integer reportId, Integer id) {
        return documentsBusinnes.deleteContractorDocument(reportId, id);
    }

    public ResponseEntity<?> generateContractorPdf(Integer reportId) {
        return documentsBusinnes.generateContractorPdf(reportId);
    }

    public ResponseEntity<?> generateContractorReportUniquecode(Integer reportId) {
        return documentsBusinnes.generateContractorReportUniquecode(reportId);
    }

    public ResponseEntity<?> fetchSupervisorReportPdfFromBirt(Integer reportId) {
        return documentsBusinnes.fetchSupervisorReportPdfFromBirt(reportId);
    }

    public ResponseEntity<?> uploadSupervisorDocument(Integer reportId, MultipartFile file, String nombreArchivo) {
        return documentsBusinnes.uploadSupervisorDocument(reportId, file, nombreArchivo);
    }

    public ResponseEntity<?> deleteSupervisorDocument(Integer reportId) {
        return documentsBusinnes.deleteSupervisorDocument(reportId);
    }

    private String readString(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        return value == null ? null : String.valueOf(value);
    }

    private String readTrimmedString(Map<String, Object> payload, String key) {
        String value = readString(payload, key);
        if (value == null) {
            return null;
        }
        value = value.trim();
        return value.isEmpty() ? null : value;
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
        try {
            return Integer.valueOf(raw);
        } catch (Exception e) {
            return null;
        }
    }

    private BigDecimal readBigDecimal(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value == null) {
            return null;
        }
        String raw = String.valueOf(value).trim();
        if (raw.isEmpty()) {
            return null;
        }
        try {
            return new BigDecimal(raw);
        } catch (Exception e) {
            return null;
        }
    }
    
    private LocalDate readDate(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value == null) {
            return null;
        }
        String rawValue = String.valueOf(value).trim();
        if (rawValue.isEmpty()) {
            return null;
        }

        // Soporta "yyyy-MM-dd" y tambien ISO datetime como "2026-02-01T00:00:00.000Z"
        if (rawValue.length() >= 10 && rawValue.charAt(4) == '-' && rawValue.charAt(7) == '-') {
            return LocalDate.parse(rawValue.substring(0, 10));
        }
        return LocalDate.parse(rawValue);
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }

    public String supportRoleName(Integer tipoApoyoId) {
        return supportValidationBusinnes.supportRoleName(tipoApoyoId);
    }

    private Map<String, Object> toReportResponse(PaymentTrackingReport report) {
        Map<String, Object> out = new LinkedHashMap<String, Object>();
        out.put("id", report.getId());
        out.put("contractId", report.getContratoId());
        out.put("code", report.getCodigo());
        out.put("exeCode", report.getExeCode());
        out.put("signatureCode", report.getSignatureCode());
        out.put("respuestaAutorizacionFirma", parseJsonValue(report.getRespuestaAutorizacionFirma()));
        out.put("respuestaEjecucionFirma", parseJsonValue(report.getRespuestaEjecucionFirma()));
        out.put("status", report.getEstado());
        out.put("startDate", report.getStartDate());
        out.put("endDate", report.getEndDate());
        out.put("paymentType", report.getPaymentType());
        out.put("paymentNumber", report.getPaymentNumber());
        out.put("paymentTotal", report.getPaymentTotal());
        out.put("paymentValue", report.getPaymentValue());
        out.put("trackingStepCompleted", report.getTrackingStepCompleted());
        out.put("retentionStepCompleted", report.getRetentionStepCompleted());
        out.put("aheStepCompleted", report.getAheStepCompleted());
        out.put("pilaStepCompleted", report.getPilaStepCompleted());
        out.put("supplementaryStepCompleted", report.getSupplementaryStepCompleted());
        out.put("contractorSignatureStepCompleted", report.getContractorSignatureStepCompleted());
        out.put("supervisorStepCompleted", report.getSupervisorStepCompleted());
        out.put("createdBy", report.getCreatedBy());
        out.put("createdAt", report.getCreatedAt());
        out.put("updatedBy", report.getUpdatedBy());
        out.put("updatedAt", report.getUpdatedAt());
        return out;
    }

    private Object parseJsonValue(String json) {
        if (json == null || json.trim().isEmpty()) {
            return null;
        }
        try {
            return JSON_MAPPER.readValue(json, Object.class);
        } catch (JsonProcessingException e) {
            return json;
        }
    }
}
