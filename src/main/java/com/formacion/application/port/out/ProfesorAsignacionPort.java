package com.formacion.application.port.out;

import java.util.Optional;

public interface ProfesorAsignacionPort {

	Optional<String> asignar(String tematica);

	void desasignar(String dni);
}
