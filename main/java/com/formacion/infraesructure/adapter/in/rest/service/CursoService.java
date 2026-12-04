package com.formacion.infraesructure.adapter.in.rest.service;

import com.formacion.infraesructure.adapter.out.comunication.dtos.AltaCursoResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

public class CursoService {

  private final RestClient profesorClient;
  private final RestClient aulaClient;

  public CursoService(@Qualifier("profesorClient") RestClient profesorClient, @Qualifier("aulaClient") RestClient aulaClient) {
    this.profesorClient = profesorClient;
    this.aulaClient = aulaClient;
  }

  public AltaCursoResponse crearCurso(String curso, int capacidad, String tematica) {
    boolean isProfesorAsignado = false;
    String dni = null;

    try {

      profesorClient.post().uri("/profesor/asignar?{tematica}" + tematica);
      isProfesorAsignado = true;

      int aulaId = 0;
      if (isProfesorAsignado) {
        aulaClient.post().uri("/aula/asignar?{capacidad}" + capacidad);
      }

      return new AltaCursoResponse("OK", curso, "dniProfresor", aulaId);

    } catch (RestClientException ex) {

      if (isProfesorAsignado) {
        profesorClient.post()
            .uri("/pagos/desasignar?dni={dni}", dni)
            .retrieve()
            .toBodilessEntity();
      }

      return new AltaCursoResponse("KO", curso, null, 0);
    }
  }
}
