package com.onclass.reporte.application.configSwagger;

import com.onclass.reporte.infrastructure.entrypoints.dto.BootcampReporteDTO;
import com.onclass.reporte.infrastructure.entrypoints.handler.BootcampReporteHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@RouterOperation(
        path = ApiConstants.PATH_REPORTE_BOOTCAMPS,
        beanClass = BootcampReporteHandlerImpl.class,
        beanMethod = ApiConstants.BEAN_METHOD_CREATE_BOOTCAMP_REPORT,
        operation = @Operation(
                operationId = ApiConstants.CREATE_BOOTCAMP_REPORT_OPERATION_ID,
                summary = ApiConstants.CREATE_BOOTCAMP_REPORT_SUMMARY,
                description = ApiConstants.CREATE_BOOTCAMP_REPORT_DESCRIPTION,
                parameters = {
                        @Parameter(
                                name = ApiConstants.HEADER_X_MESSAGE_ID,
                                in = ParameterIn.HEADER,
                                description = ApiConstants.HEADER_X_MESSAGE_ID_DESC,
                                required = true,
                                schema = @Schema(type = ApiConstants.SCHEMA_TYPE_STRING)
                        )
                },
                requestBody = @RequestBody(
                        description = ApiConstants.REQUEST_BODY_BOOTCAMP_DESCRIPTION,
                        required = true,
                        content = @Content(
                                schema = @Schema(implementation = BootcampReporteDTO.class),
                                examples = {
                                        @ExampleObject(
                                                name = ApiConstants.EXAMPLE_NAME_BOOTCAMP_REPORTE,
                                                value = ApiExamples.BOOTCAMP_REPORTE_DTO_JSON
                                        )
                                }
                        )
                ),
                responses = {
                        @ApiResponse(responseCode = ApiConstants.HTTP_CREATED, description = ApiConstants.RESPONSE_201),
                        @ApiResponse(responseCode = ApiConstants.HTTP_BAD_REQUEST, description = ApiConstants.RESPONSE_400),
                        @ApiResponse(responseCode = ApiConstants.HTTP_INTERNAL_ERROR, description = ApiConstants.RESPONSE_500)
                }
        )
)
public @interface BootcampReporteApiDoc {}