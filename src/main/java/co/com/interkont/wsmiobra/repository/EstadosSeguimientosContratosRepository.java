/**
 * 
 */
package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.EstadosSeguimientosContratos;

/**
 * @author VictorGomez
 */
@Repository
public interface EstadosSeguimientosContratosRepository extends JpaRepository<EstadosSeguimientosContratos,Integer>{

	List<EstadosSeguimientosContratos> findByCuentaId(Integer cuentaId);
	
	
}
