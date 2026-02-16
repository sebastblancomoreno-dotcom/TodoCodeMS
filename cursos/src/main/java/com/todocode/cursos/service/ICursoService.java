package com.todocode.cursos.service;

import java.time.LocalDate;
import java.util.List;

import com.todocode.cursos.DTO.DtoCurso;
import com.todocode.cursos.DTO.DtoTema;
import com.todocode.cursos.modelo.Curso;
import com.todocode.cursos.modelo.Tema;

public interface ICursoService {

public Curso crearCurso(Curso curso);
	
public Curso getCurso(Long id);

public Curso crearTema(DtoTema tema);

public List<DtoCurso> getCursos();

public List<Tema> getTemasPorCurso(Long id);

public List<DtoCurso> getCursoPorNombre(String nombre);

public Curso actualizaCurso(Long id,String nombreCurso, String modalidad,LocalDate fechaFin);

public Tema actualizarTema(Long idTema,String nombre,String descripcion,Long idCurso);
}
