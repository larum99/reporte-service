package com.onclass.reporte.infrastructure.entrypoints.mapper;

import com.onclass.reporte.domain.model.BootcampReporteDetalle;
import com.onclass.reporte.infrastructure.entrypoints.dto.BootcampReporteDetalleDTO;
import com.onclass.reporte.infrastructure.entrypoints.util.MapperConstants;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = MapperConstants.SPRING_COMPONENT_MODEL)
public interface BootcampReporteDetalleMapper {

    @Mapping(source = MapperConstants.ID_BOOTCAMP, target = MapperConstants.ID_BOOTCAMP)
    @Mapping(source = MapperConstants.NOMBRE, target = MapperConstants.NOMBRE)
    @Mapping(source = MapperConstants.DESCRIPCION, target = MapperConstants.DESCRIPCION)
    @Mapping(source = MapperConstants.FECHA_LANZAMIENTO, target = MapperConstants.FECHA_LANZAMIENTO)
    @Mapping(source = MapperConstants.DURACION, target = MapperConstants.DURACION)
    @Mapping(source = MapperConstants.CANTIDAD_CAPACIDADES, target = MapperConstants.CANTIDAD_CAPACIDADES)
    @Mapping(source = MapperConstants.CANTIDAD_TECNOLOGIAS, target = MapperConstants.CANTIDAD_TECNOLOGIAS)
    @Mapping(source = MapperConstants.CANTIDAD_PERSONAS_INSCRITAS, target = MapperConstants.CANTIDAD_PERSONAS_INSCRITAS)
    @Mapping(source = MapperConstants.PERSONAS, target = MapperConstants.PERSONAS)
    BootcampReporteDetalle toModel(BootcampReporteDetalleDTO dto);

    BootcampReporteDetalleDTO toDTO(BootcampReporteDetalle model);
}
