package com.onclass.reporte.infrastructure.adapters.persistence;

import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import com.onclass.reporte.domain.spi.BootcampReporteDetallePersistencePort;
import com.onclass.reporte.infrastructure.adapters.persistence.mapper.BootcampReporteEntityMapper;
import com.onclass.reporte.infrastructure.adapters.persistence.repository.BootcampReporteDetalleRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class BootcampReporteDetallePersistenceAdapter implements BootcampReporteDetallePersistencePort {

    private final BootcampReporteDetalleRepository repository;
    private final BootcampReporteEntityMapper mapper;

    public BootcampReporteDetallePersistenceAdapter(
            BootcampReporteDetalleRepository repository,
            BootcampReporteEntityMapper mapper
    ) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<BootcampReporteDetalle> obtenerBootcampConMasPersonas() {
        return repository.findTopByOrderByCantidadPersonasInscritasDesc()
                .map(entity -> new BootcampReporteDetalle(
                        entity.getIdBootcamp(),
                        entity.getNombre(),
                        entity.getDescripcion(),
                        entity.getDuracion(),
                        entity.getFechaLanzamiento(),
                        entity.getCantidadCapacidades(),
                        entity.getCantidadTecnologias(),
                        entity.getCantidadPersonasInscritas(),
                        null
                ));
    }
}
