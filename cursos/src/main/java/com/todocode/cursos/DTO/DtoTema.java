package com.todocode.cursos.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DtoTema {
	private Long idTema;
	private String nombre;
	private String descripcion;
	private Long idCurso;
	public DtoTema(Long idTema, String nombre, String descripcion, Long idCurso) {
		super();
		this.idTema = idTema;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.idCurso = idCurso;
	}
	
	public DtoTema() {}

	
	
}
