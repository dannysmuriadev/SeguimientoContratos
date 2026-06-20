package co.com.interkont.wsmiobra.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "payment_tracking_step_tracking", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepTracking {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_tracking_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_tracking_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_tracking_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "tipo_pago")
    private String tipoPago;

    @Column(name = "numero_pago")
    private Integer numeroPago;

    @Column(name = "total_pagos", length = 50)
    private String totalPagos;

    @Column(name = "valor_pago")
    private BigDecimal valorPago;

    @Column(name = "es_facturador_electronico")
    private Boolean esFacturadorElectronico;
    
    @Column(name = "modifica_declaracion_retencion")
    private Boolean modificaDeclaracionRetencion;

    @Column(name = "numero_factura")
    private String numeroFactura;

    @Column(name = "fecha_factura")
    private LocalDate fechaFactura;

    @Column(name = "valor_iva")
    private BigDecimal valorIva;

    @Column(name = "tiene_retegarantia")
    private Boolean tieneRetegarantia;

    @Column(name = "valor_retegarantia")
    private BigDecimal valorRetegarantia;

    @Column(name = "porcentaje_retegarantia")
    private BigDecimal porcentajeRetegarantia;

    @Column(name = "numero_ratificacion")
    private String numeroRatificacion;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
