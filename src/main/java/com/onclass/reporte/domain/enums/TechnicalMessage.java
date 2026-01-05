package com.onclass.reporte.domain.enums;

public enum TechnicalMessage {

    INTERNAL_ERROR("500", "Ha ocurrido un error interno, por favor intente nuevamente"),
    INVALID_REQUEST("400", "Solicitud incorrecta, por favor verifique los datos"),

    // Específicos para reportes
    REPORT_SAVE_FAILED("500-1", "No se pudo registrar el reporte del bootcamp"),
    REPORT_CREATED("201", "Reporte del bootcamp registrado exitosamente");

    private final String code;
    private final String description;

    TechnicalMessage(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
