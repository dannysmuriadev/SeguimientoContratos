/**
 * 
 */
package co.com.interkont.wsmiobra.api.response;

import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */

@Getter
@Setter
public class ObligacionesSeguimientosDetalles {

	private String actividadesRealizadas;
	private LocalDateTime createdAt;
	private String createdBy;
	private Integer id;
	private Integer idObligacion;
	private Integer idSeguimiento;
	private String obligacion;
	private Boolean obligacion_completada;
	private String soporte;
	private LocalDateTime updatedAt;
	private String updatedBy;
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	private Date fechaInicio;
	@JsonFormat(locale="es_CO", pattern="yyyy-MM-dd",shape=Shape.STRING)
	private Date fechaFinal;

	
}
