package com.onclass.reporte.domain.usecase;

import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import com.onclass.reporte.domain.spi.BootcampReporteDetallePersistencePort;
import com.onclass.reporte.domain.spi.PersonaClientPort;
import com.onclass.reporte.domain.util.PersonaReporteModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BootcampReporteDetalleUseCaseTest {

    @Mock
    private BootcampReporteDetallePersistencePort bootcampReporteDetallePersistencePort;

    @Mock
    private PersonaClientPort personaClientPort;

    @InjectMocks
    private BootcampReporteDetalleUseCase bootcampReporteDetalleUseCase;

    @Test
    void obtenerBootcampMasExitoso_WhenBootcampExists_ShouldReturnBootcampWithPersonas() {
        // Arrange
        Long idBootcamp = 1L;
        BootcampReporteDetalle bootcamp = new BootcampReporteDetalle(
                idBootcamp, "Test Bootcamp", "Description", 90,
                LocalDate.now(), 3, 5, 25, null
        );
        
        List<PersonaReporteModel> personas = List.of(
                new PersonaReporteModel(1L, "Juan", "juan@test.com"),
                new PersonaReporteModel(2L, "Ana", "ana@test.com")
        );

        when(bootcampReporteDetallePersistencePort.obtenerBootcampConMasPersonas())
                .thenReturn(Mono.just(bootcamp));
        when(personaClientPort.obtenerPersonasPorBootcamp(idBootcamp))
                .thenReturn(Flux.fromIterable(personas));

        // Act & Assert
        StepVerifier.create(bootcampReporteDetalleUseCase.obtenerBootcampMasExitoso())
                .expectNextMatches(result -> 
                        result.getIdBootcamp().equals(idBootcamp) && 
                        result.getPersonas().size() == 2)
                .verifyComplete();
    }

    @Test
    void obtenerBootcampMasExitoso_WhenNoBootcamp_ShouldReturnEmpty() {
        // Arrange
        when(bootcampReporteDetallePersistencePort.obtenerBootcampConMasPersonas())
                .thenReturn(Mono.empty());

        // Act & Assert
        StepVerifier.create(bootcampReporteDetalleUseCase.obtenerBootcampMasExitoso())
                .verifyComplete();
    }
}