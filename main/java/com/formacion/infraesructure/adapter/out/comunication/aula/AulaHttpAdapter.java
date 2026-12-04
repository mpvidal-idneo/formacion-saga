package com.formacion.infraesructure.adapter.out.comunication.aula;

import com.formacion.application.port.out.AulaAsignacionPort;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class AulaHttpAdapter implements AulaAsignacionPort {

	private final RestClient aulaClient;

	public AulaHttpAdapter(@Qualifier("aulaClient") RestClient aulaClient) {
		this.aulaClient = aulaClient;
	}

	@Override
	public Optional<Integer> buscarAulaLibre(int capacidad) {
		try {
			Integer numeroAula = aulaClient.get()
					.uri("/aula/libre?capacidad={capacidad}", capacidad)
					.retrieve()
					.body(Integer.class);
			return Optional.ofNullable(numeroAula);
		} catch (RestClientException ex) {
			return Optional.empty();
		}
	}

	@Override
	public boolean reservar(int numeroAula, int capacidad) {
		try {
			aulaClient.post()
					.uri("/aula/reservar?numeroAula={numeroAula}&capacidad={capacidad}", numeroAula, capacidad)
					.retrieve()
					.toBodilessEntity();
			return true;
		} catch (RestClientException ex) {
			return false;
		}
	}
}
