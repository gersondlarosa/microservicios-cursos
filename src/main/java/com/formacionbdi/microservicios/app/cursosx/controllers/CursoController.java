package com.formacionbdi.microservicios.app.cursosx.controllers;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.formacionbdi.microservicios.app.cursos.models.entity.Curso;
import com.formacionbdi.microservicios.app.cursos.models.services.CursoService;
import com.formacionbdi.microservicios.commons.controllers.CommonController;

@RestController
public class CursoController extends CommonController<Curso, CursoService>{
	
	@PutMapping("/{id}")
		public ResponseEntity<?> editar(@RequestBody Curso curso, @PathVariable Long id){
			Optional<Curso> o = this.service.findByid(id);
			if(!o.isPresent()) {
				return ResponseEntity.notFound().build();
			}
			Curso dbCurso = o.get();
			dbCurso.setNombre(curso.getNombre());
			return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(dbCurso));
		}

}
