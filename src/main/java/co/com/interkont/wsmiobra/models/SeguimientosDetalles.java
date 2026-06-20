/**
 * 
 */
package co.com.interkont.wsmiobra.models;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
@Entity
@Table(name="seguimientos_detalles",schema="seguimientos")
public class SeguimientosDetalles {
	
	@Id
	@NotNull
	@SequenceGenerator(name="seguimientos.seguimientos_detalles_id_seq",sequenceName="seguimientos.seguimientos_detalles_id_seq",
 	allocationSize=1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="seguimientos.seguimientos_detalles_id_seq")
	@Column(name="id")
	private Integer id;
	
	@Column(name="id_obligacion")
	private Integer idObligacion;
	
	@Column(name="obligacion")
	private String obligacion;
	
	@Column(name="actividades_realizadas")
	private String actividadesRealizadas;
	
	@Column(name="soporte")
	private String soporte;
	
	@Column(name="obligacion_completada")
	private Boolean obligacion_completada;
	
	@Column(name="id_seguimiento")
	private Integer idSeguimiento;
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	@Column(name="created_at")
	private LocalDateTime createdAt;
	
	@Column(name="created_by")
	private String createdBy;
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
	
	@Column(name="updated_by")
	private String updatedBy;
}
