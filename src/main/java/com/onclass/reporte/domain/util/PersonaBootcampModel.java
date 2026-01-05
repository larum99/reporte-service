package com.onclass.reporte.domain.util;

public class PersonaBootcampModel {
    private Long id;
    private Long personaId;
    private Long bootcampId;

    public PersonaBootcampModel(Long id, Long personaId, Long bootcampId) {
        this.id = id;
        this.personaId = personaId;
        this.bootcampId = bootcampId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }
}