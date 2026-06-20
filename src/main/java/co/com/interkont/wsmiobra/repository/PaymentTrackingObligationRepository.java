package co.com.interkont.wsmiobra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.interkont.wsmiobra.models.PaymentTrackingObligation;

@Repository
public interface PaymentTrackingObligationRepository extends JpaRepository<PaymentTrackingObligation, Integer> {

    List<PaymentTrackingObligation> findByTrackingIdOrderByOrdenAscIdAsc(Integer trackingId);

    @Query(value = ""
            + "SELECT joined.id, joined.description, joined.activity, joined.support, joined.completed, joined.percentage, joined.\"order\" "
            + "FROM ( "
            + "SELECT "
            + "  pto.id AS id, "
            + "  COALESCE(pto.descripcion, co.descripcion) AS description, "
            + "  pto.actividad AS activity, "
            + "  pto.soporte AS support, "
            + "  COALESCE(pto.completado, false) AS completed, "
            + "  COALESCE(pto.porcentaje, 0) AS percentage, "
            + "  COALESCE(pto.orden, co.catalog_order) AS \"order\" "
            + "FROM ( "
            + "  SELECT "
            + "    c.*, "
            + "    ROW_NUMBER() OVER (ORDER BY c.id) AS catalog_order, "
            + "    LOWER(TRIM(c.descripcion)) AS normalized_description "
            + "  FROM seguimientos.contract_obligations c "
            + "  WHERE c.contrato_id = :contratoId "
            + ") co "
            + "LEFT JOIN LATERAL ( "
            + "  SELECT saved.* "
            + "  FROM seguimientos.payment_tracking_obligations saved "
            + "  WHERE saved.tracking_id = :trackingId "
            + "    AND ( "
            + "      LOWER(TRIM(saved.descripcion)) = co.normalized_description "
            + "      OR ( "
            + "        EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "        AND saved.orden = co.catalog_order - 1 "
            + "      ) "
            + "      OR ( "
            + "        NOT EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "        AND saved.orden = co.catalog_order "
            + "      ) "
            + "    ) "
            + "  ORDER BY "
            + "    CASE "
            + "      WHEN LOWER(TRIM(saved.descripcion)) = co.normalized_description THEN 0 "
            + "      WHEN EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "        AND saved.orden = co.catalog_order - 1 THEN 1 "
            + "      WHEN NOT EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "        AND saved.orden = co.catalog_order THEN 1 "
            + "      ELSE 3 "
            + "    END, "
            + "    saved.id "
            + "  LIMIT 1 "
            + ") pto ON true "
            + "UNION ALL "
            + "SELECT "
            + "  pto.id AS id, "
            + "  pto.descripcion AS description, "
            + "  pto.actividad AS activity, "
            + "  pto.soporte AS support, "
            + "  COALESCE(pto.completado, false) AS completed, "
            + "  COALESCE(pto.porcentaje, 0) AS percentage, "
            + "  pto.orden AS \"order\" "
            + "FROM seguimientos.payment_tracking_obligations pto "
            + "WHERE pto.tracking_id = :trackingId "
            + "  AND NOT EXISTS ( "
            + "    SELECT 1 "
            + "    FROM ( "
            + "      SELECT "
            + "        c.descripcion, "
            + "        ROW_NUMBER() OVER (ORDER BY c.id) AS catalog_order "
            + "      FROM seguimientos.contract_obligations c "
            + "      WHERE c.contrato_id = :contratoId "
            + "    ) co "
            + "    WHERE LOWER(TRIM(co.descripcion)) = LOWER(TRIM(pto.descripcion)) "
            + "       OR ( "
            + "         EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "         AND pto.orden = co.catalog_order - 1 "
            + "       ) "
            + "       OR ( "
            + "         NOT EXISTS (SELECT 1 FROM seguimientos.payment_tracking_obligations z WHERE z.tracking_id = :trackingId AND z.orden = 0) "
            + "         AND pto.orden = co.catalog_order "
            + "       ) "
            + "  ) "
            + ") joined "
            + "ORDER BY joined.\"order\", joined.id",
            nativeQuery = true)
    List<TrackingObligationView> findTrackingObligationsWithContractCatalog(
            @Param("contratoId") String contratoId,
            @Param("trackingId") Integer trackingId);

    List<PaymentTrackingObligation> findByReportIdIn(List<Integer> reportIds);

    void deleteByTrackingId(Integer trackingId);

    interface TrackingObligationView {
        Integer getId();

        String getDescription();

        String getActivity();

        String getSupport();

        Boolean getCompleted();

        Integer getPercentage();

        Integer getOrder();
    }
}
