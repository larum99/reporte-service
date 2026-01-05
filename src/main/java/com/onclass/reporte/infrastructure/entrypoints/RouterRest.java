package com.onclass.reporte.infrastructure.entrypoints;

import com.onclass.reporte.application.configSwagger.BootcampReporteApiDoc;
import com.onclass.reporte.application.configSwagger.BootcampReporteMasExitosoApiDoc;
import com.onclass.reporte.application.configSwagger.BootcampReporteUpdatePersonasApiDoc;
import com.onclass.reporte.infrastructure.entrypoints.handler.BootcampReporteDetalleHandlerImpl;
import com.onclass.reporte.infrastructure.entrypoints.handler.BootcampReporteHandlerImpl;
import com.onclass.reporte.infrastructure.entrypoints.util.Constants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @BootcampReporteApiDoc
    public RouterFunction<ServerResponse> createBootcampReportRoute(BootcampReporteHandlerImpl handler) {
        return route(POST(Constants.REPORTE_BOOTCAMP_PATH), handler::createBootcampReport);
    }

    @Bean
    @BootcampReporteUpdatePersonasApiDoc
    public RouterFunction<ServerResponse> updatePersonasRoute(BootcampReporteHandlerImpl handler) {
        return route(PUT(Constants.REPORTE_BOOTCAMP_PATH + "/{idBootcamp}/personas"), handler::incrementarCantidadPersonas);
    }

    @Bean
    @BootcampReporteMasExitosoApiDoc
    public RouterFunction<ServerResponse> getBootcampMasExitosoRoute(BootcampReporteDetalleHandlerImpl handler) {
        return route(GET(Constants.REPORTE_BOOTCAMP_PATH + "/detalle/mas-exitoso"), handler::obtenerBootcampMasExitoso);
    }
}
