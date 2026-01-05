package com.onclass.reporte.application.configSwagger;

public final class ApiConstants {
    private ApiConstants() {}

    // Rutas
    public static final String PATH_REPORTE_BOOTCAMPS = "/reporte-bootcamps";
    public static final String PATH_INCREMENTAR_PERSONAS = "/{idBootcamp}/personas";
    public static final String PATH_BOOTCAMP_MAS_EXITOSO = "/detalle/mas-exitoso";

    // Headers
    public static final String HEADER_X_MESSAGE_ID = "x-message-id";
    public static final String HEADER_X_MESSAGE_ID_DESC = "Identificador único del mensaje";

    // Operations
    public static final String CREATE_BOOTCAMP_REPORT_OPERATION_ID = "createBootcampReport";
    public static final String CREATE_BOOTCAMP_REPORT_SUMMARY = "Crear un nuevo reporte de bootcamp";
    public static final String UPDATE_PERSONAS_OPERATION_ID = "incrementarCantidadPersonas";
    public static final String UPDATE_PERSONAS_SUMMARY = "Incrementar cantidad de personas en bootcamp";
    public static final String GET_BOOTCAMP_MAS_EXITOSO_OPERATION_ID = "obtenerBootcampMasExitoso";
    public static final String GET_BOOTCAMP_MAS_EXITOSO_SUMMARY = "Obtener el bootcamp más exitoso";

    // Descriptions
    public static final String CREATE_BOOTCAMP_REPORT_DESCRIPTION = "Crea un nuevo reporte de bootcamp con la información proporcionada";
    public static final String UPDATE_PERSONAS_DESCRIPTION = "Incrementa en 1 la cantidad de personas inscritas en el bootcamp especificado";
    public static final String GET_BOOTCAMP_MAS_EXITOSO_DESCRIPTION = "Obtiene el bootcamp con mayor cantidad de personas inscritas";

    // Respuestas
    public static final String RESPONSE_201 = "Reporte de bootcamp creado exitosamente";
    public static final String RESPONSE_200 = "Operación realizada correctamente";
    public static final String RESPONSE_400 = "Parámetros inválidos";
    public static final String RESPONSE_404 = "Bootcamp no encontrado";
    public static final String RESPONSE_500 = "Error interno del servidor";

    // Códigos HTTP
    public static final String HTTP_OK = "200";
    public static final String HTTP_CREATED = "201";
    public static final String HTTP_BAD_REQUEST = "400";
    public static final String HTTP_NOT_FOUND = "404";
    public static final String HTTP_INTERNAL_ERROR = "500";

    // Request body
    public static final String REQUEST_BODY_BOOTCAMP_DESCRIPTION = "Datos del reporte de bootcamp";

    // Bean methods
    public static final String BEAN_METHOD_CREATE_BOOTCAMP_REPORT = "createBootcampReport";
    public static final String BEAN_METHOD_INCREMENTAR_PERSONAS = "incrementarCantidadPersonas";
    public static final String BEAN_METHOD_BOOTCAMP_MAS_EXITOSO = "obtenerBootcampMasExitoso";

    // Schema types
    public static final String SCHEMA_TYPE_STRING = "string";
    public static final String SCHEMA_TYPE_INTEGER = "integer";

    // Example names
    public static final String EXAMPLE_NAME_BOOTCAMP_REPORTE = "Ejemplo BootcampReporte";

    // Parameters
    public static final String PARAM_ID_BOOTCAMP = "idBootcamp";
    public static final String PARAM_ID_BOOTCAMP_DESC = "ID del bootcamp";
}