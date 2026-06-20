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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
@Entity
@Table(name="seguimientos",schema="seguimientos")
public class SeguimientosOblicaciones {

	@Id
	@NotNull
	@SequenceGenerator(name="seguimientos.seguimientos_id_seq",sequenceName="seguimientos.seguimientos_id_seq",
 	allocationSize=1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="seguimientos.seguimientos_id_seq")
	@Column(name="id")
	private Integer id;
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	@Column(name="fecha_inicio")
	private Date fechaInicio;
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	@Column(name="fecha_final")
	private Date fechaFinal;
	
	@Column(name="created_at")
	private LocalDateTime createdAt;
	
	@Column(name="created_by")
	private String createdBy;
	
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
		
	@Column(name="updated_by")
	private String updatedBy;
	
	@Column(name="id_documento_supervisor")
	private Integer idDocumentoSupervisor;
	
	@Column(name="observacion_contratista")
	private String observacionContratista;
	
	@Column(name="observacion_supervisor")
	private String observacionSupervisor;
	
	@Column(name="consecutivo_seguimientos")
	private Integer consecutivoSeguimientos;
	
	
	@ManyToOne
	@JsonIgnore
	@NotNull
	@JoinColumn(name="estado_seguimiento",columnDefinition="integer")
	private EstadosSeguimientosContratos estadoSeguimiento;
	
	@Column(name="idcontrato")
	private Integer idContrato;
	
	@Column(name="id_documento")
	private Integer idDocumento;
	
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
	
}
