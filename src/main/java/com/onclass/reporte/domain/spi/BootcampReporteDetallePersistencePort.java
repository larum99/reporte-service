package com.onclass.reporte.domain.spi;

import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import reactor.core.publisher.Mono;

public interface BootcampReporteDetallePersistencePort {
    Mono<BootcampReporteDetalle> obtenerBootcampConMasPersonas();

}
