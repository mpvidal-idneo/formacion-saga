package com.formacion.infraesructure.adapter.out.comunication.profesor;

import com.formacion.application.port.out.ProfesorAsignacionPort;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClient;

@Component
public class ProfesorHttpAdapter implements ProfesorAsignacionPort {

  private final RestClient profesorClient;

  public ProfesorHttpAdapter(@Qualifier("profesorClient") RestClient profesorClient) {
    this.profesorClient = profesorClient;
  }

  @Override
  public Optional<String> asignar(String tematica) {
    try {
      String dni = profesorClient.post()
          .uri("/profesor/asignar?tematica={tematica}", tematica)
          .retrieve()
          .body(String.class);
      return Optional.ofNullable(dni);
    } catch (RestClientException ex) {
      return Optional.empty();
    }
  }

  @Override
  public void desasignar(String dni) {
    profesorClient.post()
        .uri("/profesor/desasignar?dni={dni}", dni)
        .retrieve()
        .toBodilessEntity();
  }
}
