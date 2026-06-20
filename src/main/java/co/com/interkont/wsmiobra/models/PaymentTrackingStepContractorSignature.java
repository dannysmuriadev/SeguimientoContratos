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
@Table(name = "payment_tracking_step_contractor_signature", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingStepContractorSignature {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_step_contractor_signature_id_seq",
        sequenceName = "seguimientos.payment_tracking_step_contractor_signature_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_step_contractor_signature_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "documento_soporte_cuenta")
    private String documentoSoporteCuenta;
    
    @Column(name = "documento_soporte_cuenta_id")
    private Integer documentoSoporteCuentaId;

    @Column(name = "documento_soporte_ejecucion")
    private String documentoSoporteEjecucion;
    
    @Column(name = "documento_soporte_ejecucion_id")
    private Integer documentoSoporteEjecucionId;

    @Column(name = "informe_firmado")
    private String informeFirmado;
    
    @Column(name = "informe_firmado_id")
    private Integer informeFirmadoId;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
}
