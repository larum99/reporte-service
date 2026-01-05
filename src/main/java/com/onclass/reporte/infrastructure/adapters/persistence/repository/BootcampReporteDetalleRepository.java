package com.onclass.reporte.infrastructure.adapters.persistence.repository;

import com.onclass.reporte.infrastructure.adapters.persistence.entity.BootcampReporteEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface BootcampReporteDetalleRepository extends ReactiveMongoRepository<BootcampReporteEntity, String> {

    Mono<BootcampReporteEntity> findTopByOrderByCantidadPersonasInscritasDesc();
}
