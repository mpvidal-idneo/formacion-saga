package com.formacion.application.usecase.in;

import com.formacion.domain.model.Alumno;
import java.util.Optional;

public interface AlumnoUseCase {
	Long alta(Long id, String nombre, String email, boolean habilitado);
	Optional<Alumno> buscar(Long id);
}
