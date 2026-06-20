package co.com.interkont.wsmiobra.businnes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import co.com.interkont.wsmiobra.models.ResponseGeneric;
import co.com.interkont.wsmiobra.models.TiposPagoSeguimiento;
import co.com.interkont.wsmiobra.service.TiposPagoSeguimientoService;

@Component
public class TiposPagoSeguimientoBusinnes {

    @Autowired
    TiposPagoSeguimientoService tiposPagoSeguimientoService;

    public ResponseEntity<?> findActivos() {
        ResponseGeneric response = new ResponseGeneric();
        List<TiposPagoSeguimiento> tiposPago = tiposPagoSeguimientoService.findActivos();

        if (tiposPago != null && !tiposPago.isEmpty()) {
            return new ResponseEntity<List<TiposPagoSeguimiento>>(tiposPago, HttpStatus.OK);
        }

        response.setStatus(false);
        response.setMessage("No se encontraron tipos de pago activos.");
        response.setStatusText("Error");
        return new ResponseEntity<ResponseGeneric>(response, HttpStatus.NOT_FOUND);
    }
}
