package com.onclass.reporte.domain.spi;

import com.onclass.reporte.domain.model.BootcampReporte;
import reactor.core.publisher.Mono;

public interface BootcampReportePersistencePort {

    Mono<BootcampReporte> saveBootcampReporte(BootcampReporte report);
    Mono<BootcampReporte> findByIdBootcamp(Long idBootcamp);
}
