package com.onclass.reporte.domain.model;

import com.onclass.reporte.domain.util.PersonaReporteModel;

import java.time.LocalDate;
import java.util.List;

public class BootcampReporteDetalle {
    private Long idBootcamp;
    private String nombre;
    private String descripcion;
    private LocalDate fechaLanzamiento;
    private Integer duracion;
    private Integer cantidadCapacidades;
    private Integer cantidadTecnologias;
    private Integer cantidadPersonasInscritas;

    private List<PersonaReporteModel> personas;

    public BootcampReporteDetalle(Long idBootcamp, String nombre, String descripcion, Integer duracion, LocalDate fechaLanzamiento, Integer cantidadCapacidades, Integer cantidadTecnologias, Integer cantidadPersonasInscritas, List<PersonaReporteModel> personas) {
        this.idBootcamp = idBootcamp;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.fechaLanzamiento = fechaLanzamiento;
        this.cantidadCapacidades = cantidadCapacidades;
        this.cantidadTecnologias = cantidadTecnologias;
        this.cantidadPersonasInscritas = cantidadPersonasInscritas;
        this.personas = personas;
    }

    public Long getIdBootcamp() {
        return idBootcamp;
    }

    public void setIdBootcamp(Long idBootcamp) {
        this.idBootcamp = idBootcamp;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Integer getCantidadCapacidades() {
        return cantidadCapacidades;
    }

    public void setCantidadCapacidades(Integer cantidadCapacidades) {
        this.cantidadCapacidades = cantidadCapacidades;
    }

    public Integer getCantidadPersonasInscritas() {
        return cantidadPersonasInscritas;
    }

    public void setCantidadPersonasInscritas(Integer cantidadPersonasInscritas) {
        this.cantidadPersonasInscritas = cantidadPersonasInscritas;
    }

    public Integer getCantidadTecnologias() {
        return cantidadTecnologias;
    }

    public void setCantidadTecnologias(Integer cantidadTecnologias) {
        this.cantidadTecnologias = cantidadTecnologias;
    }

    public List<PersonaReporteModel> getPersonas() {
        return personas;
    }

    public void setPersonas(List<PersonaReporteModel> personas) {
        this.personas = personas;
    }
}
