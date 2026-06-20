/**
 * 
 */
package co.com.interkont.wsmiobra.api.request;


import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
public class SeguimientosObligacionesRequest {

	private String fechaInicio;
	private String fechaFin;
	private Integer idContrato;
	private Integer estadoSeguimientosObligaciones;
	private Integer idDocumento;
	private Integer id;
	private List<OblicacionesSeguimientosDetalleRequest> detalleSeguimientosObligaciones = new ArrayList<>();	
	private Integer idDocumentoSupervisor;
	private String observacionContratista;
	private String observacionSupervisor;
	private Integer consecutivoSeguimientos;
	
}
