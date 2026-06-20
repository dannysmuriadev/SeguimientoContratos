/**
 * 
 */
package co.com.interkont.wsmiobra.api.request;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
public class UpdateTrackingStatusRequest {

	private Integer estadoSeguimientosObligaciones;
	private Integer id;
	private Integer idContrato;
	private Integer idDocumento;
	private String descripcionUpdate;
}
