/**
 * 
 */
package co.com.interkont.wsmiobra.interfaces;

import java.util.List;

import co.com.interkont.wsmiobra.models.EstadosSeguimientosContratos;

/**
 * 
 */
public interface EstadosSeguimientosContratosInterface {

	List<EstadosSeguimientosContratos> findByCuentaId(Integer cuentaId);
	EstadosSeguimientosContratos saveOrUpdate(EstadosSeguimientosContratos estadosSeguimientosContratos);
	void deleteTrackingStatus(Integer id);
	List<EstadosSeguimientosContratos> findByAll();
	
	EstadosSeguimientosContratos findById(Integer id);
}
