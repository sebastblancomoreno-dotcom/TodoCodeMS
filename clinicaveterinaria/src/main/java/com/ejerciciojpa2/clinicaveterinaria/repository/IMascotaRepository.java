package com.ejerciciojpa2.clinicaveterinaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
@Repository
public interface IMascotaRepository extends JpaRepository<Mascota, Integer>{

}
