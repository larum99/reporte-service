package com.onclass.reporte.domain.api;

import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import reactor.core.publisher.Mono;

public interface BootcampReporteDetalleServicePort {
    Mono<BootcampReporteDetalle> obtenerBootcampMasExitoso();
}
