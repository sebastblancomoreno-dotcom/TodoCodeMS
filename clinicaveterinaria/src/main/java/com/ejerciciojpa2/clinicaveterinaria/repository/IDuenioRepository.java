package com.ejerciciojpa2.clinicaveterinaria.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;


@Repository
public interface IDuenioRepository extends JpaRepository<Duenio, Integer>{
Optional<Duenio> findByDni(String dni);
Duenio findByIdDuenio(Duenio duenio ,Integer idDuenio);
}
