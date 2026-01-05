package com.onclass.reporte.infrastructure.adapters.util;

public final class ClientConstants {
    private ClientConstants() {}
    
    public static final String PERSONA_BOOTCAMPS_PATH = "/persona-bootcamps/bootcamp/{bootcampId}";
    public static final String PERSONAS_BY_ID_PATH = "/personas/{id}";
    public static final String PERSONA_SERVICE_URL_PROPERTY = "${services.persona.url}";
}