package com.todocode.cursos.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todocode.cursos.DTO.DtoCurso;
import com.todocode.cursos.DTO.DtoTema;
import com.todocode.cursos.modelo.Curso;
import com.todocode.cursos.modelo.Tema;
import com.todocode.cursos.repository.ICursoRepository;
import com.todocode.cursos.repository.ITemaRepository;

@Service
public class CursoService implements ICursoService {

	@Autowired
	private ICursoRepository cursoRepo;
	@Autowired
	private ITemaRepository temaRepo;

	@Override
	public Curso crearCurso(Curso curso) {
		cursoRepo.save(curso);
		return curso;
	}

	@Override
	public Curso getCurso(Long id) {
		Curso curso = cursoRepo.findById(id).orElse(null);
		return curso;
	}

	@Override
	public Curso crearTema(DtoTema tema) {

		Curso cursoDestino = cursoRepo.findById(tema.getIdCurso()).orElse(null);
		if (cursoDestino != null) {
			Tema temaNuevo = new Tema();
			temaNuevo.setCurso(cursoDestino);
			temaNuevo.setDescripcion(tema.getDescripcion());
			temaNuevo.setIdTema(tema.getIdTema());
			temaNuevo.setNombre(tema.getNombre());

			List<Tema> temasCurso = cursoDestino.getTemas();

			temasCurso.add(temaNuevo);
			cursoRepo.save(cursoDestino);
			return cursoDestino;
		} else {
			return null;
		}
	}

	@Override
	public List<DtoCurso> getCursos() {
		// creamos una lista para guardar solo la informacion de curso sin temas
		List<DtoCurso> listaDTO = new ArrayList<>();

		// guardamos todos los cursos con toda lainfo en otra lista
		List<Curso> cursos = cursoRepo.findAll();

		// para cada curso añadimos a la lista DTO la informacion que necesitamos
		for (Curso c : cursos) {
			DtoCurso dto = new DtoCurso();
			dto.setIdCurso(c.getIdCurso());
			dto.setNombreCurso(c.getNombreCurso());
			dto.setModalidad(c.getModalidad());
			dto.setFechaFin(c.getFechaFin());
			listaDTO.add(dto);
		}

		return listaDTO;
	}

	@Override
	public List<Tema> getTemasPorCurso(Long id) {
		// Sacamos el id del curso
		Curso temasPorCurso = cursoRepo.findById(id).orElse(null);
		return temasPorCurso.getTemas();
	}

	@Override
	public List<DtoCurso> getCursoPorNombre(String nombre) {
		List<Curso> cursos = cursoRepo.findByNombreCursoContainingIgnoreCase(nombre);
		List<DtoCurso> cursosDTO = new ArrayList<>();
		for (Curso c : cursos) {
			DtoCurso dto = new DtoCurso();
			dto.setIdCurso(c.getIdCurso());
			dto.setNombreCurso(c.getNombreCurso());
			dto.setModalidad(c.getModalidad());
			dto.setFechaFin(c.getFechaFin());
			cursosDTO.add(dto);
		}
		return cursosDTO;
	}

	@Override
	public Curso actualizaCurso(Long id, String nombreCurso, String modalidad, LocalDate fechaFin) {
		Curso cursoSeleccionado = cursoRepo.findById(id).orElse(null);
		if (cursoSeleccionado == null) {
			return null;
		}
		if (nombreCurso != null)
			cursoSeleccionado.setNombreCurso(nombreCurso);
		if (fechaFin != null)
			cursoSeleccionado.setFechaFin(fechaFin);
		if (modalidad != null)
			cursoSeleccionado.setModalidad(modalidad);

		cursoRepo.save(cursoSeleccionado);
		return cursoSeleccionado;

	}

	@Override
	public Tema actualizarTema(Long idTema, String nombre, String descripcion, Long idCurso) {

		Tema temaOld = temaRepo.findById(idTema).orElse(null);
		
		if (nombre != null && !nombre.isBlank())
			temaOld.setNombre(nombre);
		if (descripcion != null && !descripcion.isBlank())
			temaOld.setDescripcion(descripcion);
		if (idCurso != null) {
			Curso curso = cursoRepo.findById(idCurso).orElse(null);
			temaOld.setCurso(curso);

		}
		temaRepo.save(temaOld);
		return temaOld;
	}

}
