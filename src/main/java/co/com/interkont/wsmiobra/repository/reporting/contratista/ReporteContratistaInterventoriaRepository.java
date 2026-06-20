package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code Interventoria}. */
public interface ReporteContratistaInterventoriaRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT c_inter.intidcontrato AS intidcontrato, "
                    + "c_inter.strnumcontrato AS strnumcontrato, "
                    + "c_inter.datefechaini AS fechaSuscripcion, "
                    + "ter_inter.strnombrecompleto AS contratista, "
                    + "CAST(ter_inter.intcedula AS VARCHAR) AS identificacion "
                    + "FROM public.relacioncontratoobra r_obra "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON r_obra.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN public.relacioncontratoobra r_inter "
                    + "ON r_obra.intcodigoobra = r_inter.intcodigoobra "
                    + "LEFT JOIN public.contrato c_inter ON c_inter.intidcontrato = r_inter.intidcontrato "
                    + "LEFT JOIN public.contratocontratista cc_inter ON cc_inter.intidcontrato = c_inter.intidcontrato "
                    + "LEFT JOIN autenticacion.tercero ter_inter ON ter_inter.intcodigo = cc_inter.intcodigo "
                    + "WHERE report.id = CAST(?1 AS INTEGER) AND c_inter.intidtipocontratoconsultoria = 2",
            nativeQuery = true)
    List<ReporteContratistaInterventoriaRow> findByReportId(Integer reportId);
}
