package com.todocode.cursos.DTO;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
@Getter@Setter
public class DtoCurso {
	
	private Long idCurso;
	private String nombreCurso;
	private String modalidad;
	private LocalDate fechaFin;
}
