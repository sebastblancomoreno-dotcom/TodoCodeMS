package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;
import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
import com.ejerciciojpa2.clinicaveterinaria.repository.IDuenioRepository;
import com.ejerciciojpa2.clinicaveterinaria.repository.IMascotaRepository;

@Service
public class MascotaService implements IMascotaService {

	@Autowired
	IMascotaRepository repoMascota;
	@Autowired
	IDuenioRepository repoDuenio;

	@Override
	public String crearMascota(String nombreMascota, String especie, String raza, String color, Integer idDuenio) {
		Optional<Duenio> duenioOpt = repoDuenio.findById(idDuenio);
		Mascota mascota = new Mascota();
		if (duenioOpt.isPresent()) {
			mascota.setDuenio(duenioOpt.get());
			mascota.setColor(color);
			mascota.setEspecie(especie);
			mascota.setNombreMascota(nombreMascota);
			mascota.setRaza(raza);
			repoMascota.save(mascota);
			return "Mascota insertada";
		} else {
			return "El dueño seleccionado no existe";
		}
	}

	@Override
	public ResponseEntity<?> traerMascota(Integer idMascota) {
		Optional<Mascota> mascotaOpt = repoMascota.findById(idMascota);
		Mascota mascota;
		if (mascotaOpt.isPresent()) {
			return ResponseEntity.ok(mascotaOpt.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se ha encontrado mascota con ID: " + idMascota);
		}
	}

}
