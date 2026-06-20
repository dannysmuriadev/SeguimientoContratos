package co.com.interkont.wsmiobra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.interkont.wsmiobra.interfaces.TiposPagoSeguimientoInterface;
import co.com.interkont.wsmiobra.models.TiposPagoSeguimiento;
import co.com.interkont.wsmiobra.repository.TiposPagoSeguimientoRepository;

@Service
public class TiposPagoSeguimientoService implements TiposPagoSeguimientoInterface {

    @Autowired
    TiposPagoSeguimientoRepository repo;

    @Override
    public List<TiposPagoSeguimiento> findActivos() {
        try {
            return repo.findByEstadoTrueOrderByOrdenAscNombreAsc();
        } catch (Exception e) {
            return null;
        }
    }
}
