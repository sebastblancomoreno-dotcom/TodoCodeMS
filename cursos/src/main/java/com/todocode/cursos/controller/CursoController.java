package com.todocode.cursos.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.todocode.cursos.DTO.DtoCurso;
import com.todocode.cursos.DTO.DtoTema;
import com.todocode.cursos.modelo.Curso;
import com.todocode.cursos.modelo.Tema;
import com.todocode.cursos.service.ICursoService;

@RestController
public class CursoController {

	@Autowired
	ICursoService cursoServ;

	@PostMapping("/crearCurso")
	public Curso crearCurso(@RequestBody Curso curso) {
		 System.out.println("Nombre recibido: " + curso.getNombreCurso());
		return cursoServ.crearCurso(curso);
	}

	@GetMapping("/curso/{id}")
	public Curso obtenerCurso(@PathVariable Long id) {
		return cursoServ.getCurso(id);

	}

	@PostMapping("/curso/añadirTema")
	public Curso insertaTemaenCurso(@RequestBody DtoTema tema) {
		return cursoServ.crearTema(tema);

	}

	@GetMapping("/cursos")
	public List<DtoCurso> obtenerTodos() {
		return cursoServ.getCursos();
	}

	@GetMapping("/temas/{id}")
	public List<Tema> obtenerTemas(@PathVariable Long id) {
		return cursoServ.getTemasPorCurso(id);
	}

//	
	@GetMapping("/cursos/filtro")
	public List<DtoCurso> obtenerCursoPorNombre(@RequestParam String nombre) {
		return cursoServ.getCursoPorNombre(nombre);
	}

	@PutMapping("/curso/actualizar/{id}")
	public Curso actualizaCurso(@PathVariable Long id,
			@RequestParam(required = false, name = "nombreCurso") String nombreCurso,
			@RequestParam(required = false, name = "modalidad") String modalidad,
			@RequestParam(required = false, name = "fechaFin") LocalDate Fecha) {
		return cursoServ.actualizaCurso(id, nombreCurso, modalidad, Fecha);

	}
	@PutMapping("/tema/actualizar/{id}")
	public Tema actualizaTema(@PathVariable Long id,
			@RequestParam(required = false, name = "nombre") String nombre,
			@RequestParam(required = false, name = "descripcion") String descripcion,
			@RequestParam(required = false, name = "idCurso") Long idCurso) {
		 
		 
		 return cursoServ.actualizarTema(id, nombre, descripcion, idCurso);

	}


}