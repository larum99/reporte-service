package com.onclass.reporte.domain.usecase;

import com.onclass.reporte.domain.api.BootcampReporteServicePort;
import com.onclass.reporte.domain.model.BootcampReporte;
import com.onclass.reporte.domain.spi.BootcampReportePersistencePort;
import com.onclass.reporte.domain.util.DomainConstants;
import reactor.core.publisher.Mono;

public class BootcampReporteUseCase implements BootcampReporteServicePort {

    private final BootcampReportePersistencePort bootcampReportePersistencePort;

    public BootcampReporteUseCase(BootcampReportePersistencePort bootcampReportePersistencePort) {
        this.bootcampReportePersistencePort = bootcampReportePersistencePort;
    }

    @Override
    public Mono<BootcampReporte> saveBootcampReport(BootcampReporte bootcampReport) {
        return bootcampReportePersistencePort.saveBootcampReporte(bootcampReport);
    }

    @Override
    public Mono<BootcampReporte> incrementarCantidadPersonas(Long idBootcamp) {
        return bootcampReportePersistencePort.findByIdBootcamp(idBootcamp)
                .flatMap(reporte -> {
                    BootcampReporte actualizado = new BootcampReporte(
                            reporte.id(),
                            reporte.idBootcamp(),
                            reporte.nombre(),
                            reporte.descripcion(),
                            reporte.fechaLanzamiento(),
                            reporte.duracion(),
                            reporte.cantidadCapacidades(),
                            reporte.cantidadTecnologias(),
                            reporte.cantidadPersonasInscritas() + DomainConstants.INCREMENTO_PERSONAS
                    );
                    return bootcampReportePersistencePort.saveBootcampReporte(actualizado);
                });
    }
}
