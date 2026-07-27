package co.com.interkont.wsmiobra.config;

public class Constantes {
	
	
	// passwordEncoder
	
	public static final String NO_EXISTE = "No existe el dato";
	public static final String FALTAN_ATRIBUTOS = "Atributos incompletos o formato incorrecto";
	
	// Spring Security	
	public static final String ELIMINADO = "Registro eliminado";
	
	public static final String NO_MUNICIPIO = "No hay datos suficientes para obtener precio de la actividad";
	public static final String SIN_PRECIO = "No se encontro precio para la actividad";
	
	public static final String OBRA_INCORRECTA = "Obra Inválida";
	public static final String ELEMENTO_INCORRECTO = "Elemento Inválido";
	public static final String ESTADO_OBRA_INCORRECTO = "El estado de la obra es incorrecto";
	
	public static final String ACTIVIDAD_INCORRECTO = "Actividad Inválida";
	

	public static final String NO_EXISTE_ACTIVIDAD = "No se encontraron registros para actualizar.";
	public static final String ACTIVIDAD_ACTUALIZADA = "Se han actualizado correctamente: ";
	public static final String PLANIFICACION_COMPLETADA = "Planificación completada exitosamente ";
	
	public static final Integer DISTRIBUCION_ACTIVIDADES_PERIODO_V1= 1;
	public static final Integer DISTRIBUCION_ACTIVIDADES_PERIODO_V2= 2;
	public static final String DISTRIBUCION_ACTIVIDADES_PERIODO_VERSION_INCORRECTA= "La versión de cálculo o distribución de actividades por período es inválida";
	public static final String MIGRATION_OK = "Migración concluida correctamente";
	public static final String MODIFICACION_INICIADA_OK = "Modificación iniciada correctamente";
	public static final String MODIFICACION_EXISTENTE_OK = "Modificación ya existe y esta iniciada";
	public static final String MODIFICACION_DE_OBRA_CANCELADA = "Modificacion de Obra Cancelada";
	public static final String MODIFICACION_INICIADA_NOTFOUND = "La obra no se encuentra en modificación";
	public static final String MODIFICACION_DE_OBRA_FINALIZADA = "Modificacion de Obra Finalizada";
	public static final String NO_TIENE_CONTRATO_OBRA = "No existe contrato de obra";
	public static final int ESTADO_OBRA_MODIFICACION = 3;
	public static final int ESTADO_OBRA_EJECUCION = 1;
	public static final int ESTADO_OBRA_POR_INICIAR = 0;
	public static final int ESTADO_OBRA_SUSPENDIDA = 6;
	
	public static final String URLPROPERTIES = "./src/main/resources/application.properties";
	public static final String TEMPORAL_EXTENSION = ".new";
	public static final String FIELD_FILE_CRONOGRAMA = "appDev.fileEditCrograma";
	public static final String FIELD_FILE_GALERIA = "appDev.fileEditGaleria";
	public static final String FIELD_ENDPOINT = "appDev.endPoint";
	public static final String FILE_NOT_EXIST_CRONOGRAMA= "El archivo cronograma.js a editar no existe";
	public static final String FILE_NOT_EXIST_GALERIA= "El archivo galeria.js a editar no existe";
	public static final String MODIFICACION_INICIADA = "I";
	public static final String MODIFICACION_FINALIZADA = "F";
	
	public static final String ACTIVIDAD_AGREGADA= "A";
	public static final String ACTIVIDAD_CLONADA= "N";
	public static final String ACTIVIDAD_MODIFICADA = "M";
	public static final String ACTIVIDAD_ELIMINADA = "D";

	public static final Integer CONTRATO_EJECUCION = 1;
	
	public static final String CALCULO_REALIZADO = "Cálculos realizados correctamente";
	
	// passwordEncoder
	
	public static final String ENCODER = "Custom";
	public static final String KEY_ENCODER = "euNuWPuienBrq2t/lEnpCw3f3IpFuQRA";
	
	// Spring Security	
	public static final String LOGIN_URL = "/login";
	public static final String HEADER_AUTHORIZACION_KEY = "Authorization";
	public static final String TOKEN_BEARER_PREFIX = "Ikont ";

	// JWT	
	public static final String SUPER_SECRET_KEY = "lPOscTr2g6KeICpZ2WQ3CmxjWBfGAHOO";
	public static final long TOKEN_EXPIRATION_TIME = 864_000_000; // 10 day
	public static final String ISSUER_INFO = "/swagger-ui.html";	
	
	public static final Integer VIDEO_CAMARA = 1;
	public static final Integer VIDEO_COMPLEMENTARIO = 2;
	
	public static final String DATOS_INCORRECTOS = "Parámetros incorrectos";
	public static final String NO_EXISTE_OBRA = "Dato de obra inválido";
	public static final String REGISTRO_ELIMINADO = "Registro Eliminado";
	//////////////////////// MENSAJE HITOS Y SUBHITOS START ////////////////////////////////////////
	
	public static final String Error = "Error";
	public static final String Exito = "Exito";
	public static final String PorcenjateMayor = "El porcentaje para reportar avance no puede ser mayor a ";
	public static final String HitoCompletado = "Ya ha llegado al 100% de la actividad";
	public static final String UsuarioReportaFalta = "Debe indicar que usuario esta reportando el avance de la actividad.";
	public static final String UsuarioReportaSinPermisos = "Este usuario no tiene permisos para reporta avance en esta actividad.";
	public static final String AvanceReportadoCorrectamente="Avance reportado correctamente.";
	
	public static final String EstadoSinIniciar="Sin Iniciar";
	public static final String EstadoEnDesarrollo="En Desarrollo";
	public static final String EstadoFinalizo="Finalizó";
	public static final String EstadoNoAplica="No Aplica";
	public static final String HitoCreado="Hito Creado Correctamente.";

	// Payment Tracking
	public static final String PAYMENT_TRACKING_STATUS_PENDIENTE = "PENDIENTE";
	public static final String PAYMENT_TRACKING_STATUS_APROBADO = "APROBADO";
	public static final String PAYMENT_TRACKING_STATUS_DEVUELTO = "DEVUELTO";
	public static final String PAYMENT_TRACKING_STATUS_COMPLETADO = "COMPLETADO";
	public static final String PAYMENT_TRACKING_ACTION_RETURN_TO_CONTRACTOR = "RETURN_TO_CONTRACTOR";
	public static final String PAYMENT_TRACKING_ACTION_SEND_TO_SUPERVISOR = "SEND_TO_SUPERVISOR";
	public static final String PAYMENT_TRACKING_UNIT_UNGRD = "UNGRD";
	public static final String PAYMENT_TRACKING_UNIT_SPGR = "SPGR";
	public static final String PAYMENT_TRACKING_UNIT_FNGRD = "FNGRD";
	public static final String PAYMENT_TRACKING_UNIT_FONBUENAVENTURA = "FONBUENAVENTURA";
	public static final String PAYMENT_TRACKING_CONTRACT_TYPE_ORDEN_PROVEEDURIA = "ORDEN_PROVEEDURIA";
	/** Valor de id_tipo_fuente_contrato e id_linea_contrato que identifica Orden de Proveeduría. */
	public static final Integer PAYMENT_TRACKING_ORDEN_PROVEEDURIA_FUENTE_LINEA_ID = 2;
}
