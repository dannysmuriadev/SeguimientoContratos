/**
 * 
 */
package co.com.interkont.wsmiobra.api.request;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 */
@Getter
@Setter
public class OblicacionesSeguimientosDetalleRequest {
	
	private Integer idObligaciones;
	private Integer id;
	private String obligaciones;
	private String actividadesRealizadas;
	private String soporte;
	private Boolean obligacionCompletada;

}
