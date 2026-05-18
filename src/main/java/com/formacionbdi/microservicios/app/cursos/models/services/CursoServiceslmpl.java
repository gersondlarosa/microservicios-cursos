package com.formacionbdi.microservicios.app.cursos.models.services;

import org.springframework.stereotype.Service;

import com.formacionbdi.microservicios.app.cursos.models.entity.Curso;
import com.formacionbdi.microservicios.app.cursos.models.repository.CursoRepository;
import com.formacionbdi.microservicios.commons.services.CommonServiceImpl;

@Service
public class CursoServiceslmpl extends CommonServiceImpl<Curso, CursoRepository> implements CursoService {



}
