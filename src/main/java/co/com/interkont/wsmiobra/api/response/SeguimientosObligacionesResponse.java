/**
 * 
 */
package co.com.interkont.wsmiobra.api.response;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

import co.com.interkont.wsmiobra.models.EstadosSeguimientosContratos;
import co.com.interkont.wsmiobra.models.SeguimientosDetalles;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
public class SeguimientosObligacionesResponse {
	
	private Integer id;
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	private Date fechaInicio;
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	private Date fechaFinal;
	private LocalDateTime createdAt;
	private String createdBy;	
	private LocalDateTime updatedAt;
	private String updatedBy;	
	
	private Integer consecutivoSeguimientos;
	private Integer idDocumentoSupervisor;
	private String observacionContratista;
	private String observacionSupervisor;
	
	private EstadosSeguimientosContratos estadoSeguimiento;
	//private Integer estadoSeguimiento;
	
	private Integer idContrato;
	private List<SeguimientosDetalles> seguimientos = new ArrayList<>();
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
