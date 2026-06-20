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
@Table(name = "contract_obligations", schema = "seguimientos")
@Getter
@Setter
public class PaymentTrackingContractObligation {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.contract_obligations_id_seq",
        sequenceName = "seguimientos.contract_obligations_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.contract_obligations_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "contrato_id")
    private String contratoId;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "usuario_creacion")
    private String usuarioCreacion;
}
