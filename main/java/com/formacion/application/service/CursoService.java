package com.formacion.application.service;

import com.formacion.application.port.out.AulaAsignacionPort;
import com.formacion.application.port.out.ProfesorAsignacionPort;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.repository.CursoRepository;
import java.util.Optional;

public class CursoService implements CursoUseCase {
	CursoRepository cursoRepository;
	private final ProfesorAsignacionPort profesorAsignacionPort;
	private final AulaAsignacionPort aulaAsignacionPort;
	
	public CursoService(CursoRepository cursoRepository,
			ProfesorAsignacionPort profesorAsignacionPort,
			AulaAsignacionPort aulaAsignacionPort) {
		super();
		this.cursoRepository = cursoRepository;
		this.profesorAsignacionPort = profesorAsignacionPort;
		this.aulaAsignacionPort = aulaAsignacionPort;
	}

	@Override
	public Long alta(Curso curso, String tematica) {
		if (cursoRepository.buscarPorId(curso.getId())!=null) {
			throw new IllegalArgumentException(
					"Ya existe un curso con ese id");
		}

		String dni = profesorAsignacionPort.asignar(tematica)
				.orElseThrow(() -> new IllegalStateException(
						"No hay profesor disponible para la temática " + tematica));

		int capacidad = curso.getPlazasDisponibles();
		Optional<Integer> aula = aulaAsignacionPort.buscarAulaLibre(capacidad);

		if (aula.isEmpty() || !aulaAsignacionPort.reservar(aula.get(), capacidad)) {
			profesorAsignacionPort.desasignar(dni);
			throw new IllegalStateException(
					"No hay aula libre con capacidad suficiente");
		}

		try {
			cursoRepository.guardar(curso);
		} catch (RuntimeException ex) {
			profesorAsignacionPort.desasignar(dni);
			throw ex;
		}

		return curso.getId();
	}

	@Override
	public Optional<Curso> buscar(Long id) {
		return Optional.of(cursoRepository.buscarPorId(id));
	}

}
