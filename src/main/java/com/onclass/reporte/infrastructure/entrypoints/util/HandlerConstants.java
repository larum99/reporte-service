package com.onclass.reporte.infrastructure.entrypoints.util;

public final class HandlerConstants {
    private HandlerConstants() {}
    
    // Path variables
    public static final String ID_BOOTCAMP_PATH_VAR = "idBootcamp";
    
    // Log messages
    public static final String LOG_CREATING_REPORT = "Creando reporte para bootcamp con ID: {}";
    public static final String LOG_REPORT_CREATED = "Reporte de bootcamp creado exitosamente con messageId: {}";
    public static final String LOG_ERROR_CREATING_REPORT = "Error al crear reporte de bootcamp";
    public static final String LOG_ERROR_INCREMENTING_PERSONAS = "Error al incrementar personas para bootcamp {}";
    public static final String LOG_ERROR_PROCESSING_REQUEST = "Error procesando solicitud con messageId: {}";
}