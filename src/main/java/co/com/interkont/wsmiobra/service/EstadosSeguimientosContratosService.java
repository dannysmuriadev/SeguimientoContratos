/**
 * 
 */
package co.com.interkont.wsmiobra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.interfaces.EstadosSeguimientosContratosInterface;
import co.com.interkont.wsmiobra.models.EstadosSeguimientosContratos;
import co.com.interkont.wsmiobra.repository.EstadosSeguimientosContratosRepository;

/**
 * 
 */
@Service
public class EstadosSeguimientosContratosService implements EstadosSeguimientosContratosInterface{

	@Autowired
	EstadosSeguimientosContratosRepository repo;
	
	
	@Override
	public List<EstadosSeguimientosContratos> findByCuentaId(Integer cuentaId) {
		// TODO Auto-generated method stub
		try {
			return repo.findByCuentaId(cuentaId);
		}catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

	@Override
	public EstadosSeguimientosContratos saveOrUpdate(EstadosSeguimientosContratos estadosSeguimientosContratos) {
		// TODO Auto-generated method stub
		try {
			return repo.save(estadosSeguimientosContratos);
		}catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

	@Override
	public void deleteTrackingStatus(Integer id) {
		// TODO Auto-generated method stub
		try {
			repo.deleteById(id);
		}catch (Exception e) {
			// TODO: handle exception
			return;
		}
	}

	@Override
	public List<EstadosSeguimientosContratos> findByAll() {
		// TODO Auto-generated method stub
		try {
			return repo.findAll();
		}catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

	@Override
	public EstadosSeguimientosContratos findById(Integer id) {
		// TODO Auto-generated method stub
		try {
			return repo.findById(id).get();
		}catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

}
