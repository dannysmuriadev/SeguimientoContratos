-- ============================================================================
-- 66.payment_tracking_column_comments.sql
-- Documenta columnas del dominio de Seguimiento de Pagos y relacionadas.
-- Aplica comentarios solo si la columna existe (script seguro para distintos entornos).
-- ============================================================================

CREATE OR REPLACE FUNCTION public.set_column_comment_if_exists(
    p_schema text,
    p_table text,
    p_column text,
    p_comment text
) RETURNS void
LANGUAGE plpgsql
AS $$
BEGIN
    IF EXISTS (
        SELECT 1
        FROM information_schema.columns c
        WHERE c.table_schema = p_schema
          AND c.table_name = p_table
          AND c.column_name = p_column
    ) THEN
        EXECUTE format(
            'COMMENT ON COLUMN %I.%I.%I IS %L',
            p_schema, p_table, p_column, p_comment
        );
    END IF;
END;
$$;

-- ============================================================================
-- Tabla maestra: payment_tracking_reports
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','id','Identificador unico del informe de seguimiento de pagos.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','contrato_id','Identificador del contrato al que pertenece el informe.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','codigo','Codigo funcional del informe (ej: INF-123).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','download_uniquecode_control','Codigo de control temporal para validar descarga de reporte.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','estado','Estado global del tramite (PENDIENTE, DEVUELTO, COMPLETADO, etc.).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','fecha_inicio','Fecha inicial del periodo reportado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','fecha_fin','Fecha final del periodo reportado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','tipo_pago','Tipo de pago declarado en el seguimiento.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','numero_pago','Numero de pago dentro del plan de pagos del contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','cantidad_total_pagos','Cantidad total de pagos pactados para el contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','valor_pago','Valor monetario del pago en evaluacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_tracking_completado','Bandera de finalizacion del paso Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_retention_completado','Bandera de finalizacion del paso Retencion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_ahe_completado','Bandera de finalizacion del paso Ejecucion AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_pila_completado','Bandera de finalizacion del paso PILA.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_supplementary_completado','Bandera de finalizacion del paso Complementarios.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_contractor_signature_completado','Bandera de finalizacion del paso Firma Contratista.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','paso_supervisor_completado','Bandera de finalizacion del paso Certificacion Supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','usuario_creacion','Usuario que crea el informe.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','fecha_creacion','Fecha y hora de creacion del informe.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','usuario_modificacion','Usuario de ultima modificacion del informe.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports','fecha_modificacion','Fecha y hora de ultima modificacion del informe.');

-- ============================================================================
-- Auditoria de descarga: payment_tracking_reports_audit
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports_audit','id','Identificador unico de auditoria de descarga.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports_audit','report_id','Referencia al informe auditado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports_audit','uniquecode','Codigo unico utilizado para control de descarga.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_reports_audit','fecha_hora','Fecha y hora del evento de auditoria.');

-- ============================================================================
-- Paso Tracking: payment_tracking_step_tracking
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','id','Identificador unico de cabecera Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','fecha_inicio','Fecha de inicio del periodo del paso Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','fecha_fin','Fecha de fin del periodo del paso Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','tipo_pago','Tipo de pago seleccionado en Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','numero_pago','Numero de pago diligenciado en Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','total_pagos','Total de pagos definido en Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','valor_pago','Valor de pago informado en Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','es_facturador_electronico','Indica si el contratista es facturador electronico.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','modifica_declaracion_retencion','Indica si modifica declaracion de retencion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','numero_factura','Numero de factura asociado al periodo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','fecha_factura','Fecha de la factura reportada.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','valor_iva','Valor de IVA de la factura.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','tiene_retegarantia','Indica si aplica retegarantia.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','valor_retegarantia','Valor monetario de retegarantia.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','porcentaje_retegarantia','Porcentaje de retegarantia aplicado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','numero_ratificacion','Numero de ratificacion asociado al pago.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','fecha_creacion','Fecha de creacion del registro Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_tracking','fecha_modificacion','Fecha de ultima modificacion del Tracking.');

-- Tracking details
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','id','Identificador unico del detalle de obligacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','tracking_id','Referencia a cabecera del paso Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','report_id','Referencia al informe maestro para trazabilidad.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','descripcion','Descripcion de la obligacion contractual.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','actividad','Actividad ejecutada para la obligacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','soporte','Evidencia/soporte asociado a la actividad.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','completado','Bandera de cumplimiento de la obligacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','porcentaje','Porcentaje de avance de la obligacion contractual (1-100). 100 implica completada.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_obligations','orden','Orden de presentacion del item.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','id','Identificador unico de ubicacion de ejecucion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','tracking_id','Referencia a cabecera del paso Tracking.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','contrato_id','Contrato asociado para reutilizar ubicaciones por contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','departamento','Departamento de ejecucion/inversion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','municipio','Municipio de ejecucion/inversion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_execution_locations','porcentaje_inversion','Porcentaje de inversion de la ubicacion en el periodo.');

-- ============================================================================
-- Paso Retencion
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','id','Identificador unico de cabecera Retencion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','ingresos_supera_uvt','Indica si los ingresos superan UVT.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','tiene_soporte_afc','Indica si adjunta soporte AFC.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','tiene_soporte_pension_voluntaria','Indica si adjunta soporte de pension voluntaria.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','tiene_soporte_intereses_vivienda','Indica si adjunta soporte de intereses de vivienda.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','tiene_soporte_medicina_prepagada','Indica si adjunta soporte de medicina prepagada.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','hijos_menores_18','Indica carga por hijos menores de 18.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','hijos_18_a_23','Indica carga por hijos entre 18 y 23.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','hijos_discapacitados','Indica carga por hijos con discapacidad.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','conyugue_a_cargo','Indica conyuge dependiente.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','padres_hermanos_a_cargo','Indica padres o hermanos dependientes.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','observaciones','Observaciones del paso de retencion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','fecha_creacion','Fecha de creacion del registro Retencion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_retention','fecha_modificacion','Fecha de ultima modificacion del registro Retencion.');

-- ============================================================================
-- Paso AHE
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_execution','id','Identificador unico de cabecera AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_execution','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_execution','analisis_ejecucion','Analisis narrativo de ejecucion AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_execution','fecha_creacion','Fecha de creacion de cabecera AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_execution','fecha_modificacion','Fecha de modificacion de cabecera AHE.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','id','Identificador unico de entrega AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','ahe_execution_id','Referencia a cabecera AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','actividad_kit','Item kit o actividad entregada.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','departamento','Departamento donde se reporta la entrega.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','municipio','Municipio donde se reporta la entrega.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_ahe_deliveries','cantidad','Cantidad entregada.');

-- ============================================================================
-- Paso PILA
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','id','Identificador unico de cabecera PILA.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','valor_honorarios','Valor de honorarios sin IVA.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','ibc_calculado','Ingreso base de cotizacion calculado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','nivel_riesgo_arl','Nivel de riesgo ARL aplicable.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','cotiza_pension','Indica si cotiza pension.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','numero_planilla','Numero de planilla PILA.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','dias_cotizados','Dias cotizados en el periodo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','valor_cotizado','Valor total cotizado del periodo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','valor_salud','Valor a cotizar por salud.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','valor_pension','Valor a cotizar por pension.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','valor_arl','Valor a cotizar por ARL.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','total_contract_value_to_quote','Total a cotizar para el contrato segun reglas del modulo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','total_quote_accumulated','Total cotizado acumulado para comparativo/cierre.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','fecha_certificacion','Fecha de certificacion del profesional.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','quien_expide','Nombre de quien expide la certificacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','numero_identificacion_expide','Identificacion de quien expide la certificacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','tarjeta_profesional','Tarjeta profesional del certificador.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','fecha_creacion','Fecha de creacion del registro PILA.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_pila','fecha_modificacion','Fecha de ultima modificacion del registro PILA.');

-- ============================================================================
-- Paso Complementarios
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','id','Identificador unico de cabecera Complementarios.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','es_afiliado_caja_empleados','Indica afiliacion a caja de empleados.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','tiene_embargos_vigentes','Indica si existen embargos vigentes.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','autoriza_descuento','Indica autorizacion de descuento.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','valor_descuento','Valor del descuento autorizado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','registra_apoyo_supervision','Indica si registra apoyos a supervision.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','temas_relevantes','Temas relevantes del periodo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','detalle_embargo','Detalle textual del embargo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','observaciones_periodo_certificado','Observaciones del periodo certificado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','fecha_creacion','Fecha de creacion del registro Complementarios.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supplementary','fecha_modificacion','Fecha de ultima modificacion del registro Complementarios.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','id','Identificador unico del soporte complementario.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','supplementary_id','Referencia a cabecera Complementarios.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','numero_contrato','Numero de contrato del soporte relacionado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','nombre_contratista','Nombre del contratista del soporte.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','valor','Valor monetario del soporte.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','estado','Estado del soporte en el periodo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','porcentaje_ejecucion_fisica','Porcentaje de ejecucion fisica reportado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','porcentaje_ejecucion_financiera','Porcentaje de ejecucion financiera reportado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supplementary_supports','observaciones','Observaciones del soporte complementario.');

-- ============================================================================
-- Paso Firma Contratista
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','id','Identificador unico de cabecera firma contratista (legacy).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','documento_soporte_cuenta','Ruta o nombre del soporte de cuenta de cobro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','documento_soporte_cuenta_id','Identificador externo del soporte de cuenta de cobro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','documento_soporte_ejecucion','Ruta o nombre del soporte de ejecucion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','documento_soporte_ejecucion_id','Identificador externo del soporte de ejecucion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','informe_firmado','Ruta o nombre del informe firmado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','informe_firmado_id','Identificador externo del informe firmado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','fecha_creacion','Fecha de creacion del registro legacy de firma.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_contractor_signature','fecha_modificacion','Fecha de ultima modificacion del registro legacy de firma.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','id','Identificador unico del documento de firma contratista.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','tipo_documento','Tipo funcional del documento (account_support, execution_support, signed_report).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','nombre_archivo','Nombre logico del archivo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','ruta_archivo','Ruta o identificador de almacenamiento del archivo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','tamanio_bytes','Tamano del archivo en bytes.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','fecha_carga','Fecha y hora de carga del documento.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','usuario_carga','Usuario que realizo la carga.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_contractor_signature_documents','external_document_id','Identificador del documento en sistema externo de archivos.');

-- ============================================================================
-- Paso Validacion de Apoyos
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','id','Identificador unico de cabecera administrativa de validacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','unit_executor','Unidad ejecutora del gasto (UNGRD/SPGR).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','created_by','Usuario creador de la cabecera administrativa.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','created_at','Fecha de creacion de cabecera administrativa.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','updated_by','Usuario de ultima modificacion de cabecera administrativa.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_header','updated_at','Fecha de ultima modificacion de cabecera administrativa.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','id','Identificador unico del detalle administrativo (modelo legacy/intermedio).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','unit_executor','Unidad ejecutora del registro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','rubro_code','Codigo de rubro presupuestal.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','budget_use_id','Codigo de uso presupuestal.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','obligated_value','Valor a obligar para el rubro/uso.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','created_by','Usuario creador del detalle administrativo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','created_at','Fecha de creacion del detalle administrativo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','updated_by','Usuario de ultima modificacion del detalle administrativo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_admin_details','updated_at','Fecha de ultima modificacion del detalle administrativo.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','id','Identificador unico del detalle UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','header_id','Referencia a cabecera administrativa.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','rubro_code','Codigo de rubro UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','rubro_description','Descripcion del rubro UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','budget_use_id','Codigo de uso presupuestal.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','budget_use_description','Descripcion de uso presupuestal.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','obligated_value','Valor a obligar para detalle UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','created_by','Usuario creador del detalle UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','created_at','Fecha de creacion del detalle UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','updated_by','Usuario de ultima modificacion del detalle UNGRD.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_ungrd_details','updated_at','Fecha de ultima modificacion del detalle UNGRD.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','id','Identificador unico del detalle SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','header_id','Referencia a cabecera administrativa.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','bpin_code','Codigo BPIN del proyecto SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','bpin_description','Descripcion del BPIN.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','obligated_value','Valor a obligar para detalle SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','created_by','Usuario creador del detalle SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','created_at','Fecha de creacion del detalle SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','updated_by','Usuario de ultima modificacion del detalle SPGR.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_spgr_details','updated_at','Fecha de ultima modificacion del detalle SPGR.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','id','Identificador unico de aprobacion por rol de apoyo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','third_party_id','Identificador del tercero/usuario aprobador.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','support_type_id','Tipo de apoyo (tecnico, juridico, financiero, administrativo).');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','status','Estado de la aprobacion del rol.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','observation','Observacion de devolucion o aprobacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','status_date','Fecha en que se actualiza el estado de aprobacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','created_by','Usuario creador del registro de aprobacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','created_at','Fecha de creacion del registro de aprobacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','updated_by','Usuario de ultima modificacion del registro de aprobacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_support_validation_approvals','updated_at','Fecha de ultima modificacion del registro de aprobacion.');

-- ============================================================================
-- Paso Certificacion Supervisor
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','id','Identificador unico de cabecera de certificacion supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','estado_certificacion','Estado de certificacion definido por supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','archivo_supervisor','Ruta o identificador del archivo firmado por supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','comentarios_finales','Comentarios finales del supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','fecha_creacion','Fecha de creacion del registro de certificacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_step_supervisor_certification','fecha_modificacion','Fecha de ultima modificacion del registro de certificacion.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','id','Identificador unico del item de catalogo de certificacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','item_number','Numero funcional del item.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','certification_text','Texto legal/funcional que debe validar supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','applies_all_contracts','Indica si el item aplica a todo tipo de contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','requires_professional_services','Indica si el item aplica solo a servicios profesionales.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','payment_phase','Fase de pago en la que aplica el item.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','display_order','Orden de visualizacion del item.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_supervisor_certifications','active','Bandera de vigencia del item de catalogo.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','id','Identificador unico de item marcado por reporte.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','report_id','Referencia al informe maestro.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','catalog_id','Referencia al item de catalogo de certificacion.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','checked','Indica si el item fue marcado por el supervisor.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','created_by','Usuario creador del item de certificacion marcado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','created_at','Fecha de creacion del item de certificacion marcado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','updated_by','Usuario de ultima modificacion del item de certificacion marcado.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_supervisor_certification_items','updated_at','Fecha de ultima modificacion del item de certificacion marcado.');

-- ============================================================================
-- Catalogos auxiliares del dominio
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','tbl_tipos_pago_seguimiento','id','Identificador del tipo de pago.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_tipos_pago_seguimiento','nombre','Nombre del tipo de pago visible en formulario.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_tipos_pago_seguimiento','estado','Bandera de vigencia del tipo de pago.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_tipos_pago_seguimiento','orden','Orden de visualizacion del catalogo.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_item_kits','id','Identificador del item kit.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_item_kits','name','Nombre del item kit para AHE.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_item_kits','display_order','Orden de visualizacion del item kit.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_item_kits','active','Bandera de vigencia del item kit.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_departments','id','Identificador del departamento en catalogo interno.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_departments','name','Nombre del departamento.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_departments','display_order','Orden de visualizacion del departamento.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_departments','active','Bandera de vigencia del departamento.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_municipalities','id','Identificador del municipio en catalogo interno.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_municipalities','department_id','Referencia al departamento padre del municipio.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_municipalities','name','Nombre del municipio.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_municipalities','display_order','Orden de visualizacion del municipio.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_municipalities','active','Bandera de vigencia del municipio.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_spgr_bpins','id','Identificador del registro BPIN.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_spgr_bpins','code','Codigo BPIN.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_spgr_bpins','description','Descripcion del BPIN.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_spgr_bpins','display_order','Orden de visualizacion del BPIN.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_spgr_bpins','active','Bandera de vigencia del BPIN.');

SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_smmlv','id','Identificador del registro SMMLV.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_smmlv','anio','Ano del salario minimo.');
SELECT public.set_column_comment_if_exists('seguimientos','payment_tracking_catalog_smmlv','monto','Valor del salario minimo para el ano.');

SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','id','Identificador unico de obligacion catalogada por contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','contrato_id','Contrato al que pertenece la obligacion catalogada.');
SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','codigo','Codigo funcional de la obligacion de contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','descripcion','Descripcion de la obligacion de contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','fecha_creacion','Fecha de creacion del catalogo de obligacion.');
SELECT public.set_column_comment_if_exists('seguimientos','contract_obligations','usuario_creacion','Usuario creador de la obligacion de contrato.');

-- ============================================================================
-- Tablas legacy relacionadas en el mismo esquema
-- ============================================================================
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','id','Identificador unico del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','fecha_inicio','Fecha inicial del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','fecha_final','Fecha final del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','created_at','Fecha de creacion del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','created_by','Usuario creador del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','updated_at','Fecha de ultima modificacion del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','updated_by','Usuario de ultima modificacion del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','id_documento_supervisor','Documento de supervisor asociado al seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','observacion_contratista','Observacion ingresada por contratista en seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','observacion_supervisor','Observacion ingresada por supervisor en seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','consecutivo_seguimientos','Consecutivo interno del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','idcontrato','Contrato asociado al seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos','id_documento','Documento principal asociado al seguimiento legacy.');

SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','id','Identificador unico del detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','id_obligacion','Identificador de obligacion referenciada en detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','obligacion','Texto de obligacion en detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','actividades_realizadas','Actividades reportadas en detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','soporte','Soporte reportado en detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','obligacion_completada','Bandera de completitud de obligacion en detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','id_seguimiento','Referencia al seguimiento cabecera legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','created_at','Fecha de creacion de detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','created_by','Usuario creador de detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','updated_at','Fecha de ultima modificacion de detalle legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','seguimientos_detalles','updated_by','Usuario de ultima modificacion de detalle legacy.');

SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','id','Identificador unico de obligacion especifica legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','descripcion','Descripcion de obligacion especifica por contrato.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','created_at','Fecha de creacion de obligacion especifica.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','created_by','Usuario creador de obligacion especifica.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','updated_at','Fecha de ultima modificacion de obligacion especifica.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','updated_by','Usuario de ultima modificacion de obligacion especifica.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','idcontrato','Contrato asociado a la obligacion especifica.');
SELECT public.set_column_comment_if_exists('seguimientos','obligaciones_especificas_contratos','consecutivo_obligaciones','Consecutivo de obligacion en el contrato.');

SELECT public.set_column_comment_if_exists('seguimientos','tbl_estados_seguimientos_contratos','id','Identificador del estado de seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_estados_seguimientos_contratos','nombre','Nombre del estado del seguimiento legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_estados_seguimientos_contratos','cuenta_id','Cuenta/tenant asociada al estado legacy.');
SELECT public.set_column_comment_if_exists('seguimientos','tbl_estados_seguimientos_contratos','estado','Bandera de vigencia del estado legacy.');

-- Limpieza opcional de helper
DROP FUNCTION IF EXISTS public.set_column_comment_if_exists(text,text,text,text);

