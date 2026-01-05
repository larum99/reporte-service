package com.onclass.reporte.application.configSwagger;

import com.onclass.reporte.infrastructure.entrypoints.handler.BootcampReporteHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@RouterOperation(
        path = ApiConstants.PATH_REPORTE_BOOTCAMPS + ApiConstants.PATH_INCREMENTAR_PERSONAS,
        beanClass = BootcampReporteHandlerImpl.class,
        beanMethod = ApiConstants.BEAN_METHOD_INCREMENTAR_PERSONAS,
        operation = @Operation(
                operationId = ApiConstants.UPDATE_PERSONAS_OPERATION_ID,
                summary = ApiConstants.UPDATE_PERSONAS_SUMMARY,
                description = ApiConstants.UPDATE_PERSONAS_DESCRIPTION,
                parameters = {
                        @Parameter(
                                name = ApiConstants.HEADER_X_MESSAGE_ID,
                                in = ParameterIn.HEADER,
                                description = ApiConstants.HEADER_X_MESSAGE_ID_DESC,
                                required = true,
                                schema = @Schema(type = ApiConstants.SCHEMA_TYPE_STRING)
                        ),
                        @Parameter(
                                name = ApiConstants.PARAM_ID_BOOTCAMP,
                                in = ParameterIn.PATH,
                                description = ApiConstants.PARAM_ID_BOOTCAMP_DESC,
                                required = true,
                                schema = @Schema(type = ApiConstants.SCHEMA_TYPE_INTEGER)
                        )
                },
                responses = {
                        @ApiResponse(responseCode = ApiConstants.HTTP_OK, description = ApiConstants.RESPONSE_200),
                        @ApiResponse(responseCode = ApiConstants.HTTP_BAD_REQUEST, description = ApiConstants.RESPONSE_400),
                        @ApiResponse(responseCode = ApiConstants.HTTP_NOT_FOUND, description = ApiConstants.RESPONSE_404),
                        @ApiResponse(responseCode = ApiConstants.HTTP_INTERNAL_ERROR, description = ApiConstants.RESPONSE_500)
                }
        )
)
public @interface BootcampReporteUpdatePersonasApiDoc {}