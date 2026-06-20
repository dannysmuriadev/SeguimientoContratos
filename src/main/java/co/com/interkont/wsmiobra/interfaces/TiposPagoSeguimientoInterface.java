package co.com.interkont.wsmiobra.interfaces;

import java.util.List;

import co.com.interkont.wsmiobra.models.TiposPagoSeguimiento;

public interface TiposPagoSeguimientoInterface {

    List<TiposPagoSeguimiento> findActivos();
}
