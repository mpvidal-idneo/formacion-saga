package com.formacion.application.port.out;

import java.util.Optional;

public interface AulaAsignacionPort {

	Optional<Integer> buscarAulaLibre(int capacidad);

	boolean reservar(int numeroAula, int capacidad);
}
