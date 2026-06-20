/**
 * 
 */
package co.com.interkont.wsmiobra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.interfaces.SeguimientosDetalleInterface;
import co.com.interkont.wsmiobra.models.SeguimientosDetalles;
import co.com.interkont.wsmiobra.repository.SeguimientosDetallesRepository;

/**
 * 
 */
@Service
public class SeguimientosDetallesService implements SeguimientosDetalleInterface{
	
	@Autowired
	SeguimientosDetallesRepository repo;

	@Override
	public List<SeguimientosDetalles> findByIdSeguimiento(Integer idSeguimiento) {
		// TODO Auto-generated method stub
		try {
			return repo.findByIdSeguimiento(idSeguimiento,Sort.by("idObligacion").descending());
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		return null;
	}

	@Override
	public SeguimientosDetalles findById(Integer id) {
		// TODO Auto-generated method stub
		try {
			return repo.findById(id).get();
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return null;
	}

	@Override
	public SeguimientosDetalles saveOrUpdate(SeguimientosDetalles seguimientosDetalles) {
		// TODO Auto-generated method stub
		try {
			return repo.save(seguimientosDetalles);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		return null;
	}

	@Override
	public void deleteSeguimientosDetalles(Integer idSeguimientoDetalle) {
		// TODO Auto-generated method stub
		try {
			repo.deleteById(idSeguimientoDetalle);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}

	@Override
	public List<SeguimientosDetalles> findByIdObligacion(Integer idObligacion) {
		// TODO Auto-generated method stub
		try {
			return repo.findByIdObligacion(idObligacion ,Sort.by("createdAt").descending());
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	

}
