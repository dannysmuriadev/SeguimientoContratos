package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.TiposPagoSeguimiento;

@Repository
public interface TiposPagoSeguimientoRepository extends JpaRepository<TiposPagoSeguimiento, Integer> {

    List<TiposPagoSeguimiento> findByEstadoTrueOrderByOrdenAscNombreAsc();
}
