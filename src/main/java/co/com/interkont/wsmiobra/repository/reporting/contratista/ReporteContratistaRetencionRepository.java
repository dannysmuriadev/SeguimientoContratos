package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Retencion}. */
public interface ReporteContratistaRetencionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT CASE WHEN ret.ingresos_supera_uvt = true THEN 'SI' "
                    + "WHEN ret.ingresos_supera_uvt = false THEN 'NO' ELSE NULL END AS ingresosSuperaUvt, "
                    + "CASE WHEN ret.tiene_soporte_afc = true THEN 'SI' "
                    + "WHEN ret.tiene_soporte_afc = false THEN 'NO' ELSE NULL END AS tieneSoporteAfc, "
                    + "CASE WHEN ret.tiene_soporte_pension_voluntaria = true THEN 'SI' "
                    + "WHEN ret.tiene_soporte_pension_voluntaria = false THEN 'NO' ELSE NULL END "
                    + "AS tieneSoportePensionVoluntaria, "
                    + "CASE WHEN ret.tiene_soporte_intereses_vivienda = true THEN 'SI' "
                    + "WHEN ret.tiene_soporte_intereses_vivienda = false THEN 'NO' ELSE NULL END "
                    + "AS tieneSoporteInteresesVivienda, "
                    + "CASE WHEN ret.tiene_soporte_medicina_prepagada = true THEN 'SI' "
                    + "WHEN ret.tiene_soporte_medicina_prepagada = false THEN 'NO' ELSE NULL END "
                    + "AS tieneSoporteMedicinaPrepagada, "
                    + "CASE WHEN ret.hijos_menores_18 = true THEN 'SI' "
                    + "WHEN ret.hijos_menores_18 = false THEN 'NO' ELSE NULL END AS hijosMenores18, "
                    + "CASE WHEN ret.hijos_18_a_23 = true THEN 'SI' "
                    + "WHEN ret.hijos_18_a_23 = false THEN 'NO' ELSE NULL END AS hijos18A23, "
                    + "CASE WHEN ret.hijos_discapacitados = true THEN 'SI' "
                    + "WHEN ret.hijos_discapacitados = false THEN 'NO' ELSE NULL END AS hijosDiscapacitados, "
                    + "CASE WHEN ret.conyugue_a_cargo = true THEN 'SI' "
                    + "WHEN ret.conyugue_a_cargo = false THEN 'NO' ELSE NULL END AS conyugueACargo, "
                    + "CASE WHEN ret.padres_hermanos_a_cargo = true THEN 'SI' "
                    + "WHEN ret.padres_hermanos_a_cargo = false THEN 'NO' ELSE NULL END AS padresHermanosACargo, "
                    + "ret.observaciones AS observaciones "
                    + "FROM seguimientos.payment_tracking_step_tracking track "
                    + "LEFT JOIN seguimientos.payment_tracking_step_retention ret ON track.report_id = ret.report_id "
                    + "WHERE track.report_id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaRetencionRow> findByReportId(Integer reportId);
}
