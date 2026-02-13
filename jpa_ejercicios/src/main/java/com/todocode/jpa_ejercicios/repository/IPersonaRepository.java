package com.todocode.jpa_ejercicios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.todocode.jpa_ejercicios.model.Persona;

@Repository
public interface IPersonaRepository extends JpaRepository<Persona, Long> {

}
