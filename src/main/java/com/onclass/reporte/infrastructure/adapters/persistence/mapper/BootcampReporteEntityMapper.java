package com.onclass.reporte.infrastructure.adapters.persistence.mapper;

import com.onclass.reporte.domain.model.BootcampReporte;
import com.onclass.reporte.infrastructure.adapters.persistence.entity.BootcampReporteEntity;
import com.onclass.reporte.infrastructure.adapters.util.MapperConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = MapperConstants.SPRING_COMPONENT_MODEL)
public interface BootcampReporteEntityMapper {

    BootcampReporteEntity toEntity(BootcampReporte model);

    BootcampReporte toModel(BootcampReporteEntity entity);
}
