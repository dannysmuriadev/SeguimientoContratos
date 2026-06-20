package co.com.interkont.wsmiobra.models;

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
@Table(name = "tbl_tipos_pago_seguimiento", schema = "seguimientos")
@Getter
@Setter
public class TiposPagoSeguimiento {

    @Id
    @NotNull
    @SequenceGenerator(
        name = "seguimientos.tbl_tipos_pago_seguimiento_id_seq",
        sequenceName = "seguimientos.tbl_tipos_pago_seguimiento_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seguimientos.tbl_tipos_pago_seguimiento_id_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "estado")
    private Boolean estado;

    @Column(name = "orden")
    private Integer orden;
}
