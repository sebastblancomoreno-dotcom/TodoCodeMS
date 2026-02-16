package com.todocode.cursos.modelo;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Curso {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long idCurso;
	private String nombreCurso;
	private String modalidad;
	private LocalDate fechaFin;

	@JsonManagedReference
	@OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
	private List<Tema> temas;

	public Curso() {
	}

	public Curso(Long idCurso, String nombreCurso, String modalidad, LocalDate fechaFin, List<Tema> temas) {

		this.idCurso = idCurso;
		this.nombreCurso=nombreCurso;
		this.modalidad = modalidad;
		this.fechaFin = fechaFin;
		this.temas = temas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fechaFin, idCurso, modalidad, nombreCurso, temas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Curso other = (Curso) obj;
		return Objects.equals(fechaFin, other.fechaFin) && Objects.equals(idCurso, other.idCurso)
				&& Objects.equals(modalidad, other.modalidad) && Objects.equals(nombreCurso, other.nombreCurso)
				&& Objects.equals(temas, other.temas);
	}

}
