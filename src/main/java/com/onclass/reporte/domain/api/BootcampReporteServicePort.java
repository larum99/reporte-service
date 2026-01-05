package com.onclass.reporte.domain.api;

import com.onclass.reporte.domain.model.BootcampReporte;
import reactor.core.publisher.Mono;

public interface BootcampReporteServicePort {

    Mono<BootcampReporte> saveBootcampReport(BootcampReporte bootcampReport);
    Mono<BootcampReporte> incrementarCantidadPersonas(Long idBootcamp);
}
