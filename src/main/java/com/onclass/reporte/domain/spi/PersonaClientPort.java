package com.onclass.reporte.domain.spi;

import com.onclass.reporte.domain.util.PersonaReporteModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PersonaClientPort {
    Flux<PersonaReporteModel> obtenerPersonasPorBootcamp(Long bootcampId);
    Mono<PersonaReporteModel> obtenerPersonaPorId(Long personaId);
}
