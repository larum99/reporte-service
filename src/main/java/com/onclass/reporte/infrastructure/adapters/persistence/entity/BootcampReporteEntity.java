package com.onclass.reporte.infrastructure.adapters.persistence.entity;

import com.onclass.reporte.infrastructure.adapters.util.EntityConstants;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = EntityConstants.REPORTES_BOOTCAMP_COLLECTION)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BootcampReporteEntity {

    @Id
    private String id;

    private Long idBootcamp;
    private String nombre;
    private String descripcion;
    private LocalDate fechaLanzamiento;
    private Integer duracion;

    private Integer cantidadCapacidades;
    private Integer cantidadTecnologias;
    private Integer cantidadPersonasInscritas;
}
