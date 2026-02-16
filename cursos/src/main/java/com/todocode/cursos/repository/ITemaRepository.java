package com.todocode.cursos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.todocode.cursos.modelo.Tema;

@Repository
public interface ITemaRepository extends JpaRepository<Tema, Long>{

}
