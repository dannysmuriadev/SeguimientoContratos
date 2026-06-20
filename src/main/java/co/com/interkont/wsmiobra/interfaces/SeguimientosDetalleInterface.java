/**
 * 
 */
package co.com.interkont.wsmiobra.interfaces;

import java.util.List;

import co.com.interkont.wsmiobra.models.SeguimientosDetalles;

/**
 * 
 */
public interface SeguimientosDetalleInterface {

	List<SeguimientosDetalles> findByIdSeguimiento(Integer idSeguimiento);
	SeguimientosDetalles findById(Integer id);
	SeguimientosDetalles saveOrUpdate(SeguimientosDetalles seguimientosOblicaciones);
	void deleteSeguimientosDetalles(Integer idSeguimientoDetalle);
	List<SeguimientosDetalles> findByIdObligacion(Integer idObligacion);
}
