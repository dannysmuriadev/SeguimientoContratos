package co.com.interkont.wsmiobra.models;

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
@Table(name = "payment_tracking_step_retention", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepRetention {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_retention_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_retention_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_retention_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "ingresos_supera_uvt")
    private Boolean ingresosSuperaUvt;

    @Column(name = "tiene_soporte_afc")
    private Boolean tieneSoporteAfc;

    @Column(name = "tiene_soporte_pension_voluntaria")
    private Boolean tieneSoportePensionVoluntaria;

    @Column(name = "tiene_soporte_intereses_vivienda")
    private Boolean tieneSoporteInteresesVivienda;

    @Column(name = "tiene_soporte_medicina_prepagada")
    private Boolean tieneSoporteMedicinaPrepagada;

    @Column(name = "hijos_menores_18")
    private Boolean hijosMenores18;

    @Column(name = "hijos_18_a_23")
    private Boolean hijos18A23;

    @Column(name = "hijos_discapacitados")
    private Boolean hijosDiscapacitados;

    @Column(name = "conyugue_a_cargo")
    private Boolean conyugueACargo;

    @Column(name = "padres_hermanos_a_cargo")
    private Boolean padresHermanosACargo;

    @Column(name = "observaciones")
    private String observaciones;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
