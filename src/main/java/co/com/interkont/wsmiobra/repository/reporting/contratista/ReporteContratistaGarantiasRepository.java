package co.com.interkont.wsmiobra.repository.reporting.contratista;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingReport;

/** Dataset BIRT {@code polizas}. */
public interface ReporteContratistaGarantiasRepository extends Repository<PaymentTrackingReport, Integer> {

    @Query(value =
            "SELECT 'Contrato' AS instrumentoAmparo, "
                    + "tipopol.strdesctipopoliza AS tipoPoliza, "
                    + "pol.strnumpoliza AS numeroPoliza, "
                    + "aseg.strnombreentidad AS aseguradora, "
                    + "pol.datefechaexpedicion AS datefechaexpedicion, "
                    + "pol.datefechainiciovigencia AS datefechainiciovigencia, "
                    + "pol.datefechaaprobacion AS datefechaaprobacion, "
                    + "pol.datefechavecimiento AS datefechavecimiento, "
                    + "pol.numvalorasegurado AS numvalorasegurado "
                    + "FROM public.polizacontrato pol "
                    + "INNER JOIN seguimientos.payment_tracking_reports report "
                    + "ON pol.intidcontrato = CAST(report.contrato_id AS INTEGER) "
                    + "LEFT JOIN public.tipopoliza tipopol ON pol.inttipopoliza = tipopol.inttipopoliza "
                    + "LEFT JOIN public.aseguradora aseg ON pol.numnitentidad = aseg.intnumnitentidad "
                    + "WHERE report.id = CAST(?1 AS INTEGER)",
            nativeQuery = true)
    List<ReporteContratistaGarantiasRow> findByReportId(Integer reportId);
}
