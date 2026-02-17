package com.ejerciciojpa2.clinicaveterinaria.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
@Repository
public interface IMascotaRepository extends JpaRepository<Mascota, Integer>{
public List<Mascota> findByRazaAndEspecie(String raza,String especie);
}
