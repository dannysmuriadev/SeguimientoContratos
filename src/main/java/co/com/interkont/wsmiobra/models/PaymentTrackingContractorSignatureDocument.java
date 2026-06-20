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
@Table(name = "payment_tracking_contractor_signature_documents", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingContractorSignatureDocument {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.payment_tracking_contractor_signature_documents_id_seq",
        sequenceName = "seguimientos.payment_tracking_contractor_signature_documents_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.payment_tracking_contractor_signature_documents_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "tipo_documento")
    private String tipoDocumento;

    @Column(name = "nombre_archivo")
    private String nombreArchivo;

    @Column(name = "ruta_archivo")
    private String rutaArchivo;

    @Column(name = "tamanio_bytes")
    private Long tamanioBytes;

    @Column(name = "fecha_carga")
    private LocalDateTime fechaCarga;

    @Column(name = "usuario_carga")
    private String usuarioCarga;

    @Column(name = "external_document_id")
    private Integer externalDocumentId;
}
