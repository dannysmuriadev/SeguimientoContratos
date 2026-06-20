/**
 * 
 */
package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.SeguimientosDetalles;
import co.com.interkont.wsmiobra.models.SeguimientosOblicaciones;

/**
 * 
 */
@Repository
public interface SeguimientosDetallesRepository extends JpaRepository<SeguimientosDetalles,Integer>{

	List<SeguimientosDetalles> findByIdSeguimiento(Integer idSeguimiento,Sort sort);
	List<SeguimientosDetalles> findByIdObligacion(Integer idSeguimiento,Sort sort);
}
