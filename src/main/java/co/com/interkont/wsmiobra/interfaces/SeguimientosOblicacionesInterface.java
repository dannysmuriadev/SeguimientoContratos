/**
 * 
 */
package co.com.interkont.wsmiobra.interfaces;

import java.util.List;
import java.util.Optional;

import co.com.interkont.wsmiobra.models.SeguimientosOblicaciones;

/**
 * 
 */
public interface SeguimientosOblicacionesInterface {

	List<SeguimientosOblicaciones> findByIdContrato(Integer idContrato);
	SeguimientosOblicaciones saveOrUpdate(SeguimientosOblicaciones seguimientosOblicaciones);
	SeguimientosOblicaciones findById(Integer id);	
	void deleteSeguimientos(Integer idSeguimiento);
	Optional<SeguimientosOblicaciones> findTopByIdContratoOrderByIdDesc(Integer intIdContrato);
	Boolean enviarCorreosContratistaSupervisor(Integer idSeguimiento,Integer idContrato);
}
