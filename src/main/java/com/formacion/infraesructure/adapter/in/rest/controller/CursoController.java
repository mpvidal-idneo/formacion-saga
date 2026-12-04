package com.formacion.infraesructure.adapter.in.rest.controller;

import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Dinero;
import com.formacion.infraesructure.adapter.in.rest.dtos.AltaCursoDto;
import com.formacion.infraesructure.adapter.in.rest.dtos.CursoDto;
import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("cursos")
@RestController
public class CursoController {

  CursoUseCase curso;

  public CursoController(CursoUseCase curso) {
    super();
    this.curso = curso;
  }

  @PostMapping
  public ResponseEntity<Long> alta(
      @RequestBody AltaCursoDto request) {

    try {
      Long id = curso.alta(new Curso(request.id(),
          request.nombre(),
          new Dinero(new BigDecimal(request.precio()), "euros"),
          request.plazasDisponibles()
      ), request.tematica());

      return ResponseEntity.status(HttpStatus.CREATED).body(id);
    } catch (IllegalStateException ex) {
      return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<CursoDto> buscar(
      @PathVariable Long id) {

    return curso.buscar(id)
        .map(cur -> new CursoDto(
            cur.getId(),
            cur.getNombre(),
            cur.getPrecio().cantidad().doubleValue(),
            cur.getPlazasDisponibles())
        )
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }
}
