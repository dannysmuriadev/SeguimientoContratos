package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code apoyos} (UNION historial + formulario). */
public interface ReporteContratistaApoyoSupervisionRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT * FROM ( "
                    + "SELECT ter.strnombrecompleto AS supervisor, "
                    + "to_char(hist.datefecinicio, 'DD/MM/YYYY') AS datefecinicio, "
                    + "to_char(hist.datefecfin, 'DD/MM/YYYY') AS datefecfin, "
                    + "CASE WHEN hist.id_tipo_apoyo = 1 THEN 'Tecnica' "
                    + "WHEN hist.id_tipo_apoyo = 2 THEN 'Jurídica' "
                    + "WHEN hist.id_tipo_apoyo = 3 THEN 'Financiera' "
                    + "WHEN hist.id_tipo_apoyo = 4 THEN 'Administrativa' ELSE '' END AS tipoApoyo "
                    + "FROM public.historialsupervisor hist "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON hist.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN autenticacion.tercero ter ON hist.intcodigo = ter.intcodigo "
                    + "WHERE report.id = CAST(?1 AS INTEGER) AND hist.id_form_supervisor = 1 "
                    + "UNION ALL "
                    + "SELECT ter.strnombrecompleto AS supervisor, "
                    + "to_char(c.fechainiciosupervisor, 'DD/MM/YYYY') AS datefecinicio, "
                    + "'Actual' AS datefecfin, "
                    + "CASE WHEN c.id_tipo_apoyo = 1 THEN 'Tecnica' "
                    + "WHEN c.id_tipo_apoyo = 2 THEN 'Jurídica' "
                    + "WHEN c.id_tipo_apoyo = 3 THEN 'Financiera' "
                    + "WHEN c.id_tipo_apoyo = 4 THEN 'Administrativa' ELSE '' END AS tipoApoyo "
                    + "FROM public.form_supervisor_contrato c "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON c.contrato_id = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN autenticacion.tercero ter ON c.supervisor_id = ter.intcodigo "
                    + "WHERE report.id = CAST(?2 AS INTEGER) AND c.form_supervisor_id = 1 "
                    + ") apoyos ORDER BY 3 ASC",
            nativeQuery = true)
    List<ReporteContratistaApoyoSupervisionRow> findByReportId(Integer reportId, Integer reportId2);
}
