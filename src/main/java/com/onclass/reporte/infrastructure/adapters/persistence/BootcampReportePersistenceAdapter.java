package com.onclass.reporte.infrastructure.adapters.persistence;

import com.onclass.reporte.domain.model.BootcampReporte;
import com.onclass.reporte.domain.spi.BootcampReportePersistencePort;
import com.onclass.reporte.infrastructure.adapters.persistence.entity.BootcampReporteEntity;
import com.onclass.reporte.infrastructure.adapters.persistence.mapper.BootcampReporteEntityMapper;
import com.onclass.reporte.infrastructure.adapters.persistence.repository.BootcampReporteRepository;
import reactor.core.publisher.Mono;

public class BootcampReportePersistenceAdapter implements BootcampReportePersistencePort {

    private final BootcampReporteRepository repository;
    private final BootcampReporteEntityMapper mapper;

    public BootcampReportePersistenceAdapter(BootcampReporteRepository repository, BootcampReporteEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<BootcampReporte> saveBootcampReporte(BootcampReporte reporte) {
        BootcampReporteEntity entity = mapper.toEntity(reporte);
        return repository.save(entity).map(mapper::toModel);
    }

    @Override
    public Mono<BootcampReporte> findByIdBootcamp(Long idBootcamp) {
        return repository.findByIdBootcamp(idBootcamp)
                .map(mapper::toModel);
    }
}
