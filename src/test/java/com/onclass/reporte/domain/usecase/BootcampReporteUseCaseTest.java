package com.onclass.reporte.domain.usecase;

import com.onclass.reporte.domain.model.BootcampReporte;
import com.onclass.reporte.domain.spi.BootcampReportePersistencePort;
import com.onclass.reporte.domain.util.DomainConstants;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BootcampReporteUseCaseTest {

    @Mock
    private BootcampReportePersistencePort bootcampReportePersistencePort;

    @InjectMocks
    private BootcampReporteUseCase bootcampReporteUseCase;

    @Test
    void saveBootcampReport_WhenValidReport_ShouldReturnSavedReport() {
        // Arrange
        BootcampReporte bootcampReporte = new BootcampReporte(
                "1", 1L, "Test Bootcamp", "Description", 
                LocalDate.now(), 90, 3, 5, 10
        );
        when(bootcampReportePersistencePort.saveBootcampReporte(any(BootcampReporte.class)))
                .thenReturn(Mono.just(bootcampReporte));

        // Act & Assert
        StepVerifier.create(bootcampReporteUseCase.saveBootcampReport(bootcampReporte))
                .expectNext(bootcampReporte)
                .verifyComplete();
    }

    @Test
    void incrementarCantidadPersonas_WhenBootcampExists_ShouldIncrementPersonas() {
        // Arrange
        Long idBootcamp = 1L;
        BootcampReporte existingReporte = new BootcampReporte(
                "1", idBootcamp, "Test Bootcamp", "Description", 
                LocalDate.now(), 90, 3, 5, 10
        );
        BootcampReporte updatedReporte = new BootcampReporte(
                "1", idBootcamp, "Test Bootcamp", "Description", 
                LocalDate.now(), 90, 3, 5, 10 + DomainConstants.INCREMENTO_PERSONAS
        );

        when(bootcampReportePersistencePort.findByIdBootcamp(idBootcamp))
                .thenReturn(Mono.just(existingReporte));
        when(bootcampReportePersistencePort.saveBootcampReporte(any(BootcampReporte.class)))
                .thenReturn(Mono.just(updatedReporte));

        // Act & Assert
        StepVerifier.create(bootcampReporteUseCase.incrementarCantidadPersonas(idBootcamp))
                .expectNext(updatedReporte)
                .verifyComplete();
    }
}