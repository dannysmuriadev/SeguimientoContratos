package co.com.interkont.wsmiobra.businnes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import co.com.interkont.wsmiobra.config.SecurityUserContext;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingAheExecutionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingPilaRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingRetentionRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingSupplementaryRequestDto;
import co.com.interkont.wsmiobra.dto.paymenttracking.PaymentTrackingTrackingRequestDto;
import co.com.interkont.wsmiobra.models.PaymentTrackingAheDelivery;
import co.com.interkont.wsmiobra.models.PaymentTrackingExecutionLocation;
import co.com.interkont.wsmiobra.models.PaymentTrackingObligation;
import co.com.interkont.wsmiobra.models.PaymentTrackingReport;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepAheExecution;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepPila;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepRetention;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepSupplementary;
import co.com.interkont.wsmiobra.models.PaymentTrackingStepTracking;
import co.com.interkont.wsmiobra.models.PaymentTrackingSupplementarySupport;
import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.repository.PaymentTrackingAheDeliveryRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingExecutionLocationRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingObligationRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingObligationRepository.TrackingObligationView;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepAheExecutionRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepPilaRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepRetentionRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepSupplementaryRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingStepTrackingRepository;
import co.com.interkont.wsmiobra.repository.PaymentTrackingSupplementarySupportRepository;
import co.com.interkont.wsmiobra.service.PaymentTrackingReportService;

@Component
public class PaymentTrackingFormStepsBusinnes {

    @Autowired
    private PaymentTrackingReportService reportService;

    @Autowired
    private PaymentTrackingStepTrackingRepository stepTrackingRepo;

    @Autowired
    private PaymentTrackingObligationRepository obligationRepo;

    @Autowired
    private PaymentTrackingExecutionLocationRepository executionLocationRepo;

    @Autowired
    private PaymentTrackingStepRetentionRepository stepRetentionRepo;

    @Autowired
    private PaymentTrackingStepAheExecutionRepository stepAheRepo;

    @Autowired
    private PaymentTrackingAheDeliveryRepository aheDeliveryRepo;

    @Autowired
    private PaymentTrackingStepPilaRepository stepPilaRepo;

    @Autowired
    private PaymentTrackingStepSupplementaryRepository stepSupplementaryRepo;

    @Autowired
    private PaymentTrackingSupplementarySupportRepository supplementarySupportRepo;

    @Transactional
    public ResponseEntity<?> saveOrUpdateTracking(Integer reportId, PaymentTrackingTrackingRequestDto payload) {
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

            PaymentTrackingStepTracking tracking = stepTrackingRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepTracking());

            tracking.setReportId(reportId);
            LocalDate startDate = readDate(payload.getStartDate());
            LocalDate endDate = readDate(payload.getEndDate());
            tracking.setFechaInicio(startDate != null ? startDate
                    : (tracking.getFechaInicio() != null ? tracking.getFechaInicio() : report.getStartDate()));
            tracking.setFechaFin(endDate != null ? endDate
                    : (tracking.getFechaFin() != null ? tracking.getFechaFin() : report.getEndDate()));
            tracking.setTipoPago(payload.getPaymentType());
            tracking.setNumeroPago(payload.getPaymentNumber());
            tracking.setTotalPagos(payload.getPaymentTotal());
            tracking.setValorPago(payload.getPaymentValue());
            tracking.setEsFacturadorElectronico(payload.getIsElectronicBiller());
            tracking.setModificaDeclaracionRetencion(payload.getModifyRetentionDecl());
            tracking.setNumeroFactura(payload.getInvoiceNumber());
            tracking.setFechaFactura(readDate(payload.getInvoiceDate()));
            tracking.setValorIva(payload.getInvoiceIva());
            tracking.setTieneRetegarantia(payload.getHasRetegarantia());
            tracking.setValorRetegarantia(payload.getRetegarantiaValue());
            tracking.setPorcentajeRetegarantia(payload.getRetegarantiaPercent());
            tracking.setNumeroRatificacion(payload.getRatificationNumber());
            if (tracking.getId() == null) {
                tracking.setFechaCreacion(LocalDateTime.now());
            } else {
                tracking.setFechaModificacion(LocalDateTime.now());
            }
            if (tracking.getFechaInicio() == null || tracking.getFechaFin() == null) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("Los campos startDate y endDate son obligatorios.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
            }
            tracking = stepTrackingRepo.save(tracking);

            List<PaymentTrackingTrackingRequestDto.TrackingObligationDto> obligationsPayload = payload.getObligations();
            boolean hasObligations = obligationsPayload != null;
            if (hasObligations) {
                obligationRepo.deleteByTrackingId(tracking.getId());
            }
            if (hasObligations) {
                for (int i = 0; i < obligationsPayload.size(); i++) {
                    PaymentTrackingTrackingRequestDto.TrackingObligationDto item = obligationsPayload.get(i);
                    PaymentTrackingObligation obligation = new PaymentTrackingObligation();
                    obligation.setTrackingId(tracking.getId());
                    obligation.setReportId(reportId);
                    obligation.setDescripcion(item.getDescription());
                    obligation.setActividad(item.getActivity());
                    obligation.setSoporte(item.getSupport());
                    ObligationProgress progress = normalizeObligationProgress(item.getPercentage(), item.getCompleted());
                    obligation.setPorcentaje(progress.percentage);
                    obligation.setCompletado(progress.completed);
                    Integer order = item.getOrder();
                    obligation.setOrden(order == null ? Integer.valueOf(i + 1) : order);
                    obligationRepo.save(obligation);
                }
            }

            List<PaymentTrackingTrackingRequestDto.TrackingExecutionLocationDto> executionLocationsPayload = payload
                    .getExecutionLocations();
            boolean hasExecutionLocations = executionLocationsPayload != null;
            if (hasExecutionLocations) {
                executionLocationRepo.deleteByTrackingId(tracking.getId());
            }
            if (hasExecutionLocations) {
                for (PaymentTrackingTrackingRequestDto.TrackingExecutionLocationDto item : executionLocationsPayload) {
                    PaymentTrackingExecutionLocation location = new PaymentTrackingExecutionLocation();
                    location.setTrackingId(tracking.getId());
                    location.setContratoId(item.getContractId() == null || item.getContractId().trim().isEmpty()
                            ? report.getContratoId()
                            : item.getContractId());
                    location.setDepartamento(item.getDepartment());
                    location.setMunicipio(item.getMunicipality());
                    location.setPorcentajeInversion(item.getPercentage());
                    executionLocationRepo.save(location);
                }
            }

            report.setTrackingStepCompleted(Boolean.TRUE);
            if (tracking.getFechaInicio() != null) {
                report.setStartDate(tracking.getFechaInicio());
            }
            if (tracking.getFechaFin() != null) {
                report.setEndDate(tracking.getFechaFin());
            }
            if (tracking.getTipoPago() != null) {
                report.setPaymentType(tracking.getTipoPago());
            }
            if (tracking.getNumeroPago() != null) {
                report.setPaymentNumber(tracking.getNumeroPago());
            }
            if (tracking.getTotalPagos() != null && !tracking.getTotalPagos().trim().isEmpty()) {
                report.setPaymentTotal(tracking.getTotalPagos().trim());
            }
            if (tracking.getValorPago() != null) {
                report.setPaymentValue(tracking.getValorPago());
            }
            report.setUpdatedAt(LocalDateTime.now());
            report.setUpdatedBy(currentUsername);
            reportService.save(report);

            return getTracking(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getTracking(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingReport> reportFind = reportService.findById(reportId);
        if (!reportFind.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }

        Optional<PaymentTrackingStepTracking> find = stepTrackingRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso tracking.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }

        PaymentTrackingReport report = reportFind.get();
        PaymentTrackingStepTracking tracking = find.get();
        List<TrackingObligationView> obligations = obligationRepo.findTrackingObligationsWithContractCatalog(
                report.getContratoId(),
                tracking.getId());
        List<PaymentTrackingExecutionLocation> locations = executionLocationRepo.findByTrackingIdOrderByIdAsc(tracking.getId());

        Map<String, Object> result = new java.util.LinkedHashMap<String, Object>();
        result.put("id", tracking.getId());
        result.put("reportId", tracking.getReportId());
        result.put("startDate", tracking.getFechaInicio());
        result.put("endDate", tracking.getFechaFin());
        result.put("paymentType", tracking.getTipoPago());
        result.put("paymentNumber", tracking.getNumeroPago());
        result.put("paymentTotal", tracking.getTotalPagos());
        result.put("paymentValue", tracking.getValorPago());
        result.put("isElectronicBiller", tracking.getEsFacturadorElectronico());
        result.put("modifyRetentionDecl", tracking.getModificaDeclaracionRetencion());
        result.put("invoiceNumber", tracking.getNumeroFactura());
        result.put("invoiceDate", tracking.getFechaFactura());
        result.put("invoiceIva", tracking.getValorIva());
        result.put("hasRetegarantia", tracking.getTieneRetegarantia());
        result.put("retegarantiaValue", tracking.getValorRetegarantia());
        result.put("retegarantiaPercent", tracking.getPorcentajeRetegarantia());
        result.put("ratificationNumber", tracking.getNumeroRatificacion());
        result.put("createdAt", tracking.getFechaCreacion());
        result.put("updatedAt", tracking.getFechaModificacion());

        List<Map<String, Object>> obligationsOut = new ArrayList<Map<String, Object>>();
        for (TrackingObligationView ob : obligations) {
            Map<String, Object> item = new java.util.LinkedHashMap<String, Object>();
            item.put("id", ob.getId());
            item.put("description", ob.getDescription());
            item.put("activity", ob.getActivity());
            item.put("support", ob.getSupport());
            item.put("completed", ob.getCompleted());
            item.put("percentage", ob.getPercentage());
            item.put("order", ob.getOrder());
            obligationsOut.add(item);
        }
        result.put("obligations", obligationsOut);

        List<Map<String, Object>> executionLocations = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingExecutionLocation loc : locations) {
            Map<String, Object> item = new java.util.LinkedHashMap<String, Object>();
            item.put("id", loc.getId());
            item.put("contractId", loc.getContratoId());
            item.put("department", loc.getDepartamento());
            item.put("municipality", loc.getMunicipio());
            item.put("percentage", loc.getPorcentajeInversion());
            executionLocations.add(item);
        }
        result.put("executionLocations", executionLocations);

        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    public ResponseEntity<?> getExecutionLocationsByContract(String contratoId) {
        if (contratoId == null || contratoId.trim().isEmpty()) {
            ResponseGeneric response = new ResponseGeneric();
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("El campo contratoId es obligatorio.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }

        List<PaymentTrackingExecutionLocation> locations = executionLocationRepo.findLatestByContratoId(contratoId);
        List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingExecutionLocation loc : locations) {
            Map<String, Object> item = new java.util.LinkedHashMap<String, Object>();
            item.put("id", loc.getId());
            item.put("contractId", loc.getContratoId());
            item.put("department", loc.getDepartamento());
            item.put("municipality", loc.getMunicipio());
            item.put("percentage", loc.getPorcentajeInversion());
            result.add(item);
        }
        return new ResponseEntity<List<Map<String, Object>>>(result, HttpStatus.OK);
    }

    public ResponseEntity<?> saveOrUpdateRetention(Integer reportId, PaymentTrackingRetentionRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (!reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingStepRetention retention = stepRetentionRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepRetention());
            retention.setReportId(reportId);
            retention.setIngresosSuperaUvt(payload.getIncomeAboveValues());
            retention.setTieneSoporteAfc(payload.getHasAfcSupport());
            retention.setTieneSoportePensionVoluntaria(payload.getHasVoluntaryPensionSupport());
            retention.setTieneSoporteInteresesVivienda(payload.getHasHousingInterestSupport());
            retention.setTieneSoporteMedicinaPrepagada(payload.getHasPrepaidMedicineSupport());
            retention.setHijosMenores18(payload.getDependentChildrenU18());
            retention.setHijos18A23(payload.getDependentChildren18To23());
            retention.setHijosDiscapacitados(payload.getDependentChildrenDisabled());
            retention.setConyugueACargo(payload.getDependentPartner());
            retention.setPadresHermanosACargo(payload.getDependentParentsSiblings());
            retention.setObservaciones(payload.getObservations());
            if (retention.getId() == null) {
                retention.setFechaCreacion(LocalDateTime.now());
            } else {
                retention.setFechaModificacion(LocalDateTime.now());
            }
            stepRetentionRepo.save(retention);

            markReportStepCompleted(reportId, "paso_retention_completado");
            return getRetention(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getRetention(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingStepRetention> find = stepRetentionRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso retention.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepRetention retention = find.get();
        Map<String, Object> result = new java.util.LinkedHashMap<String, Object>();
        result.put("id", retention.getId());
        result.put("reportId", retention.getReportId());
        result.put("incomeAboveValues", retention.getIngresosSuperaUvt());
        result.put("hasAfcSupport", retention.getTieneSoporteAfc());
        result.put("hasVoluntaryPensionSupport", retention.getTieneSoportePensionVoluntaria());
        result.put("hasHousingInterestSupport", retention.getTieneSoporteInteresesVivienda());
        result.put("hasPrepaidMedicineSupport", retention.getTieneSoporteMedicinaPrepagada());
        result.put("dependentChildrenU18", retention.getHijosMenores18());
        result.put("dependentChildren18To23", retention.getHijos18A23());
        result.put("dependentChildrenDisabled", retention.getHijosDiscapacitados());
        result.put("dependentPartner", retention.getConyugueACargo());
        result.put("dependentParentsSiblings", retention.getPadresHermanosACargo());
        result.put("observations", retention.getObservaciones());
        result.put("createdAt", retention.getFechaCreacion());
        result.put("updatedAt", retention.getFechaModificacion());
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateAheExecution(Integer reportId, PaymentTrackingAheExecutionRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (!reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }

            PaymentTrackingStepAheExecution ahe = stepAheRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepAheExecution());
            ahe.setReportId(reportId);
            ahe.setAnalisisEjecucion(payload.getExecutionAnalysis());
            if (ahe.getId() == null) {
                ahe.setFechaCreacion(LocalDateTime.now());
            } else {
                ahe.setFechaModificacion(LocalDateTime.now());
            }
            ahe = stepAheRepo.save(ahe);

            aheDeliveryRepo.deleteByAheExecutionId(ahe.getId());
            if (payload.getDeliveries() != null) {
                List<PaymentTrackingAheExecutionRequestDto.DeliveryDto> deliveries = payload.getDeliveries();
                for (PaymentTrackingAheExecutionRequestDto.DeliveryDto item : deliveries) {
                    PaymentTrackingAheDelivery delivery = new PaymentTrackingAheDelivery();
                    delivery.setAheExecutionId(ahe.getId());
                    String activityKit = item.getActivityKit();
                    if (activityKit == null || activityKit.trim().isEmpty()) {
                        activityKit = item.getItemKit();
                    }
                    delivery.setActividadKit(activityKit);
                    delivery.setDepartamento(item.getDepartment());
                    delivery.setMunicipio(item.getMunicipality());
                    Integer quantity = item.getQuantity();
                    if (quantity == null) {
                        quantity = item.getDeliveredQuantity();
                    }
                    delivery.setCantidad(quantity);
                    aheDeliveryRepo.save(delivery);
                }
            }

            markReportStepCompleted(reportId, "paso_ahe_completado");
            return getAheExecution(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getAheExecution(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingStepAheExecution> find = stepAheRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso ahe-execution.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepAheExecution ahe = find.get();
        List<PaymentTrackingAheDelivery> deliveries = aheDeliveryRepo.findByAheExecutionIdOrderByIdAsc(ahe.getId());
        Map<String, Object> result = new java.util.LinkedHashMap<String, Object>();
        result.put("id", ahe.getId());
        result.put("reportId", ahe.getReportId());
        result.put("executionAnalysis", ahe.getAnalisisEjecucion());
        List<Map<String, Object>> outDeliveries = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingAheDelivery item : deliveries) {
            Map<String, Object> delivery = new java.util.LinkedHashMap<String, Object>();
            delivery.put("id", item.getId());
            delivery.put("activityKit", item.getActividadKit());
            delivery.put("itemKit", item.getActividadKit());
            delivery.put("department", item.getDepartamento());
            delivery.put("municipality", item.getMunicipio());
            delivery.put("quantity", item.getCantidad());
            outDeliveries.add(delivery);
        }
        result.put("deliveries", outDeliveries);
        result.put("createdAt", ahe.getFechaCreacion());
        result.put("updatedAt", ahe.getFechaModificacion());
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    public ResponseEntity<?> saveOrUpdatePila(Integer reportId, PaymentTrackingPilaRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        try {
            if (!reportService.findById(reportId).isPresent()) {
                response.setStatus(false);
                response.setStatusText("Error");
                response.setMessage("No se encontró el reporte.");
                return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
            }
            PaymentTrackingStepPila pila = stepPilaRepo.findByReportId(reportId)
                    .orElse(new PaymentTrackingStepPila());
            pila.setReportId(reportId);
            pila.setValorHonorarios(payload.getFeesValue());
            pila.setIbcCalculado(payload.getCalculatedIbc());
            pila.setNivelRiesgoArl(payload.getArlRiskLevel());
            pila.setCotizaPension(payload.getPensionContribution());
            pila.setNumeroPlanilla(payload.getSheetNumber());
            pila.setDiasCotizados(payload.getDaysContributed());
            pila.setValorCotizado(payload.getContributedValue());
            pila.setValorSalud(payload.getHealthValue());
            pila.setValorPension(payload.getPensionValue());
            pila.setValorArl(payload.getArlValue());
            pila.setTotalContractValueToQuote(payload.getTotalContractValueToQuote());
            pila.setTotalQuoteAccumulated(payload.getTotalQuoteAccumulated());

            LocalDate certDate = readDate(payload.getCertDate());
            if (certDate != null) {
                pila.setFechaCertificacion(certDate.atStartOfDay());
            } else {
                pila.setFechaCertificacion(null);
            }
            pila.setQuienExpide(payload.getCertIssuer());
            pila.setNumeroIdentificacionExpide(payload.getCertIssuerId());
            pila.setTarjetaProfesional(payload.getCertCardId());

            if (pila.getId() == null) {
                pila.setFechaCreacion(LocalDateTime.now());
            } else {
                pila.setFechaModificacion(LocalDateTime.now());
            }
            stepPilaRepo.save(pila);
            markReportStepCompleted(reportId, "paso_pila_completado");
            return getPila(reportId);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage(e.getMessage());
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<?> getPila(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingStepPila> find = stepPilaRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso pila.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepPila pila = find.get();
        Map<String, Object> result = new java.util.LinkedHashMap<String, Object>();
        result.put("id", pila.getId());
        result.put("reportId", pila.getReportId());
        result.put("feesValue", pila.getValorHonorarios());
        result.put("calculatedIbc", pila.getIbcCalculado());
        result.put("arlRiskLevel", pila.getNivelRiesgoArl());
        result.put("pensionContribution", pila.getCotizaPension());
        result.put("sheetNumber", pila.getNumeroPlanilla());
        result.put("daysContributed", pila.getDiasCotizados());
        result.put("contributedValue", pila.getValorCotizado());
        result.put("healthValue", pila.getValorSalud());
        result.put("pensionValue", pila.getValorPension());
        result.put("arlValue", pila.getValorArl());
        result.put("totalContractValueToQuote", pila.getTotalContractValueToQuote());
        result.put("totalQuoteAccumulated", pila.getTotalQuoteAccumulated());
        result.put("certDate", pila.getFechaCertificacion());
        result.put("certIssuer", pila.getQuienExpide());
        result.put("certIssuerId", pila.getNumeroIdentificacionExpide());
        result.put("certCardId", pila.getTarjetaProfesional());
        result.put("createdAt", pila.getFechaCreacion());
        result.put("updatedAt", pila.getFechaModificacion());
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<?> saveOrUpdateSupplementary(Integer reportId, PaymentTrackingSupplementaryRequestDto payload) {
        ResponseGeneric response = new ResponseGeneric();
        if (!reportService.findById(reportId).isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró el reporte.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepSupplementary supplementary = stepSupplementaryRepo.findByReportId(reportId)
                .orElse(new PaymentTrackingStepSupplementary());
        supplementary.setReportId(reportId);
        supplementary.setEsAfiliadoCajaEmpleados(payload.getIsEmployeesFundAffiliate());
        supplementary.setTieneEmbargosVigentes(payload.getHasCurrentEmbargoes());
        supplementary.setAutorizaDescuento(payload.getAuthorizeDiscount());
        supplementary.setValorDescuento(payload.getDiscountValue());
        supplementary.setRegistraApoyoSupervision(payload.getRegisterSupervisionSupport());
        supplementary.setTemasRelevantes(payload.getRelevantTopics());
        supplementary.setDetalleEmbargo(payload.getEmbargoDetail());
        supplementary.setObservacionesPeriodoCertificado(payload.getCertifiedPeriodObservations());
        if (supplementary.getId() == null) {
            supplementary.setFechaCreacion(LocalDateTime.now());
        } else {
            supplementary.setFechaModificacion(LocalDateTime.now());
        }
        supplementary = stepSupplementaryRepo.save(supplementary);

        supplementarySupportRepo.deleteBySupplementaryId(supplementary.getId());
        if (payload.getSupervisionSupports() != null) {
            List<PaymentTrackingSupplementaryRequestDto.SupportItemDto> supports = payload.getSupervisionSupports();
            for (PaymentTrackingSupplementaryRequestDto.SupportItemDto item : supports) {
                PaymentTrackingSupplementarySupport support = new PaymentTrackingSupplementarySupport();
                support.setSupplementaryId(supplementary.getId());
                support.setNumeroContrato(item.getContractNo());
                support.setNombreContratista(item.getContractorName());
                support.setValor(item.getValue());
                support.setEstado(item.getState());
                support.setPorcentajeEjecucionFisica(item.getPhysExecution());
                support.setPorcentajeEjecucionFinanciera(item.getFinExecution());
                support.setObservaciones(item.getObservations());
                supplementarySupportRepo.save(support);
            }
        }

        markReportStepCompleted(reportId, "paso_supplementary_completado");
        return getSupplementary(reportId);
    }

    public ResponseEntity<?> getSupplementary(Integer reportId) {
        ResponseGeneric response = new ResponseGeneric();
        Optional<PaymentTrackingStepSupplementary> find = stepSupplementaryRepo.findByReportId(reportId);
        if (!find.isPresent()) {
            response.setStatus(false);
            response.setStatusText("Error");
            response.setMessage("No se encontró información del paso supplementary.");
            return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
        }
        PaymentTrackingStepSupplementary supplementary = find.get();
        List<PaymentTrackingSupplementarySupport> supports = supplementarySupportRepo
                .findBySupplementaryIdOrderByIdAsc(supplementary.getId());
        Map<String, Object> result = new java.util.LinkedHashMap<String, Object>();
        result.put("id", supplementary.getId());
        result.put("reportId", supplementary.getReportId());
        result.put("isEmployeesFundAffiliate", supplementary.getEsAfiliadoCajaEmpleados());
        result.put("hasCurrentEmbargoes", supplementary.getTieneEmbargosVigentes());
        result.put("authorizeDiscount", supplementary.getAutorizaDescuento());
        result.put("discountValue", supplementary.getValorDescuento());
        result.put("registerSupervisionSupport", supplementary.getRegistraApoyoSupervision());
        result.put("relevantTopics", supplementary.getTemasRelevantes());
        result.put("embargoDetail", supplementary.getDetalleEmbargo());
        result.put("certifiedPeriodObservations", supplementary.getObservacionesPeriodoCertificado());
        List<Map<String, Object>> outSupports = new ArrayList<Map<String, Object>>();
        for (PaymentTrackingSupplementarySupport item : supports) {
            Map<String, Object> support = new java.util.LinkedHashMap<String, Object>();
            support.put("id", item.getId());
            support.put("contractNo", item.getNumeroContrato());
            support.put("contractorName", item.getNombreContratista());
            support.put("value", item.getValor());
            support.put("state", item.getEstado());
            support.put("physExecution", item.getPorcentajeEjecucionFisica());
            support.put("finExecution", item.getPorcentajeEjecucionFinanciera());
            support.put("observations", item.getObservaciones());
            outSupports.add(support);
        }
        result.put("supervisionSupports", outSupports);
        result.put("createdAt", supplementary.getFechaCreacion());
        result.put("updatedAt", supplementary.getFechaModificacion());
        return new ResponseEntity<Map<String, Object>>(result, HttpStatus.OK);
    }

    private void markReportStepCompleted(Integer reportId, String stepColumn) {
        Optional<PaymentTrackingReport> find = reportService.findById(reportId);
        if (!find.isPresent()) {
            return;
        }
        PaymentTrackingReport report = find.get();
        if ("paso_tracking_completado".equals(stepColumn)) {
            report.setTrackingStepCompleted(Boolean.TRUE);
        } else if ("paso_retention_completado".equals(stepColumn)) {
            report.setRetentionStepCompleted(Boolean.TRUE);
        } else if ("paso_ahe_completado".equals(stepColumn)) {
            report.setAheStepCompleted(Boolean.TRUE);
        } else if ("paso_pila_completado".equals(stepColumn)) {
            report.setPilaStepCompleted(Boolean.TRUE);
        } else if ("paso_supplementary_completado".equals(stepColumn)) {
            report.setSupplementaryStepCompleted(Boolean.TRUE);
        }
        report.setUpdatedAt(LocalDateTime.now());
        report.setUpdatedBy(SecurityUserContext.getCurrentUsernameOrSystem());
        reportService.save(report);
    }

    private static final class ObligationProgress {
        private Integer percentage;
        private Boolean completed;
    }

    private ObligationProgress normalizeObligationProgress(Integer percentage, Boolean completed) {
        ObligationProgress result = new ObligationProgress();
        Boolean done = completed == null ? Boolean.FALSE : completed;

        if (percentage != null && percentage >= 100) {
            result.percentage = Integer.valueOf(100);
            result.completed = Boolean.TRUE;
            return result;
        }

        if (Boolean.TRUE.equals(done)) {
            result.percentage = Integer.valueOf(100);
            result.completed = Boolean.TRUE;
            return result;
        }

        if (percentage != null && percentage != 0 && (percentage < 1 || percentage > 100)) {
            throw new IllegalArgumentException(
                    "El porcentaje de la obligación debe estar entre 1 y 100, o 0 si no aplica.");
        }

        result.percentage = percentage;
        result.completed = done;
        return result;
    }

    private LocalDate readDate(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        String normalized = rawValue.trim();
        if (normalized.isEmpty()) {
            return null;
        }
        if (normalized.length() >= 10 && normalized.charAt(4) == '-' && normalized.charAt(7) == '-') {
            return LocalDate.parse(normalized.substring(0, 10));
        }
        return LocalDate.parse(normalized);
    }
}
