package com.onclass.reporte.domain.model;

import java.time.LocalDate;

public record BootcampReporte(
        String id,
        Long idBootcamp,
        String nombre,
        String descripcion,
        LocalDate fechaLanzamiento,
        Integer duracion,
        Integer cantidadCapacidades,
        Integer cantidadTecnologias,
        Integer cantidadPersonasInscritas
) {
}
