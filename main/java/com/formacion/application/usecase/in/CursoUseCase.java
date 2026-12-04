package com.formacion.application.usecase.in;

import com.formacion.domain.model.Curso;
import java.util.Optional;

public interface CursoUseCase {
	Long alta(Curso curso, String tematica);
	Optional<Curso> buscar(Long id);
}
