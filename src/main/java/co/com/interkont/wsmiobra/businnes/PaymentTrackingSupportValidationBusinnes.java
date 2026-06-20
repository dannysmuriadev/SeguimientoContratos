package co.com.interkont.wsmiobra.businnes;

import java.math.BigDecimal;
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
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupportValidationRequestDto;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationAdminHeader;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationApproval;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationSpgrDetail;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupportValidationUngrdDetail;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupportValidationAdminHeaderRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupportValidationApprovalRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupportValidationSpgrDetailRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupportValidationUngrdDetailRepository;
import co.com.interkont.wsmiobra.repository.projection.SupportValidationAssignmentView;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingSupportValidationBusinnes {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentTrackingSupportValidationBusinnes.class);

    @Autowired
    private PaymentTrackingReportService reportService;

    @Autowired
    private PaymentTrackingSupportValidationAdminHeaderRepository supportValidationAdminHeaderRepo;

    @Autowired
    private PaymentTrackingSupportValidationUngrdDetailRepository supportValidationUngrdRepo;

    @Autowired
    private PaymentTrackingSupportValidationSpgrDetailRepository supportValidationSpgrRepo;

    @Autowired
    private PaymentTrackingSupportValidationApprovalRepository supportValidationApprovalRepo;

    @Autowired
    private PaymentTrackingAlarmDispatcher alarmDispatcher;

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupportValidation(Integer reportId, PaymentTrackingSupportValidationRequestDto payload) {
        try {
            Optional<PaymentTrackingReport> find = reportService.findById(reportId);
            if (!find.isPresent()) {
                return buildErrorResponse(HttpStatus.NOT_FOUND, "No se encontró el reporte.");
            }

            PaymentTrackingReport report = find.get();
            initializeSupportValidationApprovalsIfNeeded(report);

            String updatedBy = SecurityUserContext.getCurrentUsernameOrSystem();
            String action = payload.getAction();
            Integer currentSupportTypeId = payload.getCurrentSupportTypeId();
            Integer currentThirdPartyId = payload.getCurrentThirdPartyId();
            if (action != null && Constantes.PAYMENT_TRACKING_ACTION_RETURN_TO_CONTRACTOR.equalsIgnoreCase(action.trim())) {
                if (currentSupportTypeId == null || currentThirdPartyId == null) {
                    return buildErrorResponse(HttpStatus.BAD_REQUEST,
                            "Los campos currentSupportTypeId y currentThirdPartyId son obligatorios.");
                }
                String returnObservation = firstNonBlank(payload.getObservation(), payload.getComments(),
                        payload.getObservations());
                boolean actorFound = resetSupportApprovalsForReturn(reportId, currentSupportTypeId, currentThirdPartyId,
                        returnObservation, updatedBy);
                if (!actorFound) {
                    return buildErrorResponse(HttpStatus.BAD_REQUEST,
                            "No se encontró configuración de aprobación para el rol de apoyo actual.");
                }
                updateReportStatus(report, Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO, updatedBy);
                return returnSupportValidationAndTriggerAlarms(reportId, report, true);
            }

            if (currentSupportTypeId == null || currentThirdPartyId == null) {
                return buildErrorResponse(HttpStatus.BAD_REQUEST,
                        "Los campos currentSupportTypeId y currentThirdPartyId son obligatorios.");
            }
            String unitExecutor = payload.getUnitExecutor();
            List<Map<String, Object>> administrativeDetailsPayload = safeMapList(payload.getAdministrativeDetails());
            List<Map<String, Object>> ungrdDetailsPayload = safeMapList(payload.getUngrdDetails());
            List<Map<String, Object>> spgrDetailsPayload = safeMapList(payload.getSpgrDetails());
            boolean includeAdminDetails = !administrativeDetailsPayload.isEmpty()
                    || !ungrdDetailsPayload.isEmpty()
                    || !spgrDetailsPayload.isEmpty();

            Optional<PaymentTrackingSupportValidationApproval> approvalFind = supportValidationApprovalRepo
                    .findByReportIdAndSupportTypeIdAndThirdPartyId(reportId, currentSupportTypeId, currentThirdPartyId);
            if (!approvalFind.isPresent()) {
                return buildErrorResponse(HttpStatus.BAD_REQUEST,
                        "No se encontró configuración de aprobación para el rol de apoyo actual.");
            }

            PaymentTrackingSupportValidationApproval approval = approvalFind.get();
            List<Map<String, Object>> supportApprovalsPayload = safeMapList(payload.getSupportApprovals());
            String unauthorizedMessage = validateCrossRoleMutationAttempt(
                    reportId,
                    currentSupportTypeId,
                    currentThirdPartyId,
                    supportApprovalsPayload);
            if (unauthorizedMessage != null) {
                return buildErrorResponse(HttpStatus.BAD_REQUEST, unauthorizedMessage);
            }

            if (currentSupportTypeId.intValue() == 4) {
                saveAdministrativeDetails(reportId, updatedBy, unitExecutor, includeAdminDetails,
                        administrativeDetailsPayload, ungrdDetailsPayload, spgrDetailsPayload);
            } else if (includeAdminDetails) {
                return buildErrorResponse(HttpStatus.BAD_REQUEST,
                        "Solo el rol Administrativo puede guardar detalles administrativos.");
            }

            String status = normalizeSupportValidationState(
                    firstNonBlank(payload.getApprovalStatus(), payload.getStatus(), payload.getValidationStatus()),
                    payload.getApproved(),
                    approval.getStatus());
            approval.setStatus(status);
            approval.setObservation(firstNonBlank(payload.getObservation(), payload.getComments(), payload.getObservations()));
            approval.setStatusDate(LocalDateTime.now());
            approval.setUpdatedBy(updatedBy);
            approval.setUpdatedAt(LocalDateTime.now());
            supportValidationApprovalRepo.save(approval);

            boolean sendToSupervisor = payload.getSendToSupervisor() != null
                    && payload.getSendToSupervisor().booleanValue();
            if (!sendToSupervisor) {
                sendToSupervisor = action != null
                        && Constantes.PAYMENT_TRACKING_ACTION_SEND_TO_SUPERVISOR.equalsIgnoreCase(action.trim());
            }

            if (sendToSupervisor) {
                String sendValidationError = validateSendToSupervisorPreconditions(reportId, currentSupportTypeId,
                        currentThirdPartyId);
                if (sendValidationError != null) {
                    return buildErrorResponse(HttpStatus.BAD_REQUEST, sendValidationError);
                }
            }

            return returnSupportValidationAndTriggerAlarms(reportId, report, false);
        } catch (Exception e) {
            return buildErrorResponse(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    public ResponseEntity<?> getSupportValidation(Integer reportId) {
        Optional<PaymentTrackingReport> find = reportService.findById(reportId);
        if (!find.isPresent()) {
            return buildErrorResponse(HttpStatus.NOT_FOUND, "No se encontró el reporte.");
        }

        PaymentTrackingReport report = find.get();
        initializeSupportValidationApprovalsIfNeeded(report);

        Optional<PaymentTrackingSupportValidationAdminHeader> headerFind = supportValidationAdminHeaderRepo.findByReportId(reportId);
        PaymentTrackingSupportValidationAdminHeader header = headerFind.orElse(null);
        List<PaymentTrackingSupportValidationUngrdDetail> ungrdDetails = header == null
                ? new ArrayList<PaymentTrackingSupportValidationUngrdDetail>()
                : supportValidationUngrdRepo.findByHeaderIdOrderByIdAsc(header.getId());
        List<PaymentTrackingSupportValidationSpgrDetail> spgrDetails = header == null
                ? new ArrayList<PaymentTrackingSupportValidationSpgrDetail>()
                : supportValidationSpgrRepo.findByHeaderIdOrderByIdAsc(header.getId());
        List<PaymentTrackingSupportValidationApproval> approvals = supportValidationApprovalRepo
                .findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(reportId);
        List<SupportValidationAssignmentView> assignments = supportValidationApprovalRepo
                .findAssignmentsByContractId(report.getContratoId());

        Map<String, String> namesByRoleAndUser = new HashMap<String, String>();
        for (SupportValidationAssignmentView assignment : assignments) {
            if (assignment.getSupportTypeId() == null || assignment.getThirdPartyId() == null) {
                continue;
            }
            namesByRoleAndUser.put(
                    assignment.getSupportTypeId() + "|" + assignment.getThirdPartyId(),
                    assignment.getFullName());
        }

        List<Map<String, Object>> outUngrd = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingSupportValidationUngrdDetail row : ungrdDetails) {
            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("id", row.getId());
            item.put("headerId", row.getHeaderId());
            item.put("rubroCode", row.getRubroCode());
            item.put("rubroDescription", row.getRubroDescription());
            item.put("budgetUseId", row.getBudgetUseId());
            item.put("budgetUseDescription", row.getBudgetUseDescription());
            item.put("obligatedValue", row.getObligatedValue());
            outUngrd.add(item);
        }

        List<Map<String, Object>> outSpgr = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingSupportValidationSpgrDetail row : spgrDetails) {
            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("id", row.getId());
            item.put("headerId", row.getHeaderId());
            item.put("bpinCode", row.getBpinCode());
            item.put("bpinDescription", row.getBpinDescription());
            item.put("obligatedValue", row.getObligatedValue());
            outSpgr.add(item);
        }

        List<Map<String, Object>> outAdministrative = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> outBudgetItems = new ArrayList<Map<String, Object>>();
        if (header != null && Constantes.PAYMENT_TRACKING_UNIT_SPGR.equalsIgnoreCase(header.getUnitExecutor())) {
            for (PaymentTrackingSupportValidationSpgrDetail row : spgrDetails) {
                Map<String, Object> item = new LinkedHashMap<String, Object>();
                item.put("id", row.getId());
                item.put("headerId", row.getHeaderId());
                item.put("unitExecutor", Constantes.PAYMENT_TRACKING_UNIT_SPGR);
                item.put("rubroCode", row.getBpinCode());
                item.put("budgetUseId", row.getBpinDescription());
                item.put("obligatedValue", row.getObligatedValue());
                outAdministrative.add(item);

                Map<String, Object> rubroItem = new LinkedHashMap<String, Object>();
                rubroItem.put("id", row.getId());
                rubroItem.put("code", row.getBpinCode());
                rubroItem.put("description", row.getBpinDescription());
                rubroItem.put("value", row.getObligatedValue());
                rubroItem.put("unitExecutor", Constantes.PAYMENT_TRACKING_UNIT_SPGR);
                outBudgetItems.add(rubroItem);
            }
        } else if (header != null && Constantes.PAYMENT_TRACKING_UNIT_UNGRD.equalsIgnoreCase(header.getUnitExecutor())) {
            for (PaymentTrackingSupportValidationUngrdDetail row : ungrdDetails) {
                Map<String, Object> item = new LinkedHashMap<String, Object>();
                item.put("id", row.getId());
                item.put("headerId", row.getHeaderId());
                item.put("unitExecutor", Constantes.PAYMENT_TRACKING_UNIT_UNGRD);
                item.put("rubroCode", row.getRubroCode());
                item.put("rubroDescription", row.getRubroDescription());
                item.put("budgetUseId", row.getBudgetUseId());
                item.put("budgetUseDescription", row.getBudgetUseDescription());
                item.put("obligatedValue", row.getObligatedValue());
                outAdministrative.add(item);

                Map<String, Object> rubroItem = new LinkedHashMap<String, Object>();
                rubroItem.put("id", row.getId());
                rubroItem.put("code", row.getRubroCode());
                rubroItem.put("description", row.getRubroDescription());
                rubroItem.put("budgetUseDescription", row.getBudgetUseDescription());
                rubroItem.put("value", row.getObligatedValue());
                rubroItem.put("unitExecutor", Constantes.PAYMENT_TRACKING_UNIT_UNGRD);
                outBudgetItems.add(rubroItem);
            }
        }

        List<Map<String, Object>> outApprovals = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> outSupportApprovals = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingSupportValidationApproval row : approvals) {
            String roleKey = row.getSupportTypeId() + "|" + row.getThirdPartyId();
            String roleName = supportRoleName(row.getSupportTypeId());
            String fullName = namesByRoleAndUser.get(roleKey);

            Map<String, Object> item = new LinkedHashMap<String, Object>();
            item.put("id", row.getId());
            item.put("reportId", row.getReportId());
            item.put("thirdPartyId", row.getThirdPartyId());
            item.put("supportTypeId", row.getSupportTypeId());
            item.put("roleName", roleName);
            item.put("fullName", fullName);
            item.put("status", row.getStatus());
            item.put("observation", row.getObservation());
            item.put("statusDate", row.getStatusDate());
            item.put("createdBy", row.getCreatedBy());
            item.put("createdAt", row.getCreatedAt());
            item.put("updatedBy", row.getUpdatedBy());
            item.put("updatedAt", row.getUpdatedAt());
            outApprovals.add(item);

            Map<String, Object> supportItem = new LinkedHashMap<String, Object>();
            supportItem.put("thirdPartyId", row.getThirdPartyId());
            supportItem.put("supportTypeId", row.getSupportTypeId());
            supportItem.put("role", roleName);
            supportItem.put("name", fullName);
            supportItem.put("approved",
                    Constantes.PAYMENT_TRACKING_STATUS_APROBADO.equalsIgnoreCase(row.getStatus()));
            supportItem.put("status", row.getStatus());
            supportItem.put("observation", row.getObservation());
            supportItem.put("statusDate", row.getStatusDate());
            outSupportApprovals.add(supportItem);
        }

        Map<String, Object> result = new LinkedHashMap<String, Object>();
        result.put("reportId", reportId);
        result.put("contractId", report.getContratoId());
        result.put("headerId", header == null ? null : header.getId());
        result.put("unitExecutor", header == null ? null : header.getUnitExecutor());
        result.put("ungrdDetails", outUngrd);
        result.put("spgrDetails", outSpgr);
        result.put("administrativeDetails", outAdministrative);
        result.put("budgetItems", outBudgetItems);
        result.put("roleApprovals", outApprovals);
        result.put("supportApprovals", outSupportApprovals);
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    @Transactional
    public void initializeSupportValidationApprovalsIfNeeded(PaymentTrackingReport report) {
        if (report == null || report.getId() == null) {
            return;
        }
        if (report.getContratoId() == null || report.getContratoId().trim().isEmpty()) {
            return;
        }

        List<SupportValidationAssignmentView> assignments = supportValidationApprovalRepo
                .findAssignmentsByContractId(report.getContratoId());
        if (assignments == null || assignments.isEmpty()) {
            return;
        }

        List<PaymentTrackingSupportValidationApproval> existingApprovals = supportValidationApprovalRepo
                .findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(report.getId());
        Set<String> uniqueKeys = new HashSet<String>();
        for (PaymentTrackingSupportValidationApproval existing : existingApprovals) {
            if (existing.getSupportTypeId() == null || existing.getThirdPartyId() == null) {
                continue;
            }
            uniqueKeys.add(existing.getSupportTypeId() + "|" + existing.getThirdPartyId());
        }

        List<PaymentTrackingSupportValidationApproval> approvals = new ArrayList<PaymentTrackingSupportValidationApproval>();
        for (SupportValidationAssignmentView item : assignments) {
            if (item.getSupportTypeId() == null || item.getThirdPartyId() == null) {
                continue;
            }
            String key = item.getSupportTypeId() + "|" + item.getThirdPartyId();
            if (uniqueKeys.contains(key)) {
                continue;
            }
            uniqueKeys.add(key);

            PaymentTrackingSupportValidationApproval approval = new PaymentTrackingSupportValidationApproval();
            approval.setReportId(report.getId());
            approval.setSupportTypeId(item.getSupportTypeId());
            approval.setThirdPartyId(item.getThirdPartyId());
            approval.setStatus(Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE);
            approval.setStatusDate(null);
            approval.setCreatedBy(SecurityUserContext.getCurrentUsernameOrSystem());
            approval.setCreatedAt(LocalDateTime.now());
            approvals.add(approval);
        }
        if (!approvals.isEmpty()) {
            supportValidationApprovalRepo.saveAll(approvals);
        }
    }

    public void resetAllSupportApprovalsToPending(Integer reportId, String updatedBy) {
        List<PaymentTrackingSupportValidationApproval> approvals = supportValidationApprovalRepo
                .findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(reportId);
        if (approvals == null || approvals.isEmpty()) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        for (PaymentTrackingSupportValidationApproval item : approvals) {
            item.setStatus(Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE);
            item.setObservation(null);
            item.setStatusDate(now);
            item.setUpdatedBy(updatedBy);
            item.setUpdatedAt(now);
        }
        supportValidationApprovalRepo.saveAll(approvals);
    }

    public boolean resetSupportApprovalsForReturn(
            Integer reportId,
            Integer currentSupportTypeId,
            Integer currentThirdPartyId,
            String observation,
            String updatedBy) {
        List<PaymentTrackingSupportValidationApproval> approvals = supportValidationApprovalRepo
                .findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(reportId);
        if (approvals == null || approvals.isEmpty()) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        boolean actorFound = false;
        for (PaymentTrackingSupportValidationApproval item : approvals) {
            boolean isActor = item.getSupportTypeId() != null
                    && item.getThirdPartyId() != null
                    && item.getSupportTypeId().equals(currentSupportTypeId)
                    && item.getThirdPartyId().equals(currentThirdPartyId);
            if (isActor) {
                actorFound = true;
                item.setStatus(Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO);
                item.setObservation(observation);
            } else {
                item.setStatus(Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE);
                item.setObservation(null);
            }
            item.setStatusDate(now);
            item.setUpdatedBy(updatedBy);
            item.setUpdatedAt(now);
        }
        supportValidationApprovalRepo.saveAll(approvals);
        return actorFound;
    }

    public void updateReportStatus(PaymentTrackingReport report, String status, String updatedBy) {
        if (report == null) {
            return;
        }
        report.setEstado(status);
        report.setUpdatedAt(LocalDateTime.now());
        report.setUpdatedBy(updatedBy);
        reportService.save(report);
    }

    public String supportRoleName(Integer tipoApoyoId) {
        if (tipoApoyoId == null) {
            return "Desconocido";
        }
        if (tipoApoyoId.intValue() == 1) {
            return "Técnico";
        }
        if (tipoApoyoId.intValue() == 2) {
            return "Jurídico";
        }
        if (tipoApoyoId.intValue() == 3) {
            return "Financiero";
        }
        if (tipoApoyoId.intValue() == 4) {
            return "Administrativo";
        }
        return "Desconocido";
    }

    private ResponseEntity<ResponseGeneric> buildErrorResponse(HttpStatus statusCode, String message) {
        ResponseGeneric response = new ResponseGeneric();
        response.setStatus(false);
        response.setStatusText("Error");
        response.setMessage(message);
        return new ResponseEntity<ResponseGeneric>(response, statusCode);
    }

    private List<Map<String, Object>> safeMapList(List<Map<String, Object>> source) {
        if (source == null) {
            return new ArrayList<Map<String, Object>>();
        }
        return source;
    }

    private String firstNonBlank(String... values) {
        if (values == null) {
            return null;
        }
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
        }
        return null;
    }

    private void saveAdministrativeDetails(
            Integer reportId,
            String updatedBy,
            String unitExecutor,
            boolean includeAdminDetails,
            List<Map<String, Object>> administrativeDetailsPayload,
            List<Map<String, Object>> ungrdDetailsPayload,
            List<Map<String, Object>> spgrDetailsPayload) {
        PaymentTrackingSupportValidationAdminHeader header = supportValidationAdminHeaderRepo.findByReportId(reportId)
                .orElse(new PaymentTrackingSupportValidationAdminHeader());
        boolean isNewHeader = header.getId() == null;
        header.setReportId(reportId);
        header.setUnitExecutor(defaultString(unitExecutor, Constantes.PAYMENT_TRACKING_UNIT_UNGRD).trim().toUpperCase());
        if (isNewHeader) {
            header.setCreatedBy(updatedBy);
            header.setCreatedAt(LocalDateTime.now());
        } else {
            header.setUpdatedBy(updatedBy);
            header.setUpdatedAt(LocalDateTime.now());
        }
        header = supportValidationAdminHeaderRepo.save(header);

        supportValidationUngrdRepo.deleteByHeaderId(header.getId());
        supportValidationSpgrRepo.deleteByHeaderId(header.getId());
        if (!includeAdminDetails) {
            return;
        }

        if (Constantes.PAYMENT_TRACKING_UNIT_SPGR.equalsIgnoreCase(header.getUnitExecutor())) {
            List<Map<String, Object>> spgrDetails = !spgrDetailsPayload.isEmpty()
                    ? spgrDetailsPayload
                    : administrativeDetailsPayload;
            for (Map<String, Object> row : spgrDetails) {
                String rowUnit = readStringAny(row, "unitExecutor");
                if (rowUnit != null && !Constantes.PAYMENT_TRACKING_UNIT_SPGR.equalsIgnoreCase(rowUnit)) {
                    continue;
                }
                String bpinCode = readStringAny(row, "bpinCode", "rubroCode");
                if (bpinCode == null || bpinCode.trim().isEmpty()) {
                    continue;
                }
                PaymentTrackingSupportValidationSpgrDetail detail = new PaymentTrackingSupportValidationSpgrDetail();
                detail.setHeaderId(header.getId());
                detail.setBpinCode(bpinCode);
                detail.setBpinDescription(readStringAny(row, "bpinDescription", "budgetUseId"));
                BigDecimal obligatedValue = readBigDecimal(row, "obligatedValue");
                detail.setObligatedValue(obligatedValue == null ? BigDecimal.ZERO : obligatedValue);
                detail.setCreatedBy(updatedBy);
                detail.setCreatedAt(LocalDateTime.now());
                supportValidationSpgrRepo.save(detail);
            }
            return;
        }

        if (Constantes.PAYMENT_TRACKING_UNIT_UNGRD.equalsIgnoreCase(header.getUnitExecutor())) {
            List<Map<String, Object>> ungrdDetails = !ungrdDetailsPayload.isEmpty()
                    ? ungrdDetailsPayload
                    : administrativeDetailsPayload;
            for (Map<String, Object> row : ungrdDetails) {
                String rowUnit = readStringAny(row, "unitExecutor");
                if (rowUnit != null && !Constantes.PAYMENT_TRACKING_UNIT_UNGRD.equalsIgnoreCase(rowUnit)) {
                    continue;
                }
                String rubroCode = readString(row, "rubroCode");
                if (rubroCode == null || rubroCode.trim().isEmpty()) {
                    continue;
                }
                PaymentTrackingSupportValidationUngrdDetail detail = new PaymentTrackingSupportValidationUngrdDetail();
                detail.setHeaderId(header.getId());
                detail.setRubroCode(rubroCode);
                detail.setRubroDescription(readStringAny(row, "rubroDescription", "positionUseDescription"));
                detail.setBudgetUseId(readString(row, "budgetUseId"));
                detail.setBudgetUseDescription(readStringAny(row, "budgetUseDescription", "budgetUseLabel"));
                BigDecimal obligatedValue = readBigDecimal(row, "obligatedValue");
                detail.setObligatedValue(obligatedValue == null ? BigDecimal.ZERO : obligatedValue);
                detail.setCreatedBy(updatedBy);
                detail.setCreatedAt(LocalDateTime.now());
                supportValidationUngrdRepo.save(detail);
            }
        }
    }

    private String validateCrossRoleMutationAttempt(
            Integer reportId,
            Integer currentSupportTypeId,
            Integer currentThirdPartyId,
            List<Map<String, Object>> supportApprovalsPayload) {
        if (supportApprovalsPayload == null || supportApprovalsPayload.isEmpty()) {
            return null;
        }

        for (Map<String, Object> item : supportApprovalsPayload) {
            Integer supportTypeId = readInteger(item, "supportTypeId");
            Integer thirdPartyId = readInteger(item, "thirdPartyId");
            if (supportTypeId == null || thirdPartyId == null) {
                continue;
            }
            boolean isCurrentRole = supportTypeId.equals(currentSupportTypeId)
                    && thirdPartyId.equals(currentThirdPartyId);
            if (isCurrentRole) {
                continue;
            }

            /*Optional<PaymentTrackingSupportValidationApproval> otherFind = supportValidationApprovalRepo
                    .findByReportIdAndSupportTypeIdAndThirdPartyId(reportId, supportTypeId, thirdPartyId);
            if (!otherFind.isPresent()) {
                continue;
            }
            PaymentTrackingSupportValidationApproval persisted = otherFind.get();
            String incomingStatus = normalizeSupportValidationState(
                    readStringAny(item, "status"),
                    readBoolean(item, "approved"),
                    persisted.getStatus());
            String persistedStatus = normalizeSupportValidationState(
                    persisted.getStatus(),
                    null,
                    persisted.getStatus());
            if (!incomingStatus.equals(persistedStatus)) {
                return "Solo el rol de apoyo actual puede actualizar el estado de aprobación.";
            }

            if (item.containsKey("observation")) {
                String incomingObservation = defaultString(readStringAny(item, "observation"), "").trim();
                String persistedObservation = defaultString(persisted.getObservation(), "").trim();
                if (!incomingObservation.equals(persistedObservation)) {
                    return "Solo el rol de apoyo actual puede actualizar las observaciones de aprobación.";
                }
            }*/
        }
        return null;
    }

    private String validateSendToSupervisorPreconditions(
            Integer reportId,
            Integer currentSupportTypeId,
            Integer currentThirdPartyId) {
        if (currentSupportTypeId == null || currentSupportTypeId.intValue() != 4) {
            return "Solo el rol Administrativo puede enviar el reporte al supervisor.";
        }

        Optional<PaymentTrackingSupportValidationApproval> currentFind = supportValidationApprovalRepo
                .findByReportIdAndSupportTypeIdAndThirdPartyId(reportId, currentSupportTypeId, currentThirdPartyId);
        if (!currentFind.isPresent()) {
            return "No se encontró configuración de aprobación para el rol de apoyo actual.";
        }

        PaymentTrackingSupportValidationApproval currentApproval = currentFind.get();
        if (!Constantes.PAYMENT_TRACKING_STATUS_APROBADO
                .equalsIgnoreCase(defaultString(currentApproval.getStatus(), ""))) {
            return "El rol Administrativo debe estar en estado APROBADO antes de enviar al supervisor.";
        }

        List<PaymentTrackingSupportValidationApproval> approvals = supportValidationApprovalRepo
                .findByReportIdOrderBySupportTypeIdAscThirdPartyIdAsc(reportId);
        if (approvals == null || approvals.isEmpty()) {
            return "No hay aprobaciones de apoyo configuradas para este reporte.";
        }

        for (PaymentTrackingSupportValidationApproval item : approvals) {
            String status = defaultString(item.getStatus(), "").trim().toUpperCase();
            if (!Constantes.PAYMENT_TRACKING_STATUS_APROBADO.equals(status)) {
                return "Todos los roles de apoyo deben estar en estado APROBADO antes de enviar al supervisor.";
            }
        }

        return null;
    }

    private String normalizeSupportValidationState(String explicitState, Boolean approvedFlag, String fallbackState) {
        if (explicitState != null && !explicitState.trim().isEmpty()) {
            String upper = explicitState.trim().toUpperCase();
            if (Constantes.PAYMENT_TRACKING_STATUS_APROBADO.equals(upper)
                    || Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE.equals(upper)
                    || Constantes.PAYMENT_TRACKING_STATUS_DEVUELTO.equals(upper)) {
                return upper;
            }
        }
        if (approvedFlag != null) {
            return approvedFlag.booleanValue() ? Constantes.PAYMENT_TRACKING_STATUS_APROBADO
                    : Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE;
        }
        if (fallbackState != null && !fallbackState.trim().isEmpty()) {
            return fallbackState.trim().toUpperCase();
        }
        return Constantes.PAYMENT_TRACKING_STATUS_PENDIENTE;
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

    private BigDecimal readBigDecimal(Map<String, Object> payload, String key) {
        Object value = payload.get(key);
        if (value == null) {
            return null;
        }
        String raw = String.valueOf(value).trim();
        if (raw.isEmpty()) {
            return null;
        }
        return new BigDecimal(raw);
    }

    private String defaultString(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }

    private ResponseEntity<?> returnSupportValidationAndTriggerAlarms(
            Integer reportId,
            PaymentTrackingReport report,
            boolean returnToContractor) {
        ResponseEntity<?> response = getSupportValidation(reportId);
        if (response != null && response.getStatusCode() == HttpStatus.OK) {
            Integer contratoId = parseContratoId(report == null ? null : report.getContratoId());
            if (contratoId != null) {
                try {
                    if (returnToContractor) {
                        // En devolución desde apoyos se notifica a contratista y apoyos.
                        alarmDispatcher.dispatch(PaymentTrackingAlarmType.CONTRACTOR_32, contratoId);
                        alarmDispatcher.dispatch(PaymentTrackingAlarmType.SUPPORTS_33, contratoId);
                    } else {
                        alarmDispatcher.dispatch(PaymentTrackingAlarmType.SUPERVISOR_34, contratoId);
                    }
                } catch (Exception ex) {
                    LOGGER.error("Error al despachar alarmas de support-validation reportId={}", reportId, ex);
                }
            }
        }
        
        return response;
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
