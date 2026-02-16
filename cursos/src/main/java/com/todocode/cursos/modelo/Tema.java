package com.todocode.cursos.modelo;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tema {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)

	Long idTema;
	String nombre;
	String descripcion;

	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "idCurso_FK", referencedColumnName = "idCurso")
	Curso curso;

	public Tema() {
	}

	public Tema(Long idTema, String nombre, String descripcion, Curso curso) {

		this.idTema = idTema;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.curso = curso;
	}

	@Override
	public int hashCode() {
		return Objects.hash(curso, descripcion, idTema, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tema other = (Tema) obj;
		return Objects.equals(curso, other.curso) && Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(idTema, other.idTema) && Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "Tema [idTema=" + idTema + ", nombre=" + nombre + ", descripcion=" + descripcion + ", curso=" + curso
				+ "]";
	}

}
