package co.com.interkont.wsmiobra.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "payment_tracking_reports", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingReport {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_reports_id_seq",
        sequenceName = "seguimientos.payment_tracking_reports_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_reports_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "contrato_id")
    private String contratoId;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "download_uniquecode_control")
    private String downloadUniquecodeControl;

    @Column(name = "exe_code")
    private String exeCode;

    @Column(name = "signature_code")
    private String signatureCode;

    @Column(name = "respuesta_autorizacion_firma", length = 1000)
    private String respuestaAutorizacionFirma;

    @Column(name = "respuesta_ejecucion_firma", length = 1000)
    private String respuestaEjecucionFirma;

    @Column(name = "estado")
    private String estado;

    @Column(name = "fecha_inicio")
    private LocalDate startDate;

    @Column(name = "fecha_fin")
    private LocalDate endDate;

    @Column(name = "tipo_pago")
    private String paymentType;

    @Column(name = "numero_pago")
    private Integer paymentNumber;

    @Column(name = "cantidad_total_pagos", length = 50)
    private String paymentTotal;

    @Column(name = "valor_pago")
    private BigDecimal paymentValue;

    @Column(name = "paso_tracking_completado")
    private Boolean trackingStepCompleted;

    @Column(name = "paso_retention_completado")
    private Boolean retentionStepCompleted;

    @Column(name = "paso_ahe_completado")
    private Boolean aheStepCompleted;

    @Column(name = "paso_pila_completado")
    private Boolean pilaStepCompleted;

    @Column(name = "paso_supplementary_completado")
    private Boolean supplementaryStepCompleted;

    @Column(name = "paso_contractor_signature_completado")
    private Boolean contractorSignatureStepCompleted;

    @Column(name = "paso_supervisor_completado")
    private Boolean supervisorStepCompleted;

    @Column(name = "usuario_creacion")
    private String createdBy;

    @Column(name = "fecha_creacion")
    private LocalDateTime createdAt;

    @Column(name = "usuario_modificacion")
    private String updatedBy;

    @Column(name = "fecha_modificacion")
    private LocalDateTime updatedAt;
    
    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "report_id", referencedColumnName = "id")
    private List<PaymentTrackingObligation> obligations = new ArrayList<PaymentTrackingObligation>();
}
