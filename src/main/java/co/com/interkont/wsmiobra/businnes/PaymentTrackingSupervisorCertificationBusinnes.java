package co.com.interkont.wsmiobra.businnes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import co.com.interkont.wsmiobra.businnes.paymenttracking.alarms.PaymentTrackingAlarmDispatcher;
import co.com.interkont.wsmiobra.businnes.paymenttracking.alarms.PaymentTrackingAlarmType;
import co.com.interkont.wsmiobra.config.Constantes;
import co.com.interkont.wsmiobra.config.SecurityUserContext;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationFormDataRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupervisorCertificationRequestDto;
import co.com.interkont.wsmiobra.models.PaymentTrackingCatalogSupervisorCertification;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepSupervisorCertification;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupervisorCertificationItem;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingCatalogSupervisorCertificationRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepSupervisorCertificationRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupervisorCertificationItemRepository;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingSupervisorCertificationBusinnes {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentTrackingSupervisorCertificationBusinnes.class);

    @Autowired
    private PaymentTrackingReportService reportService;

    @Autowired
    private PaymentTrackingStepSupervisorCertificationRepository stepSupervisorRepo;

    @Autowired
    private PaymentTrackingCatalogSupervisorCertificationRepository supervisorCertificationCatalogRepo;

    @Autowired
    private PaymentTrackingSupervisorCertificationItemRepository supervisorCertificationItemRepo;

    @Autowired
    private PaymentTrackingSupportValidationBusinnes supportValidationBusinnes;

    @Autowired
    private PaymentTrackingAlarmDispatcher alarmDispatcher;

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupervisorCertificationFormData(Integer reportId,
            PaymentTrackingSupervisorCertificationFormDataRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
            Optional<PaymentTrackingReport> reportFind = reportService.findById(reportId);
            if (!reportFind.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingStepSupervisorCertification supervisor = stepSupervisorRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepSupervisorCertification());
            supervisor.setReportId(reportId);
            if (supervisor.getEstadoCertificacion() == null || supervisor.getEstadoCertificacion().trim().isEmpty()) {
                supervisor.setEstadoCertificacion(Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE);
            }
            supervisor.setComentariosFinales(payload.getFinalComments());
            if (supervisor.getId() == null) {
                supervisor.setFechaCreacion(LocalDateTime.now());
            } else {
                supervisor.setFechaModificacion(LocalDateTime.now());
            }
            stepSupervisorRepo.save(supervisor);

            persistSupervisorCertificationItems(reportId, payload.getCertificationItems(), currentUsername);
            return getSupervisorCertification(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupervisorCertification(Integer reportId, PaymentTrackingSupervisorCertificationRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            String currentUsername = SecurityUserContext.getCurrentUsernameOrSystem();
            Optional<PaymentTrackingReport> reportFind = reportService.findById(reportId);
            if (!reportFind.isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            PaymentTrackingReport report = reportFind.get();
            PaymentTrackingStepSupervisorCertification supervisor = stepSupervisorRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepSupervisorCertification());
            supervisor.setReportId(reportId);
            String certificationStatus = payload.getCertificationStatus();
            String normalizedCertificationStatus = certificationStatus == null ? null : certificationStatus.trim().toUpperCase();
            supervisor.setEstadoCertificacion(certificationStatus);
            supervisor.setArchivoSupervisor(payload.getSupervisorFile());
            supervisor.setArchivoSupervisorId(payload.getSupervisorFileId());
            supervisor.setComentariosFinales(payload.getFinalComments());
            if (supervisor.getId() == null) {
                supervisor.setFechaCreacion(LocalDateTime.now());
            } else {
                supervisor.setFechaModificacion(LocalDateTime.now());
            }
            stepSupervisorRepo.save(supervisor);

            List<PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto> incomingItems = payload
                    .getCertificationItems();
            persistSupervisorCertificationItems(reportId, incomingItems, currentUsername);

            boolean notifyContractor = false;
            if (Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO
                    .equalsIgnoreCase(defaultString(normalizedCertificationStatus, ""))) {
                supportValidationBusinnes.resetAllSupportApprovalsToPending(reportId, currentUsername);
                report.setSupervisorStepCompleted(Boolean.FALSE);
                supportValidationBusinnes.updateReportStatus(report, Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO,
                        currentUsername);
                notifyContractor = true;
            } else if (Constantes.PAYMENT_TRACKING_STATUS_COMPLETADO
                    .equalsIgnoreCase(defaultString(normalizedCertificationStatus, ""))) {
                markReportStepCompleted(report, "paso_supervisor_completado", currentUsername);
                notifyContractor = true;
            }

            ResponseEntity<?> responseOk = getSupervisorCertification(reportId);
            if (notifyContractor && responseOk != null && responseOk.getStatusCode() == HttpStatus.OK) {
                Integer contratoId = parseContratoId(report.getContratoId());
                if (contratoId != null) {
                    try {
                        alarmDispatcher.dispatch(PaymentTrackingAlarmType.CONTRACTOR_32, contratoId);
                    } catch (Exception ex) {
                        LOGGER.error("Error al despachar alarma CONTRACTOR_32 para reportId={}", reportId, ex);
                    }
                }
            }
           
            return responseOk;
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getSupervisorCertification(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        if (!reportService.findById(reportId).isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepSupervisorCertification supervisor = stepSupervisorRepo.findByReportId(reportId)
                .orElse(new PaymentTrackingStepSupervisorCertification());
        if (supervisor.getReportId() == null) {
            supervisor.setReportId(reportId);
        }

        List<PaymentTrackingSupervisorCertificationItem> detailRows = supervisorCertificationItemRepo
                .findByReportIdOrderByCatalogIdAsc(reportId);
        Map<Integer, Boolean> checkedByCatalogId = new HashMap<Integer, Boolean>();
        for (PaymentTrackingSupervisorCertificationItem row : detailRows) {
            checkedByCatalogId.put(row.getCatalogId(), Boolean.valueOf(Boolean.TRUE.equals(row.getChecked())));
        }
        List<PaymentTrackingCatalogSupervisorCertification> catalogRows = supervisorCertificationCatalogRepo
                .findByActiveTrueOrderByDisplayOrderAscItemNumberAsc();
        List<Map<String, Object>> outItems = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingCatalogSupervisorCertification row : catalogRows) {
            boolean checked = Boolean.TRUE.equals(checkedByCatalogId.get(row.getId()));
            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("catalogId", row.getId());
            item.put("itemNumber", row.getId());
            item.put("text", row.getCertificationText());
            item.put("checked", Boolean.valueOf(checked));
            item.put("appliesAllContracts", row.getAppliesAllContracts());
            item.put("requiresProfessionalServices", row.getRequiresProfessionalServices());
            item.put("paymentPhase", row.getPaymentPhase());
            item.put("displayOrder", row.getDisplayOrder());
            outItems.add(item);
        }

        Map<String, Object> result = new LinkedHashMap<String, Object>();
        result.put("id", supervisor.getId());
        result.put("reportId", supervisor.getReportId());
        result.put("certificationStatus", supervisor.getEstadoCertificacion());
        result.put("supervisorFile", supervisor.getArchivoSupervisor());
        result.put("supervisorFileId", supervisor.getArchivoSupervisorId());
        result.put("finalComments", supervisor.getComentariosFinales());
        result.put("createdAt", supervisor.getFechaCreacion());
        result.put("updatedAt", supervisor.getFechaModificacion());
        result.put("certificationItems", outItems);
        result.put("formDataPersisted", Boolean.valueOf(supervisor.getId() != null && !detailRows.isEmpty()));
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    private void persistSupervisorCertificationItems(Integer reportId,
            List<PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto> incomingItems,
            String currentUsername) {
        List<PaymentTrackingCatalogSupervisorCertification> catalogRows = supervisorCertificationCatalogRepo
                .findByActiveTrueOrderByDisplayOrderAscItemNumberAsc();
        Map<Integer, PaymentTrackingCatalogSupervisorCertification> catalogById = new HashMap<Integer, PaymentTrackingCatalogSupervisorCertification>();
        for (PaymentTrackingCatalogSupervisorCertification row : catalogRows) {
            catalogById.put(row.getId(), row);
        }

        List<PaymentTrackingSupervisorCertificationItem> existingRows = supervisorCertificationItemRepo
                .findByReportIdOrderByCatalogIdAsc(reportId);
        Map<Integer, PaymentTrackingSupervisorCertificationItem> existingByCatalogId = new HashMap<Integer, PaymentTrackingSupervisorCertificationItem>();
        for (PaymentTrackingSupervisorCertificationItem row : existingRows) {
            if (row.getCatalogId() != null) {
                existingByCatalogId.put(row.getCatalogId(), row);
            }
        }

        Map<Integer, PaymentTrackingSupervisorCertificationItem> detailRowsByCatalogId = new LinkedHashMap<Integer, PaymentTrackingSupervisorCertificationItem>();
        Set<Integer> incomingCatalogIds = new HashSet<Integer>();
        LocalDateTime now = LocalDateTime.now();

        if (incomingItems != null) {
            for (PaymentTrackingSupervisorCertificationRequestDto.CertificationItemDto item : incomingItems) {
                Integer catalogId = item.getCatalogId();
                if (catalogId == null || !catalogById.containsKey(catalogId)) {
                    continue;
                }

                incomingCatalogIds.add(catalogId);
                Boolean checked = item.getChecked();
                boolean checkedValue = checked != null && checked.booleanValue();

                PaymentTrackingSupervisorCertificationItem detail = existingByCatalogId.get(catalogId);
                if (detail == null) {
                    detail = new PaymentTrackingSupervisorCertificationItem();
                    detail.setReportId(reportId);
                    detail.setCatalogId(catalogId);
                    detail.setCreatedBy(currentUsername);
                    detail.setCreatedAt(now);
                } else {
                    detail.setUpdatedBy(currentUsername);
                    detail.setUpdatedAt(now);
                }
                detail.setChecked(Boolean.valueOf(checkedValue));
                detailRowsByCatalogId.put(catalogId, detail);
            }
        }

        List<PaymentTrackingSupervisorCertificationItem> detailRows = new ArrayList<PaymentTrackingSupervisorCertificationItem>(
                detailRowsByCatalogId.values());
        if (!detailRows.isEmpty()) {
            supervisorCertificationItemRepo.saveAll(detailRows);
        }

        List<PaymentTrackingSupervisorCertificationItem> rowsToDelete = new ArrayList<PaymentTrackingSupervisorCertificationItem>();
        for (PaymentTrackingSupervisorCertificationItem existing : existingRows) {
            Integer catalogId = existing.getCatalogId();
            if (catalogId == null || !incomingCatalogIds.contains(catalogId)) {
                rowsToDelete.add(existing);
            }
        }
        if (!rowsToDelete.isEmpty()) {
            supervisorCertificationItemRepo.deleteAll(rowsToDelete);
        }
    }

    private void markReportStepCompleted(PaymentTrackingReport report, String stepColumn, String currentUsername) {
        if (report == null) {
            return;
        }
        if ("paso_supervisor_completado".equals(stepColumn)) {
            report.setSupervisorStepCompleted(Boolean.TRUE);
            report.setEstado(Constantes.PAYMENT_TRACKING_STATUS_COMPLETADO);
        }
        report.setUpdatedAt(LocalDateTime.now());
        report.setUpdatedBy(currentUsername);
        reportService.save(report);
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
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
}
