package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Datos_complementarios}. */
public interface ReporteContratistaComplementariosRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT sup.temas_relevantes AS temasCargo, "
                    + "CASE WHEN sup.es_afiliado_caja_empleados = true THEN 'SI' "
                    + "WHEN sup.es_afiliado_caja_empleados = false THEN 'NO' ELSE NULL END AS afiliadoPension, "
                    + "CASE WHEN sup.autoriza_descuento = true THEN 'SI' "
                    + "WHEN sup.autoriza_descuento = false THEN 'NO' ELSE NULL END AS autorizaDescuento, "
                    + "sup.valor_descuento AS valorDescuento, "
                    + "CASE WHEN sup.tiene_embargos_vigentes = true THEN 'SI' "
                    + "WHEN sup.tiene_embargos_vigentes = false THEN 'NO' ELSE NULL END AS tieneEmbargosVigentes, "
                    + "sup.detalle_embargo AS detalleEmbargo, "
                    + "sup.observaciones_periodo_certificado AS observacionesPeriodoCertificado "
                    + "FROM seguimientos.payment_tracking_step_supplementary sup "
                    + "WHERE sup.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaComplementariosRow> findByReportId(Integer reportId);
}
