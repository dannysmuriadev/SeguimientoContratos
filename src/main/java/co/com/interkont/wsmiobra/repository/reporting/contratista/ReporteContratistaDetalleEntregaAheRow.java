package co.com.interkont.wsmiobra.repository.reporting.contratista;

/** Proyección BIRT {@code Detalle_entrega} (pivot kits por municipio). */
public interface ReporteContratistaDetalleEntregaAheRow {

    String getAnalisisEjecucion();

    String getMunicipio();

    Integer getKitAlimentario();

    Integer getKitAseo();

    Integer getKitCocina();

    Integer getHamacas();

    Integer getSabanas();

    Integer getToldillos();
}
