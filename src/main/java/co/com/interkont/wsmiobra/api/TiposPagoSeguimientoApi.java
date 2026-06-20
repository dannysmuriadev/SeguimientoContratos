package co.com.interkont.wsmiobra.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.interkont.wsmiobra.businnes.TiposPagoSeguimientoBusinnes;
import io.swagger.annotations.Api;

@RestController
@RequestMapping(value = "/api/v1/payment-tracking/catalogs")
@Api(value = "Catalogo Tipos de Pago Seguimiento", consumes = "application/json", produces = "application/json", tags = {
        "Tipos de Pago Seguimiento" })
public class TiposPagoSeguimientoApi {

    @Autowired
    TiposPagoSeguimientoBusinnes businnes;

    @GetMapping(value = "/payment-types")
    public ResponseEntity<?> findActivos() {
        return businnes.findActivos();
    }
}
