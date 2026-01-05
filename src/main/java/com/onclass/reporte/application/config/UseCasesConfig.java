package com.onclass.reporte.application.config;

import com.onclass.reporte.domain.api.BootcampReporteDetalleServicePort;
import com.onclass.reporte.domain.api.BootcampReporteServicePort;
import com.onclass.reporte.domain.spi.BootcampReporteDetallePersistencePort;
import com.onclass.reporte.domain.spi.BootcampReportePersistencePort;
import com.onclass.reporte.domain.spi.PersonaClientPort;
import com.onclass.reporte.domain.usecase.BootcampReporteDetalleUseCase;
import com.onclass.reporte.domain.usecase.BootcampReporteUseCase;
import com.onclass.reporte.infrastructure.adapters.persistence.BootcampReportePersistenceAdapter;
import com.onclass.reporte.infrastructure.adapters.persistence.mapper.BootcampReporteEntityMapper;
import com.onclass.reporte.infrastructure.adapters.persistence.repository.BootcampReporteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

    @Bean
    public BootcampReportePersistencePort bootcampReportePersistencePort(
            BootcampReporteRepository reporteRepository,
            BootcampReporteEntityMapper reporteEntityMapper
    ) {
        return new BootcampReportePersistenceAdapter(reporteRepository, reporteEntityMapper);
    }

    @Bean
    public BootcampReporteServicePort bootcampReporteServicePort(
            BootcampReportePersistencePort reportePersistencePort
    ) {
        return new BootcampReporteUseCase(reportePersistencePort);
    }

    @Bean
    public BootcampReporteDetalleServicePort bootcampReporteDetalleServicePort(
            BootcampReporteDetallePersistencePort detallePersistencePort, PersonaClientPort personaClientPort
    ) {
        return new BootcampReporteDetalleUseCase(detallePersistencePort, personaClientPort);
    }
}
