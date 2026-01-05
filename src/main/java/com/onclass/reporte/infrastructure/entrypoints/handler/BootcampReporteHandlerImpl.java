package com.onclass.reporte.infrastructure.entrypoints.handler;

import com.onclass.reporte.domain.api.BootcampReporteServicePort;
import com.onclass.reporte.domain.enums.TechnicalMessage;
import com.onclass.reporte.domain.exceptions.BusinessException;
import com.onclass.reporte.domain.exceptions.TechnicalException;
import com.onclass.reporte.infrastructure.entrypoints.dto.BootcampReporteDTO;
import com.onclass.reporte.infrastructure.entrypoints.mapper.BootcampReporteMapper;
import com.onclass.reporte.infrastructure.entrypoints.util.APIResponse;
import com.onclass.reporte.infrastructure.entrypoints.util.Constants;
import com.onclass.reporte.infrastructure.entrypoints.util.ErrorDTO;
import com.onclass.reporte.infrastructure.entrypoints.util.HandlerConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class BootcampReporteHandlerImpl {

    private static final Logger log = LoggerFactory.getLogger(BootcampReporteHandlerImpl.class);

    private final BootcampReporteServicePort bootcampReporteServicePort;
    private final BootcampReporteMapper mapper;

    public BootcampReporteHandlerImpl(BootcampReporteServicePort bootcampReporteServicePort,
                                      BootcampReporteMapper mapper) {
        this.bootcampReporteServicePort = bootcampReporteServicePort;
        this.mapper = mapper;
    }

    public Mono<ServerResponse> createBootcampReport(ServerRequest request) {
        String messageId = getMessageId(request);

        return request.bodyToMono(BootcampReporteDTO.class)
                .flatMap(dto -> {
                    log.info(HandlerConstants.LOG_CREATING_REPORT, dto.getIdBootcamp());
                    return bootcampReporteServicePort.saveBootcampReport(mapper.toModel(dto))
                            .doOnSuccess(saved -> log.info(HandlerConstants.LOG_REPORT_CREATED, messageId));
                })
                .flatMap(saved -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .bodyValue(saved))
                .contextWrite(Context.of(Constants.X_MESSAGE_ID, messageId))
                .doOnError(ex -> log.error(HandlerConstants.LOG_ERROR_CREATING_REPORT, ex))
                .onErrorResume(ex -> handleErrors(ex, messageId));
    }

    public Mono<ServerResponse> incrementarCantidadPersonas(ServerRequest request) {
        Long idBootcamp = Long.parseLong(request.pathVariable(HandlerConstants.ID_BOOTCAMP_PATH_VAR));
        String messageId = getMessageId(request);

        return bootcampReporteServicePort.incrementarCantidadPersonas(idBootcamp)
                .flatMap(updated -> ServerResponse.ok().bodyValue(updated))
                .contextWrite(Context.of(Constants.X_MESSAGE_ID, messageId))
                .doOnError(ex -> log.error(HandlerConstants.LOG_ERROR_INCREMENTING_PERSONAS, idBootcamp, ex))
                .onErrorResume(ex -> handleErrors(ex, messageId));
    }

    private Mono<ServerResponse> handleErrors(Throwable ex, String messageId) {
        log.error(HandlerConstants.LOG_ERROR_PROCESSING_REQUEST, messageId, ex);

        if (ex instanceof BusinessException businessEx) {
            return buildErrorResponse(
                    HttpStatus.BAD_REQUEST,
                    messageId,
                    businessEx.getTechnicalMessage(),
                    List.of(ErrorDTO.builder()
                            .code(businessEx.getTechnicalMessage().getCode())
                            .message(businessEx.getTechnicalMessage().getDescription())
                            .build()));
        }

        if (ex instanceof TechnicalException techEx) {
            return buildErrorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    messageId,
                    techEx.getTechnicalMessage(),
                    List.of(ErrorDTO.builder()
                            .code(techEx.getTechnicalMessage().getCode())
                            .message(techEx.getTechnicalMessage().getDescription())
                            .build()));
        }

        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                messageId,
                TechnicalMessage.INTERNAL_ERROR,
                List.of(ErrorDTO.builder()
                        .code(TechnicalMessage.INTERNAL_ERROR.getCode())
                        .message(TechnicalMessage.INTERNAL_ERROR.getDescription())
                        .build()));
    }

    private Mono<ServerResponse> buildErrorResponse(HttpStatus httpStatus, String identifier,
                                                    TechnicalMessage error, List<ErrorDTO> errors) {
        APIResponse apiErrorResponse = APIResponse.builder()
                .code(error.getCode())
                .message(error.getDescription())
                .identifier(identifier)
                .date(Instant.now().toString())
                .errors(errors)
                .build();
        return ServerResponse.status(httpStatus).bodyValue(apiErrorResponse);
    }

    private String getMessageId(ServerRequest serverRequest) {
        return Optional.ofNullable(serverRequest.headers().firstHeader(Constants.X_MESSAGE_ID))
                .orElse(UUID.randomUUID().toString());
    }
}
