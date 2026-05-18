package com.formacionbdi.microservicios.app.cursos.models.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.formacionbdi.microservicios.commons.alumnos.models.entity.Alumno;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity
@Table(name="cursos")
public class Curso {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	
	
//	Yaa no se ocupa @Temporal(TemporalType.TIMESTAMP) es mejor ocupar LocalDateTime
	@Column(name="create_at")
	private LocalDateTime createAt;

	@PrePersist
	public void prePersist() {
// ya no se ocupa ya que no estas ocupando  new date this.createAt = new Date();
		this.createAt = LocalDateTime.now();
	}
	
	@OneToMany(fetch = FetchType.LAZY)
	private List<Alumno> alumnos;
	
	
	public List<Alumno> getAlumnos() {
		return alumnos;
	}


	public void setAlumnos(List<Alumno> alumnos) {
		this.alumnos = alumnos;
	}
	
	public void addAlumno(Alumno alumno) {
		this.alumnos.add(alumno);
	}
	
	public void removeAlumno(Alumno alumno) {
		this.alumnos.remove(alumno);
	}

	

	public Curso() {
		this.alumnos = new ArrayList<>();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public LocalDateTime getCreateAt() {
		return createAt;
	}


	public void setCreateAt(LocalDateTime createAt) {
		this.createAt = createAt;
	}
	
	

}
