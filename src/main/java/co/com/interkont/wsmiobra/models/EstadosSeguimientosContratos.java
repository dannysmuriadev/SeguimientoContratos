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
@Table(name="tbl_estados_seguimientos_contratos",schema="seguimientos")
@Getter
@Setter
public class EstadosSeguimientosContratos {

	@Id
	@NotNull
	@SequenceGenerator(name="seguimientos.tbl_estados_seguimientos_contratos_id_seq",sequenceName="seguimientos.tbl_estados_seguimientos_contratos_id_seq",
 	allocationSize=1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="seguimientos.tbl_estados_seguimientos_contratos_id_seq")
	@Column(name="id")
	private Integer id;
	
	@Column(name="nombre")
	private String nombre;
	
	@Column(name="cuenta_id")
	private Integer cuentaId;
	
	@Column(name="estado")
	private Boolean estado;	
}