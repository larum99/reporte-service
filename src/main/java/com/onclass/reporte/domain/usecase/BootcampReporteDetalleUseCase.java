package com.onclass.reporte.domain.usecase;

import com.onclass.reporte.domain.api.BootcampReporteDetalleServicePort;
import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import com.onclass.reporte.domain.spi.BootcampReporteDetallePersistencePort;
import com.onclass.reporte.domain.spi.PersonaClientPort;
import reactor.core.publisher.Mono;

public class BootcampReporteDetalleUseCase implements BootcampReporteDetalleServicePort {
    private final BootcampReporteDetallePersistencePort bootcampReporteDetallePersistencePort;
    private final PersonaClientPort personaClientPort;

    public BootcampReporteDetalleUseCase(
            BootcampReporteDetallePersistencePort bootcampReporteDetallePersistencePort,
            PersonaClientPort personaClientPort
    ) {
        this.bootcampReporteDetallePersistencePort = bootcampReporteDetallePersistencePort;
        this.personaClientPort = personaClientPort;
    }

    @Override
    public Mono<BootcampReporteDetalle> obtenerBootcampMasExitoso() {
        return bootcampReporteDetallePersistencePort.obtenerBootcampConMasPersonas()
                .flatMap(bootcamp -> personaClientPort.obtenerPersonasPorBootcamp(bootcamp.getIdBootcamp())
                        .collectList()
                        .map(personas -> {
                            bootcamp.setPersonas(personas);
                            return bootcamp;
                        })
                        .onErrorReturn(bootcamp)
                );
    }
}
