package com.todocode.cursos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.todocode.cursos.modelo.Curso;

@Repository
public interface ICursoRepository extends JpaRepository<Curso, Long> {
	List<Curso> findByNombreCursoContainingIgnoreCase(String nombre);
}
