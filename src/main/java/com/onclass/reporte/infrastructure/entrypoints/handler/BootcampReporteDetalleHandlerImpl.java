package com.onclass.reporte.infrastructure.entrypoints.handler;

import com.onclass.reporte.domain.api.BootcampReporteDetalleServicePort;
import com.onclass.reporte.infrastructure.entrypoints.mapper.BootcampReporteDetalleMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class BootcampReporteDetalleHandlerImpl {

    private final BootcampReporteDetalleServicePort servicePort;
    private final BootcampReporteDetalleMapper mapper;

    public BootcampReporteDetalleHandlerImpl(
            BootcampReporteDetalleServicePort servicePort,
            BootcampReporteDetalleMapper mapper
    ) {
        this.servicePort = servicePort;
        this.mapper = mapper;
    }

    public Mono<ServerResponse> obtenerBootcampMasExitoso(ServerRequest request) {
        return servicePort.obtenerBootcampMasExitoso()
                .map(mapper::toDTO)
                .flatMap(dto -> ServerResponse.ok().bodyValue(dto))
                .switchIfEmpty(ServerResponse.status(HttpStatus.NOT_FOUND).build());
    }
}
