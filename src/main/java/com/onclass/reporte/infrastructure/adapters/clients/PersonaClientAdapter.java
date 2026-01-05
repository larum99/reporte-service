package com.onclass.reporte.infrastructure.adapters.clients;

import com.onclass.reporte.domain.util.PersonaReporteModel;
import com.onclass.reporte.domain.spi.PersonaClientPort;
import com.onclass.reporte.infrastructure.adapters.util.ClientConstants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class PersonaClientAdapter implements PersonaClientPort {

    private final WebClient webClient;

    public PersonaClientAdapter(@Value(ClientConstants.PERSONA_SERVICE_URL_PROPERTY) String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public Flux<PersonaReporteModel> obtenerPersonasPorBootcamp(Long bootcampId) {
        return webClient.get()
                .uri(ClientConstants.PERSONA_BOOTCAMPS_PATH, bootcampId)
                .retrieve()
                .bodyToFlux(PersonaReporteModel.class)
                .flatMap(persona -> obtenerPersonaPorId(persona.getId())
                        .onErrorReturn(new PersonaReporteModel(persona.getId(), null, null)));
    }

    @Override
    public Mono<PersonaReporteModel> obtenerPersonaPorId(Long personaId) {
        return webClient.get()
                .uri(ClientConstants.PERSONAS_BY_ID_PATH, personaId)
                .retrieve()
                .bodyToMono(PersonaReporteModel.class);
    }
}
